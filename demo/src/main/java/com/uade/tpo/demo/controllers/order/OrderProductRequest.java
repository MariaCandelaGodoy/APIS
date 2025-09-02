package com.uade.tpo.demo.controllers.order;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductRequest {

    private Long productId;
    private Integer quantity;
}

