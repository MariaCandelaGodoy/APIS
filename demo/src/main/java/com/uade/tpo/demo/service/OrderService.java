package com.uade.tpo.demo.service;

import com.uade.tpo.demo.controllers.order.OrderRequest;
import com.uade.tpo.demo.controllers.order.OrderProductRequest;
import com.uade.tpo.demo.entity.Order;
import com.uade.tpo.demo.entity.OrderProduct;
import com.uade.tpo.demo.entity.Product;
import com.uade.tpo.demo.entity.User;
import com.uade.tpo.demo.entity.State;
import com.uade.tpo.demo.repository.OrderProductRepository;
import com.uade.tpo.demo.repository.OrderRepository;
import com.uade.tpo.demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderProductRepository orderProductRepository;

    @Transactional
    public Order createOrder(OrderRequest orderRequest, User user) {
        Order order = new Order();
        order.setUser(user);
        order.setState(State.PENDING);
        
        List<OrderProduct> orderProducts = new ArrayList<>();
        Double total = 0.0;

        for (OrderProductRequest opRequest : orderRequest.getOrderProducts()) {
            Optional<Product> optionalProduct = productRepository.findById(opRequest.getProductId());
            if (optionalProduct.isEmpty()) {
                throw new IllegalArgumentException("Producto no encontrado con ID: " + opRequest.getProductId());
            }

            Product product = optionalProduct.get();
            if (product.getStock() < opRequest.getQuantity()) {
                throw new IllegalArgumentException("No hay suficiente stock para el producto: " + product.getNombre());
            }

            // Descontar el stock del producto
            product.setStock(product.getStock() - opRequest.getQuantity());
            productRepository.save(product);

            // Calcular el total
            total += product.getPrecio() * opRequest.getQuantity() * (1 - (product.getDescuento() != null ? product.getDescuento() : 0));

            // Crear y guardar la relación OrderProduct
            OrderProduct orderProduct = new OrderProduct();
            orderProduct.setOrder(order);
            orderProduct.setProduct(product);
            orderProduct.setQuantity(opRequest.getQuantity());
            orderProducts.add(orderProduct);
        }

        order.setOrderProducts(orderProducts);
        Order savedOrder = orderRepository.save(order);
        
        // Guardar las relaciones OrderProduct
        orderProducts.forEach(op -> op.setOrder(savedOrder));
        orderProductRepository.saveAll(orderProducts);

        return savedOrder;
    }
}
