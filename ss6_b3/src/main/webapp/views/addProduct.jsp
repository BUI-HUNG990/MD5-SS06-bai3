<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Thêm sản phẩm</title>
</head>
<body>
<h2>Thêm sản phẩm mới</h2>
<form action="/products/add" method="post">
    Tên sản phẩm: <input type="text" name="name" /><br/>
    Số lượng: <input type="number" name="quantity" /><br/>
    Giá: <input type="number" name="price" step="0.01" /><br/>
    <input type="submit" value="Thêm mới" />
</form>
</body>
</html>
