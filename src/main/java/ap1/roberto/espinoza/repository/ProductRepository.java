package ap1.roberto.espinoza.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import ap1.roberto.espinoza.model.Product;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    
}
