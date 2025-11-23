package inspringboot.capstone1jpa.Service;

import inspringboot.capstone1jpa.Model.Category;
import inspringboot.capstone1jpa.Model.Product;
import inspringboot.capstone1jpa.Repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public boolean addProduct(Product product) {

        boolean categoryExists = false;

        List<Category> categories = categoryService.getCategory();
        for (int i = 0; i < categories.size(); i++)
            if (categories.get(i).getId().equals(product.getCategoryID()))
                categoryExists = true;

        if (!categoryExists)
            return false;

        productRepository.save(product);
        return true;
    }

    public boolean updateProduct(Integer id, Product product) {
        Product oldProduct = productRepository.getById(id);

        if (oldProduct == null) {
            return false;
        }

        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryID(product.getCategoryID());

        productRepository.save(oldProduct);
        return true;
    }

    public boolean deleteProduct(Integer id) {
        Product product = productRepository.getById(id);

        if (product == null) {
            return false;
        }

        productRepository.delete(product);
        return true;
    }
}
