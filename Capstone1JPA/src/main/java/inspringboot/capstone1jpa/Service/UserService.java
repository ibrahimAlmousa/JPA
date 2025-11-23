package inspringboot.capstone1jpa.Service;

import inspringboot.capstone1jpa.ApiResponse.ApiResponse;
import inspringboot.capstone1jpa.Model.MerchantStock;
import inspringboot.capstone1jpa.Model.Product;
import inspringboot.capstone1jpa.Model.User;
import inspringboot.capstone1jpa.Repository.MerchantStockRepository;
import inspringboot.capstone1jpa.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductService productService;
    private final MerchantStockRepository merchantStockRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User user) {
        User oldUser = userRepository.getById(id);

        if (oldUser == null) {
            return false;
        }

        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());

        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id) {
        User user = userRepository.getById(id);

        if (user == null) {
            return false;
        }

        userRepository.delete(user);
        return true;
    }

    public ArrayList<Product> searchProducts(String name) {
        List<Product> products = productService.getProducts();
        ArrayList<Product> result = new ArrayList<>();

        for (int i = 0; i < products.size(); i++)
            if (products.get(i).getName().toLowerCase().contains(name.toLowerCase()))
                result.add(products.get(i));

        return result;
    }

    public ArrayList<Product> getProductsByPriceRange(Integer categoryID, double min, double max) {
        List<Product> products = productService.getProducts();
        ArrayList<Product> result = new ArrayList<>();

        for (Product p : products) {
            if (p.getCategoryID().equals(categoryID) &&
                    p.getPrice() >= min &&
                    p.getPrice() <= max) {

                result.add(p);
            }
        }
        return result;
    }

    public ArrayList<Product> sortByPrice(Integer categoryID) {
        List<Product> products = productService.getProducts();
        ArrayList<Product> temp = new ArrayList<>();

        for (Product p : products)
            if (p.getCategoryID().equals(categoryID))
                temp.add(p);

        for (int i = 0; i < temp.size(); i++) {
            for (int j = 0; j < temp.size() - i - 1; j++) {
                if (temp.get(j).getPrice() > temp.get(j + 1).getPrice()) {
                    Product swap = temp.get(j);
                    temp.set(j, temp.get(j + 1));
                    temp.set(j + 1, swap);
                }
            }
        }

        return temp;
    }

    public ApiResponse buyProduct(Integer userID, Integer productID, Integer merchantID) {

        User user = null;
        List<User> users = getUsers();
        for (int i = 0; i < users.size(); i++)
            if (users.get(i).getId().equals(userID)) {
                user = users.get(i);
                break;
            }
        if (user == null)
            return new ApiResponse("user id not found");

        Product product = null;
        List<Product> products = productService.getProducts();
        for (int i = 0; i < products.size(); i++)
            if (products.get(i).getId().equals(productID)) {
                product = products.get(i);
                break;
            }
        if (product == null)
            return new ApiResponse("product id not found");

        MerchantStock merchantStock = null;
        List<MerchantStock> merchantStocks = merchantStockRepository.findAll();
        for (int i = 0; i < merchantStocks.size(); i++)
            if (merchantStocks.get(i).getProductid().equals(productID) &&
                    merchantStocks.get(i).getMerchantid().equals(merchantID)) {
                merchantStock = merchantStocks.get(i);
                break;
            }
        if (merchantStock == null)
            return new ApiResponse("merchant id not found");

        if (merchantStock.getStock() <= 0)
            return new ApiResponse("out of stock");

        if (user.getBalance() < product.getPrice())
            return new ApiResponse("the balance not allowed");

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());

        merchantStockRepository.save(merchantStock);
        userRepository.save(user);

        return new ApiResponse("success buy");
    }

    public ApiResponse buyProductWithDiscount(Integer userID, Integer productID, Integer merchantID, String discountCode) {

        User user = null;
        List<User> users = getUsers();
        for (int i = 0; i < users.size(); i++)
            if (users.get(i).getId().equals(userID)) {
                user = users.get(i);
                break;
            }
        if (user == null)
            return new ApiResponse("user id not found");

        Product product = null;
        List<Product> products = productService.getProducts();
        for (int i = 0; i < products.size(); i++)
            if (products.get(i).getId().equals(productID)) {
                product = products.get(i);
                break;
            }
        if (product == null)
            return new ApiResponse("product id not found");

        MerchantStock merchantStock = null;
        List<MerchantStock> merchantStocks = merchantStockRepository.findAll();
        for (int i = 0; i < merchantStocks.size(); i++)
            if (merchantStocks.get(i).getProductid().equals(productID) &&
                    merchantStocks.get(i).getMerchantid().equals(merchantID)) {
                merchantStock = merchantStocks.get(i);
                break;
            }
        if (merchantStock == null)
            return new ApiResponse("merchant id not found");

        if (merchantStock.getStock() <= 0)
            return new ApiResponse("out of stock");

        double discount = 0.0;
        if (discountCode != null) {
            if (discountCode.equals("10"))
                discount = 0.10;
            else if (discountCode.equals("20"))
                discount = 0.20;
            else if (discountCode.equals("50"))
                discount = 0.50;
            else
                return new ApiResponse("invalid discount code");
        }

        double finalPrice = product.getPrice() - (product.getPrice() * discount);

        if (user.getBalance() < finalPrice)
            return new ApiResponse("the balance not allowed");

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - finalPrice);

        merchantStockRepository.save(merchantStock);
        userRepository.save(user);

        return new ApiResponse("success buy");
    }
}
