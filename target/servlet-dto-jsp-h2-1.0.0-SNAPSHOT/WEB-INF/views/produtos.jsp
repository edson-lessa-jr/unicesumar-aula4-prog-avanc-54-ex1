<%@ page import="java.util.*, br.com.exemplo.dto.ProdutoDTO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Produtos</title>
  <style>
    table { border-collapse: collapse; width: 100%%; }
    th, td { border: 1px solid #ddd; padding: 8px; }
    tr:nth-child(even) { background-color: #f2f2f2; }
    .promo { background: #fff6d5; font-weight: bold; }
    .badge { padding: 2px 6px; border-radius: 4px; background: #ffcc00; }
  </style>
</head>
<body>
  <h1>Lista de Produtos</h1>
  <%
    List produtos = (List) request.getAttribute("produtos");
  %>
  <table>
    <thead>
      <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Preço</th>
        <th>Promoção</th>
      </tr>
    </thead>
    <tbody>
    <%
      if (produtos != null) {
        for (int i = 0; i < produtos.size(); i++) {
          ProdutoDTO p = (ProdutoDTO) produtos.get(i);
          boolean destaque = p.isPromocao();
    %>
      <tr class="<%= destaque ? "promo" : "" %>">
        <td><%= p.getId() %></td>
        <td><%= p.getNome() %></td>
        <td><%= p.getPrecoFormatado() %></td>
        <td>
          <%
            if (p.isPromocao()) {
          %>
            <span class="badge">Em Promoção</span>
          <%
            } else {
              out.print("-");
            }
          %>
        </td>
      </tr>
    <%
        }
      } else {
    %>
      <tr><td colspan="4">Nenhum produto disponível.</td></tr>
    <%
      }
    %>
    </tbody>
  </table>
  <p><a href="<%= request.getContextPath() %>/">Voltar</a></p>
</body>
</html>
