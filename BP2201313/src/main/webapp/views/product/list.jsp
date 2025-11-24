<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>상품 목록</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/main.css">
</head>
<body>

<header class="header">
    <h1 class="logo-title">YJ Store</h1>

    <nav class="top-menu">
        <a href="${pageContext.request.contextPath}/index.jsp">메인으로</a>
    </nav>
</header>

<div class="page-title">상품 목록</div>

<div class="product-grid">
    <c:forEach var="p" items="${products}">
        <div class="product-card">
            <a href="detail.do?id=${p.id}">
                <img src="${pageContext.request.contextPath}/images/${p.img}" class="product-img">
            </a>
            <div class="product-name">${p.name}</div>
            <div class="product-price">${p.price}원</div>
        </div>
    </c:forEach>
</div>

</body>
</html>