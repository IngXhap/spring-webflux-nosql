package ap1.roberto.espinoza.controller;

import ap1.roberto.espinoza.model.Product;
import ap1.roberto.espinoza.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Obtener todos los productos")
    public Flux<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public Mono<Product> findById(@PathVariable String id) {  
        return productService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear producto")
    public Mono<Product> create(@RequestBody Product product) {
        return productService.create(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar producto")
    public Mono<Product> update(@PathVariable String id, @RequestBody Product product) { 
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar producto")
    public Mono<Void> delete(@PathVariable String id) {  
        return productService.delete(id);
    }
}