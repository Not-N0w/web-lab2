<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>lab2</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/style.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/graph.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/header.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style/result.css">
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
                    <%@ include file="WEB-INF/jsp/includes/result.jspf" %>
                </td>
            </tr>
        </table>

        <script>
            const isInteractive = false;
            const globalY = null;
            const globalX = null;
            const globalR = <%= hit.getR() %>;
            const hits = [{
                x: "<%= hit.getX().toPlainString() %>",
                y: "<%= hit.getY().toPlainString() %>",
                r: "<%= hit.getR().toPlainString() %>",
                isHit: <%= hit.isHit() %>,
                executionTime: <%= hit.getExecutionTime() %>,
                currenTime: "<%= hit.getCurrentTime() %>"
            }];
        </script>

        <script src="${pageContext.request.contextPath}/static/script/dialog.js"></script>
        <script src="${pageContext.request.contextPath}/static/script/graph.js"></script>
        <script src="${pageContext.request.contextPath}/static/script/result.js"></script>
    </body>
</html>