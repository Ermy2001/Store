<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.store.store.Model.entity.Product" %>
<%
  Product product = (Product) request.getAttribute("product");
  boolean editMode = (product != null && product.getId() != null);
  String error = (String) request.getAttribute("error");
  String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="fa" dir="rtl">
<head>
  <meta charset="UTF-8">
  <title><%= editMode ? "ویرایش محصول" : "محصول جدید" %></title>
</head>
<body>

<h1><%= editMode ? "ویرایش محصول" : "محصول جدید" %></h1>

<% if (error != null) { %>
<p style="color: red;"><%= error %></p>
<% } %>

<form method="post" action="<%= ctx %>/products">

  <% if (editMode) { %>
  <input type="hidden" name="id" value="<%= product.getId() %>">
  <% } %>

  <p>
    <label for="name">نام</label><br>
    <input type="text" id="name" name="name" size="40"
           value="<%= editMode ? product.getName() : "" %>" required>
  </p>

  <p>
    <label for="price">قیمت</label><br>
    <input type="text" id="price" name="price" inputmode="decimal"
            value="<%= editMode ? product.getPrice() : "" %>" required>
  </p>

  <p>
    <label for="stock">موجودی</label><br>
    <input type="text" id="stock" name="stock" inputmode="numeric"
           value="<%= editMode ? product.getStock() : "" %>" required>
  </p>

  <p>
    <label for="categoryId">شناسه دسته‌بندی</label><br>
    <input type="text" id="categoryId" name="categoryId" inputmode="numeric"
           value="<%= editMode && product.getCategoryId() != null ? product.getCategoryId() : "" %>">
  </p>

  <p>
    <label>
      <input type="checkbox" name="isActive" value="true"
        <%= editMode && product.isActive() ? "checked" : "" %>>
      فعال
    </label>
  </p>

  <p>
    <button type="submit">ذخیره</button>
    <a href="<%= ctx %>/products">انصراف</a>
  </p>

</form>

</body>
</html>