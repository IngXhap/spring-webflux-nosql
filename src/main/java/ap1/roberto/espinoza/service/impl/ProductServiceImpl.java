package ap1.roberto.espinoza.service.impl;

import java.util.UUID;

import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;

import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ap1.roberto.espinoza.model.Product;
import ap1.roberto.espinoza.repository.ProductRepository;
import ap1.roberto.espinoza.service.ProductService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final R2dbcEntityTemplate template;  



    @Override
public Flux<Product> findAll() {
    return template.select(Product.class).all(); 
}

    @Override
    public Mono<Product> findById(String id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado: " + id)));
    }

    @Override
public Mono<Product> create(Product product) {
    product.setId(UUID.randomUUID().toString());
    return template.insert(Product.class).using(product)
            .onErrorMap(
                ex -> ex.getMessage() != null && ex.getMessage().contains("products_sku_key"),
                ex -> new ResponseStatusException(HttpStatus.CONFLICT, "El SKU ya existe: " + product.getSku())
            );
}

    @Override
public Mono<Product> update(String id, Product product) {
    return productRepository.findById(id)
            .switchIfEmpty(Mono.error(new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Producto no encontrado: " + id)))
            .flatMap(existing -> {
                existing.setName(product.getName());
                existing.setDescription(product.getDescription());
                existing.setPrice(product.getPrice());
                existing.setStock(product.getStock());
                existing.setCategory(product.getCategory());
                existing.setBrand(product.getBrand());
                existing.setSku(product.getSku());
                existing.setState(product.getState());
                return template.update(Product.class)
                        .matching(org.springframework.data.relational.core.query.Query.query(
                                org.springframework.data.relational.core.query.Criteria.where("id").is(id)))
                        .apply(org.springframework.data.relational.core.query.Update
                                .update("name", existing.getName())
                                .set("description", existing.getDescription())
                                .set("price", existing.getPrice())
                                .set("stock", existing.getStock())
                                .set("category", existing.getCategory())
                                .set("brand", existing.getBrand())
                                .set("sku", existing.getSku())
                                .set("state", existing.getState()))
                        .thenReturn(existing);
            });
}

    @Override
public Mono<Void> delete(String id) {
    org.springframework.data.relational.core.query.Query q = 
        org.springframework.data.relational.core.query.Query.query(
            org.springframework.data.relational.core.query.Criteria.where("id").is(id));
    
    return template.delete(Product.class)
            .matching(q)
            .all()
            .flatMap(count -> {
                System.out.println("🗑️ Filas eliminadas: " + count);
                if (count == 0) {
                    return Mono.<Void>error(new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Producto no encontrado: " + id));
                }
                return Mono.<Void>empty();
            });
}


}