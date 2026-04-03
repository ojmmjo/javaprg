package order;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemVO {
    private long orderItemId;
    private long orderId;
    private String isbn;
    private int quantity;
    private int orderPrice;
}