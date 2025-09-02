package com.uade.tpo.demo.controllers.productos;

import com.uade.tpo.demo.controllers.productos.ProductRequest;
import com.uade.tpo.demo.entity.Category;
import com.uade.tpo.demo.entity.Product;
import com.uade.tpo.demo.entity.User;
import com.uade.tpo.demo.repository.CategoryRepository;
import com.uade.tpo.demo.repository.UserRepository;
import com.uade.tpo.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest productRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        String userEmail = ((UserDetails) authentication.getPrincipal()).getUsername();

        Optional<Category> optionalCategory = categoryRepository.findById(productRequest.getCategoryId());
        Optional<User> optionalSeller = userRepository.findByEmail(userEmail);

        if (optionalCategory.isEmpty() || optionalSeller.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Category category = optionalCategory.get();
        User seller = optionalSeller.get();

        Product product = Product.builder()
                .nombre(productRequest.getNombre())
                .descripcion(productRequest.getDescripcion())
                .precio(productRequest.getPrecio())
                .stock(productRequest.getStock())
                .imagenUrl(productRequest.getImagenUrl())
                .descuento(productRequest.getDescuento())
                .category(category)
                .seller(seller)
                .build();

        Product savedProduct = productService.crearProducto(product);

        return ResponseEntity.ok(savedProduct);
    }
}
