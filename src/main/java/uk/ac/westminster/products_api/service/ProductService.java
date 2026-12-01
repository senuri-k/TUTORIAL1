package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.ProductRepository;
import uk.ac.westminster.products_api.error.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    //private List<Product> products = new ArrayList<>();
    //private Long nextId = 1L;
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;

    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product addProduct(Product product){
        return repository.save(product);
    }
    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
    public void deleteProduct(Long id){
        getProductById(id);
        repository.delete(id);

    }
    public List<Product> findByName(String name){
        return repository.findAll().stream()
                .filter(p ->p.getName().contains(name))
                .toList();
    }
    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();
        for (Product product : repository.findAll()){
            summaries.add(product.getSummary());
        }
        return summaries;
    }
}
