<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>상품 등록</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/main.css">
</head>
<body>

<header class="header">
    <h1 class="logo-title">상품 등록</h1>

    <nav class="top-menu">
        <a href="${pageContext.request.contextPath}/product/list.do">상품 목록</a>
        <a href="${pageContext.request.contextPath}/index.jsp">메인</a>
    </nav>
</header>

<div class="form-container">
    <form action="insert.do" method="post">

        <label>상품명</label>
        <input type="text" name="name" required>

        <label>가격</label>
        <input type="number" name="price" required>

        <label>이미지 파일명</label>
        <input type="text" name="img" placeholder="yj1.jpg" required>

        <button type="submit" class="btn-submit">상품 등록</button>
    </form>
</div>

</body>
</html>
