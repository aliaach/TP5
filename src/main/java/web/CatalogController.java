package web;

import dao.CategoryRepository;
import dao.ProductRepository;
import entities.Category;
import entities.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogController {
    private final CategoryRepository catRepo;
    private final ProductRepository prodRepo;
    public CatalogController(CategoryRepository c, ProductRepository p){ this.catRepo=c; this.prodRepo=p; }

    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category c){
        Category saved = catRepo.save(c);
        return ResponseEntity.created(URI.create("/api/categories/"+saved.getId())).body(saved);
    }
    @GetMapping("/categories")
    public List<Category> allCategories(){ return catRepo.findAll(); }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestParam Long categoryId, @RequestBody Product p){
        Category cat = catRepo.findById(categoryId).orElseThrow();
        p.setCategory(cat);
        Product saved = prodRepo.save(p);
        return ResponseEntity.created(URI.create("/api/products/"+saved.getId())).body(saved);
    }
    @GetMapping("/products")
    public List<Product> allProducts(){ return prodRepo.findAll(); }
    @GetMapping("/products/{id}")
    public Product one(@PathVariable Long id){ return prodRepo.findById(id).orElseThrow(); }
}
