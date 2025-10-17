<%@ page import="com.github.not.n0w.webLab2.model.Hit" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    @SuppressWarnings("unchecked")
    List<Hit> hits = (List<Hit>) application.getAttribute("hits");
%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>lab2</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/dialog.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/graph.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/header.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/history-table.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/hit-form.css">
</head>

<body>
<table class="main-table">
    <tr>
        <th colspan=2>
            <%@ include file="WEB-INF/jsp/includes/header.jspf" %>
        </th>
    </tr>
    <tr class="top-content-line">
        <td>
            <%@ include file="WEB-INF/jsp/includes/graph.jspf" %>
        </td>
        <td>
            <%@ include file="WEB-INF/jsp/includes/hit-form.jspf" %>
        </td>
    </tr>
    <tr>
        <td colspan="2">
            <%@ include file="WEB-INF/jsp/includes/history-table.jspf" %>
        </td>
    </tr>
</table>
<%@ include file="WEB-INF/jsp/includes/dialog.jspf" %>

<script>
    const isInteractive = true;
    var hits = [
        <% if (hits != null) {
            for (int i = 0; i < hits.size(); i++) {
                Hit h = hits.get(i);
        %>
        {
            x: "<%= h.getX().toPlainString() %>",
            y: "<%= h.getY().toPlainString() %>",
            r: "<%= h.getR().toPlainString() %>",
            isHit: <%= h.isHit() %>,
            executionTime: "<%= h.getExecutionTime() %>",
            currentTime: "<%= h.getCurrentTime() %>"
        }<%= (i < hits.size() - 1) ? "," : "" %>
        <%
            }
        } %>
    ];
</script>
<script src="${pageContext.request.contextPath}/static/script/script.js"></script>
<script src="${pageContext.request.contextPath}/static/script/history-table.js"></script>
<script src="${pageContext.request.contextPath}/static/script/dialog.js"></script>
<script src="${pageContext.request.contextPath}/static/script/graph.js"></script>
<script src="${pageContext.request.contextPath}/static/script/hit-form.js"></script>
</body>
</html>