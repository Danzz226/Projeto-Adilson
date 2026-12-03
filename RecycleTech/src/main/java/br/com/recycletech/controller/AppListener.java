package br.com.recycletech.controller;

import br.com.recycletech.model.Opcoes;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/** Publica as opções dos selects no escopo de aplicação: ${opcoes.turnos}, ${opcoes.cargos}... */
@WebListener
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent e) {
        e.getServletContext().setAttribute("opcoes", Opcoes.todas());
    }
}
