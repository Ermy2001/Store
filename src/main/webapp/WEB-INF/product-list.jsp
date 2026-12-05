<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.store.store.Model.entity.Product" %>
<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    String error = (String) request.getAttribute("error");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="fa" dir="rtl">
<head>
    <meta charset="UTF-8">
    <title>محصولات</title>
</head>
<body>

<h1>محصولات</h1>

<% if (error != null) { %>
<p style="color: red;"><%= error %></p>
<% } %>

<p>
    <a href="<%= ctx %>/products?action=form">محصول جدید</a>
    &nbsp;|&nbsp;
    <a href="<%= ctx %>/products">بارگذاری مجدد</a>
</p>

<table border="1" cellpadding="6" cellspacing="0">
    <tr>
        <th>شناسه</th>
        <th>نام</th>
        <th>قیمت</th>
        <th>موجودی</th>
        <th>فعال</th>
        <th>عملیات</th>
    </tr>

    <% if (products == null || products.isEmpty()) { %>
    <tr>
        <td colspan="6">هنوز محصولی ثبت نشده.</td>
    </tr>
    <% } else { %>
    <% for (Product p : products) { %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
        <td><%= p.getStock() %></td>
        <td><%= p.isActive() ? "بله" : "خیر" %></td>
        <td>
            <a href="<%= ctx %>/products?action=form&id=<%= p.getId() %>">ویرایش</a>
            &nbsp;|&nbsp;
            <a href="<%= ctx %>/products?action=delete&id=<%= p.getId() %>"
               onclick="return confirm('حذف شود؟');">حذف</a>
        </td>
    </tr>
    <% } %>
    <% } %>
</table>

</body>
</html>