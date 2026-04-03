package cart;

import java.util.List;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import order.OrderItemVO;
import order.OrderService;
import order.OrderVO;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // 1. 장바구니 목록
    @GetMapping("/list")
    public String list(Model model, HttpSession session) {
        String userId = (String) session.getAttribute("userId");
        List<CartVO> cartList = cartService.getCartList(userId);
        if (cartList == null || cartList.isEmpty()) {
            model.addAttribute("msg", "장바구니가 비어있습니다.");
            model.addAttribute("mainpage", "cart/list");
            return "layout";
        }
        model.addAttribute("cartList", cartList);
        model.addAttribute("mainpage", "cart/list");
        return "layout";
    }

    // 2. 주문폼 이동 (GET)
    @GetMapping("/order")
    public String orderForm(Model model,HttpSession session) {
    	String userId = (String) session.getAttribute("userId");
        List<CartVO> cartList = cartService.getCartList(userId);
        if (cartList == null || cartList.isEmpty()) {
            model.addAttribute("msg", "장바구니가 비어있습니다.");
            model.addAttribute("mainpage", "cart/list");
            return "layout";
        }
        model.addAttribute("mainpage", "cart/order");
        return "layout";
    }

    // 3. 주문하기 (POST)
    @PostMapping("/order")
    public String orderSubmit(@RequestParam String receiverName,
                              @RequestParam String receiverHp,
                              @RequestParam String deliveryAddress,
                              @RequestParam String deliveryDetailAddress,
                              HttpSession session,
                              Model model) {

    	
    	if (session.getAttribute("userId") == null) {
    		System.out.println("로그인하세요");
            session.setAttribute("userId", "1"); 
        }
        String userId = (String) session.getAttribute("userId");
        List<CartVO> cartList = cartService.getCartList(userId);
        if (cartList == null || cartList.isEmpty()) {
            model.addAttribute("msg", "장바구니가 비어있습니다.");
            model.addAttribute("mainpage", "cart/list");
            return "layout";
        }
        
        
        // 주문 생성
        OrderVO order = orderService.createOrder(
                Long.parseLong(userId),
                receiverName,
                receiverHp,
                deliveryAddress,
                deliveryDetailAddress
        );
        List<OrderItemVO> orderItemList = orderService.getOrderItems(order.getOrderId());

        model.addAttribute("order", order);
        model.addAttribute("orderItemList", orderItemList);
        model.addAttribute("mainpage", "cart/success");
        return "layout";
    }
}