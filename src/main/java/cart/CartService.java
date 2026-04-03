package cart;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    private CartDAO cartDAO;

    // 장바구니 목록 조회
    public List<CartVO> getCartList(String memberId) {
        return cartDAO.selectCartList(memberId);
    }

    // 장바구니 추가
    public void addCart(CartVO cart) {
        cartDAO.insertCart(cart);
    }

    // 장바구니 비우기
    public void clearCart(String memberId) {
        cartDAO.deleteCart(memberId);
    }
}