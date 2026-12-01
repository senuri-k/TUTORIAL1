package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.ProductRepository;
import uk.ac.westminster.products_api.model.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

   private final Map<Long,Product> store = new HashMap<>();
   private Long nextId = 1L;

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values()) {
        };
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if(product.getId()==null){
            product.setId(nextId);
            nextId++;
        }
        store.put(product.getId(),product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
