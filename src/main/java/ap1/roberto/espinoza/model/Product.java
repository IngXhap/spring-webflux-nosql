package ap1.roberto.espinoza.model;



import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

 

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("products")
public class Product {
 
    @Id
    @Column("id")
    private String id;
    
    @Column("name")
    private String name;

    @Column("description")
    private String description;

    @Column("price")
    private Double price;

    @Column("category")
    private String category;

    @Column("stock")
    private Integer stock;

    @Column("brand")
    private String brand;
    
    @Column("sku")
    private String sku;

    @Column("state")
    private String state;
    
 
    
}
 