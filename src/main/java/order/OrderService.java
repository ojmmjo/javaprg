package order;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import book.BookDAO;
import book.BookVO;
import cart.CartService;
import cart.CartVO;

@Service
public class OrderService {

    @Autowired
    private OrderDAO orderDAO;

    @Autowired
    private CartService cartService;
    
    @Autowired
    private BookDAO bookDAO;

  
    public OrderVO createOrder(long userId,
                               String receiverName,
                               String receiverHp,
                               String deliveryAddress,
                               String deliveryDetailAddress) {

        List<CartVO> cartList = cartService.getCartList(String.valueOf(userId));

        int totalPrice = 0;
        
        OrderVO order = new OrderVO();
        order.setUserId(userId);
        order.setOrderStatus(0);
        order.setReceiverName(receiverName);
        order.setReceiverHp(receiverHp);
        order.setDeliveryAddress(deliveryAddress);
        order.setDeliveryDetailAddress(deliveryDetailAddress);

        orderDAO.insertOrder(order);
        
        for (CartVO cart : cartList) {

        	String isbn = cart.getIsbn();
        	
        	int quantity = cart.getQuantity();
        	
            int bookPrice = bookDAO.getPriceByIsbn(cart.getIsbn());

            int price = bookPrice * quantity();

            totalPrice += price;

            OrderItemVO item = new OrderItemVO();
            item.setIsbn(isbn);
            item.setQuantity(quantity);
            item.setOrderPrice(price);
            orderDAO.insertOrderItem(item);
        }
        
        order.setTotalPrice(totalPrice);
        orderDAO.updateTotalPrice(order);

        

        cartService.clearCart(String.valueOf(userId));

        return order;
    }

	private int quantity() {
		// TODO Auto-generated method stub
		return 0;
	}

	public List<OrderItemVO> getOrderItems(long orderId) {
		// TODO Auto-generated method stub
		return orderDAO.selectOrderItems(orderId);
	}
}