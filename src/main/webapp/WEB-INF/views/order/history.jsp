<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<div class="panel">
    <h2>주문내역</h2>

    <c:if test="${not empty orderList}">
        <c:forEach var="order" items="${orderList}">
            <div style="margin-bottom:16px; border:1px solid #ddd; padding:12px;">
                <p>주문번호: ${order.orderId}</p>
                <p>총 금액: ${order.totalPrice}</p>
                <p>주문 상태: 
                    <c:choose>
                        <c:when test="${order.orderStatus == 0}">주문완료</c:when>
                        <c:when test="${order.orderStatus == 1}">배송중</c:when>
                        <c:otherwise>배송완료</c:otherwise>
                    </c:choose>
                </p>

                <!-- 주문내역 확인 버튼 -->
                <a href="${pageContext.request.contextPath}/order/history?orderId=${order.orderId}" 
                   class="btn">
                   주문내역 확인
                </a>
            </div>
        </c:forEach>
    </c:if>

    <c:if test="${empty orderList}">
        <div>주문내역이 없습니다.</div>
    </c:if>

    <!-- 상세 주문 -->
    <c:if test="${not empty order}">
        <h3>주문 상세</h3>
        <p>주문번호: ${order.orderId}</p>
        <p>총 금액: ${order.totalPrice}</p>
        <p>주문 상태: 
            <c:choose>
                <c:when test="${order.orderStatus == 0}">주문완료</c:when>
                <c:when test="${order.orderStatus == 1}">배송중</c:when>
                <c:otherwise>배송완료</c:otherwise>
            </c:choose>
        </p>
        <p>수령인: ${order.receiverName}</p>
        <p>전화번호: ${order.receiverHp}</p>
        <p>배송지: ${order.deliveryAddress} ${order.deliveryDetailAddress}</p>
    </c:if>
</div>