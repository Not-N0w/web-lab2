<%@ tag import="com.github.not.n0w.webLab2.model.Hit" %>
<%@ tag import="java.util.List" %>
<%@ attribute name="inHits" required="true" type="java.util.List" %>

<%
    if(inHits != null) {
        List<Hit> hitList = (List<Hit>) inHits;
        for (Hit hit : hitList) {
%>
    <historyTable:historyTableRow hit="<%= hit %>" />
<%
        }
    }
%>