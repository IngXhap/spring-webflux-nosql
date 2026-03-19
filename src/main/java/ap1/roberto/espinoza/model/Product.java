package ap1.roberto.espinoza.model;



import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
 
import java.time.LocalDateTime;
 
@Document(collection = "product")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
 
    @Id
    private String id;
    
    private String name;
    private String description;
    private Double price;
    private String category;
    private Integer stock;
    private String brand;
    private String sku;
    private String state;
    
 
    
}
 