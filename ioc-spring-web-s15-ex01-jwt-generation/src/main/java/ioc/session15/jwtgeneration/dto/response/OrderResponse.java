package ioc.session15.jwtgeneration.dto.response;

import ioc.session15.jwtgeneration.entity.Order;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {
    private Long id;
    private String userEmail;
    private LocalDateTime createdDate;
    private String status;
    private BigDecimal totalMoney;

    public OrderResponse(Order order) {
        this.id = order.getId();
        this.userEmail = order.getUser().getEmail();
        this.createdDate = order.getCreatedDate();
        this.status = order.getStatus();
        this.totalMoney = order.getTotalMoney();
    }

    public Long getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getTotalMoney() {
        return totalMoney;
    }
}
