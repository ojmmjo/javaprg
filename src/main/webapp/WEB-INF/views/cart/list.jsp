<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="panel">
	<h2 style="margin-top:0;">장바구니</h2>
	<c:forEach var="cart" items="${cartList}">
    <div>
        <p>책: ${cart.productName}</p>
        <p>수량: ${cart.quantity}</p>
        <p>가격: ${cart.price}</p>
    </div>
</c:forEach>
<c:if test="${not empty msg}">
    <div style="color:red;">${msg}</div>
</c:if>
<!-- 주문 버튼 -->
<form action="${pageContext.request.contextPath}/cart/order" method="get">
    <button type="submit" class="btn">주문하기</button>
</form>
</div>
