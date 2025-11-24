<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>상품 상세</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/main.css">
</head>
<body>

<header class="header">
    <h1 class="logo-title">YJ Store</h1>

    <nav class="top-menu">
        <a href="${pageContext.request.contextPath}/product/list.do">상품 목록</a>
        <a href="${pageContext.request.contextPath}/index.jsp">메인으로</a>
    </nav>
</header>

<div class="detail-container">

    <img src="${pageContext.request.contextPath}/images/${product.img}" class="detail-img">

    <h2>${product.name}</h2>

    <p class="detail-price">${product.price}원</p>

    <a href="${pageContext.request.contextPath}/product/list.do" class="back-btn">← 목록으로</a>

</div>

</body>
</html>
