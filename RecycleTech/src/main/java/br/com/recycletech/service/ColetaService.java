package br.com.recycletech.service;

import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.ColetaDAO;
import br.com.recycletech.dao.DAOException;
import br.com.recycletech.dao.ItemColetaDAO;
import br.com.recycletech.model.Agendamento;
import br.com.recycletech.model.Coleta;
import br.com.recycletech.model.ItemColeta;
import br.com.recycletech.util.CodigoUtil;
import br.com.recycletech.util.Conexao;
import br.com.recycletech.util.ValidacaoException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Registro de coletas. Em uma única transação:
 * grava a coleta e seus itens, recalcula o peso total, marca o agendamento
 * como concluído e emite o certificado de descarte.
 */
public class ColetaService {

    public int registrar(Coleta coleta, List<ItemColeta> itens) throws ValidacaoException {
        if (coleta.getAgendamentoId() == null && coleta.getRotaId() == null) {
            throw new ValidacaoException("Informe o agendamento ou a rota da coleta.");
        }
        if (itens.isEmpty()) {
            throw new ValidacaoException("Adicione ao menos um item recolhido.");
        }
        if (coleta.getAgendamentoId() != null) {
            Agendamento a = new AgendamentoDAO().buscarPorId(coleta.getAgendamentoId());
            if (a == null || "cancelado".equals(a.getStatus()) || "concluido".equals(a.getStatus())) {
                throw new ValidacaoException("Agendamento inválido, cancelado ou já concluído.");
            }
            if (coleta.getRotaId() == null) {
                coleta.setRotaId(a.getRotaId());
            }
        }

        try (Connection c = Conexao.getConnection()) {
            c.setAutoCommit(false);
            try {
                ColetaDAO coletaDAO = new ColetaDAO(c);
                ItemColetaDAO itemDAO = new ItemColetaDAO(c);
                int id = coletaDAO.inserir(coleta);
                for (ItemColeta i : itens) {
                    i.setColetaId(id);
                    itemDAO.inserir(i);
                }
                coletaDAO.recalcularPeso(id);
                if (coleta.getAgendamentoId() != null) {
                    new AgendamentoDAO(c).alterarStatus(coleta.getAgendamentoId(), "concluido");
                    coletaDAO.emitirCertificado(id, CodigoUtil.codigoCertificado());
                }
                c.commit();
                return id;
            } catch (DAOException e) {
                c.rollback();
                if (e.isViolacaoIntegridade()) {
                    throw new ValidacaoException("Este agendamento já possui coleta registrada.");
                }
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException(e.getMessage(), e);
        }
    }

    public void adicionarItem(ItemColeta item) {
        new ItemColetaDAO().inserir(item);
        new ColetaDAO().recalcularPeso(item.getColetaId());
    }

    public void removerItem(int itemId) {
        ItemColetaDAO dao = new ItemColetaDAO();
        ItemColeta i = dao.buscarPorId(itemId);
        if (i != null) {
            dao.excluir(itemId);
            new ColetaDAO().recalcularPeso(i.getColetaId());
        }
    }

    /** Emite o certificado manualmente (coletas que ainda não o possuem). */
    public void emitirCertificado(int coletaId) throws ValidacaoException {
        Coleta c = new ColetaDAO().buscarPorId(coletaId);
        if (c == null || c.getAgendamentoId() == null) {
            throw new ValidacaoException("Certificado só pode ser emitido para coletas de um agendamento.");
        }
        if (new ItemColetaDAO().listarPorColeta(coletaId).isEmpty()) {
            throw new ValidacaoException("A coleta não possui itens.");
        }
        new ColetaDAO().emitirCertificado(coletaId, CodigoUtil.codigoCertificado());
    }
}
