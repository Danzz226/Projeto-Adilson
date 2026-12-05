<%@ tag pageEncoding="UTF-8" body-content="empty" %>
<%@ attribute name="valor" required="true" type="java.lang.Object" %>
<%-- Mostra datas e horários no formato brasileiro: dd/MM/aaaa, dd/MM/aaaa HH:mm ou HH:mm --%>
<%
    Object v = jspContext.getAttribute("valor");
    String texto = "";
    if (v instanceof java.time.LocalDate) {
        texto = ((java.time.LocalDate) v).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    } else if (v instanceof java.time.LocalDateTime) {
        texto = ((java.time.LocalDateTime) v).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    } else if (v instanceof java.time.LocalTime) {
        texto = ((java.time.LocalTime) v).format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
    }
    out.print(texto);
%>
