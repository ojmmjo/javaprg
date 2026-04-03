package cart;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class CartDAO {

	public List<CartVO> selectCartList(String memberId) {

	    List<CartVO> list = new ArrayList<>();

	    CartVO cart = new CartVO();
	    cart.setIsbn("1234");
	    cart.setQuantity(3);//책의 개수

	    list.add(cart);

	    return list;
	}

    public void insertCart(CartVO cart) {
        // TODO DB insert
    }

    public void deleteCart(String memberId) {
        // TODO DB delete
    }
}