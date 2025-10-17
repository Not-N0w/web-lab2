<%@ attribute name="hit" required="true" type="com.github.not.n0w.webLab2.model.Hit" %>

<%!
    public String formatCell(String content, int maxLength, int maxVisible, int minEnd) {
        if (content == null) return "";
        if (content.length() > maxLength) {
            String start = content.substring(0, Math.min(maxVisible, content.length()));
            String end = content.substring(Math.max(content.length() - minEnd, 0));
            return start + "..." + end;
        }
        return content;
    }

    public String formatCell(String content) {
        return formatCell(content, 7, 5, 2);
    }

    public String isHitText(boolean isHit) {
        return (isHit ? "Yes" : "No");
    }

%>
<tr>
    <td title="<%= hit.getX().toPlainString() %>"><%= formatCell(hit.getX().toPlainString()) %></td>
    <td title="<%= hit.getY().toPlainString() %>"><%= formatCell(hit.getY().toPlainString()) %></td>
    <td title="<%= hit.getR().toPlainString() %>"><%= formatCell(hit.getR().toPlainString()) %></td>
    <td title="<%= isHitText(hit.isHit()) %>"><%= isHitText(hit.isHit()) %></td>
    <td title="<%= hit.getExecutionTime() %>"><%= hit.getExecutionTime() %></td>
    <td title="<%= hit.getCurrentTime() %>"><%= hit.getCurrentTime() %></td>
</tr>