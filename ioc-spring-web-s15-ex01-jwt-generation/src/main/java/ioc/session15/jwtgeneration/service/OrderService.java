package ioc.session15.jwtgeneration.service;

import ioc.session15.jwtgeneration.dto.request.OrderItemRequest;
import ioc.session15.jwtgeneration.dto.request.OrderRequest;
import ioc.session15.jwtgeneration.dto.response.OrderResponse;
import ioc.session15.jwtgeneration.entity.Order;
import ioc.session15.jwtgeneration.entity.OrderItem;
import ioc.session15.jwtgeneration.entity.Product;
import ioc.session15.jwtgeneration.entity.User;
import ioc.session15.jwtgeneration.repository.OrderItemRepository;
import ioc.session15.jwtgeneration.repository.OrderRepository;
import ioc.session15.jwtgeneration.repository.ProductRepository;
import ioc.session15.jwtgeneration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setTotalMoney(BigDecimal.ZERO);

        order = orderRepository.save(order);

        BigDecimal totalMoney = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setPriceBuy(product.getPrice());

            orderItemRepository.save(orderItem);

            BigDecimal itemTotal = product.getPrice().multiply(new BigDecimal(itemReq.getQuantity()));
            totalMoney = totalMoney.add(itemTotal);
        }

        order.setTotalMoney(totalMoney);
        order = orderRepository.save(order);

        return new OrderResponse(order);
    }

    public List<OrderResponse> getMyOrders(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUserId(user.getId())
                .stream().map(OrderResponse::new).collect(Collectors.toList());
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream().map(OrderResponse::new).collect(Collectors.toList());
    }

    public OrderResponse updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return new OrderResponse(orderRepository.save(order));
    }
}
