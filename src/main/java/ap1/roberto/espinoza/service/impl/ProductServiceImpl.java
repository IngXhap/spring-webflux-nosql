package ap1.roberto.espinoza.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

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
 
    @Override
    public Flux<Product> findAll() {
        return productRepository.findAll();
    }
 
    @Override
    public Mono<Product> findById(String id) {
        return productRepository.findById(id);
    }
 
    @Override
    public Mono<Product> save(Product product) {
        return productRepository.save(product);
    }
 
    @Override
    public Mono<Product> update(String id, Product product) {
        return productRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(product.getName());
                    existing.setDescription(product.getDescription());
                    existing.setPrice(product.getPrice());
                    existing.setCategory(product.getCategory());
                    existing.setStock(product.getStock());
                    existing.setBrand(product.getBrand());
                    existing.setSku(product.getSku());
                    existing.setState(product.getState());
                    return productRepository.save(existing);
                });
    }
 
    @Override
    public Mono<Void> deleteById(String id) {
        return productRepository.deleteById(id);
    }
}
