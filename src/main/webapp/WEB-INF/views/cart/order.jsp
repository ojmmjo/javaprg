<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="panel">
<form action="${pageContext.request.contextPath}/cart/order" method="post">
    <h2>배송 정보 입력</h2>

    <label>수령인 이름</label>
    <input type="text" name="receiverName" required>

    <label>전화번호</label>
    <input type="text" name="receiverHp" required>

    <label>배송지</label>
    <input type="text" name="deliveryAddress" required>

    <label>상세 주소</label>
    <input type="text" name="deliveryDetailAddress" required>

    <button type="submit" class="btn">주문하기</button>
</form>
</div>