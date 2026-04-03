<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="panel">
	<h2>주문이 완료되었습니다.</h2>

<c:if test="${not empty order}">

    <h3>주문 정보</h3>
    <p>주문 ID: ${order.orderId}</p>
    <p>사용자 ID: ${order.userId}</p>
    <p>주문일: ${order.orderDate}</p>

    <p>주문 상태:
    <c:choose>
        <c:when test="${order.orderStatus == 0}">주문완료</c:when>
        <c:when test="${order.orderStatus == 1}">배송중</c:when>
        <c:otherwise>배송완료</c:otherwise>
    </c:choose>
	</p>

    <p>총 가격: ${order.totalPrice}</p>

    <hr>

    <h3>배송 정보</h3>
    <p>수령인: ${order.receiverName}</p>
    <p>전화번호: ${order.receiverHp}</p>
    <p>배송지: ${order.deliveryAddress}</p>
    <p>상세주소: ${order.deliveryDetailAddress}</p>

</c:if>

<a href="${pageContext.request.contextPath}/" class="btn">홈으로</a>
</div>
