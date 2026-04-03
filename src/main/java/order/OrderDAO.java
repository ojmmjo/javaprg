package order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDAO {

    @Autowired
    private DataSource dataSource;

    // 주문 저장
    public void insertOrder(OrderVO order) {
        String sql = "INSERT INTO orders(user_id, order_status, total_price, receiver_name, receiver_hp, delivery_address, delivery_detail_address) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, order.getUserId());
            ps.setInt(2, order.getOrderStatus());
            ps.setInt(3, order.getTotalPrice());
            ps.setString(4, order.getReceiverName());
            ps.setString(5, order.getReceiverHp());
            ps.setString(6, order.getDeliveryAddress());
            ps.setString(7, order.getDeliveryDetailAddress());

            ps.executeUpdate();

            // 생성된 order_id 가져오기
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    order.setOrderId(rs.getLong(1));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertOrderItem(OrderItemVO item) {
        String sql = "INSERT INTO order_items(order_id, isbn, quantity, order_price) VALUES (?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, item.getOrderId());
            ps.setString(2, item.getIsbn());
            ps.setInt(3, item.getQuantity());
            ps.setInt(4, item.getOrderPrice());

            ps.executeUpdate(); 

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateTotalPrice(OrderVO order) {

        String sql = "UPDATE orders SET total_price=? WHERE order_id=?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, order.getTotalPrice());   // 총 가격
            ps.setLong(2, order.getOrderId());     // 주문 ID

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public List<OrderItemVO> selectOrderItems(long orderId) {

	    List<OrderItemVO> list = new ArrayList<>();

	    String sql = "SELECT * FROM order_items WHERE order_id = ?";

	    try (Connection conn = dataSource.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setLong(1, orderId);

	        try (ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                OrderItemVO item = new OrderItemVO();

	                item.setOrderItemId(rs.getLong("order_item_id"));
	                item.setOrderId(rs.getLong("order_id"));
	                item.setIsbn(rs.getString("isbn"));
	                item.setQuantity(rs.getInt("quantity"));
	                item.setOrderPrice(rs.getInt("order_price"));

	                list.add(item);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
    
    
}