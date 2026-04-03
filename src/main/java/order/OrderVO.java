package order;

import java.sql.Timestamp;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderVO {
    private long orderId;
    private long userId; 
    private Timestamp orderDate;
    private int orderStatus;
    private int totalPrice;
    private String receiverName;
    private String receiverHp;
    private String deliveryAddress;
    private String deliveryDetailAddress;
}