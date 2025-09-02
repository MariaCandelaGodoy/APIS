package com.uade.tpo.demo.controllers.order;

import lombok.*;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private List<OrderProductRequest> orderProducts;
}
