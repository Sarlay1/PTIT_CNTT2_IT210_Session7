<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 4/13/2026
  Time: 10:06 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>

<h2>Thêm món ăn</h2>

<form action="/food/add" method="post" enctype="multipart/form-data">

    Tên món:
    <input type="text" name="name"/><br><br>

    Danh mục:
    <select name="category">
        <c:forEach var="c" items="${categories}">
            <option value="${c}">${c}</option>
        </c:forEach>
    </select><br><br>

    Giá:
    <input type="number" name="price"/><br><br>

    Ảnh:
    <input type="file" name="image"/><br><br>

    <button type="submit">Thêm</button>

</form>

<p style="color:red">${error}</p>
<p style="color:green">${success}</p>

</body>
</html>