package com.claujulian.etalent.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private int id;
    private LocalDateTime date;
    private BigDecimal total;
    private List<OrderLineResponse> lines;

    public OrderResponse(int id, LocalDateTime date, BigDecimal total, List<OrderLineResponse> lines) {
        this.id = id;
        this.date = date;
        this.total = total;
        this.lines = lines;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getdate() {
        return date;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public List<OrderLineResponse> getLines() {
        return lines;
    }
}
