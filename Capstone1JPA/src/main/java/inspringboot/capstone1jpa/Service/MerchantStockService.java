package inspringboot.capstone1jpa.Service;

import inspringboot.capstone1jpa.Model.MerchantStock;
import inspringboot.capstone1jpa.Model.Product;
import inspringboot.capstone1jpa.Repository.MerchantStockRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getMerchantStocks() {
        return merchantStockRepository.findAll();
    }

    public boolean addMerchantStock(MerchantStock merchantStock) {

        boolean productExists = false;
        boolean merchantExists = false;

        List<Product> products = productService.getProducts();
        for (int i = 0; i < products.size(); i++)
            if (products.get(i).getId().equals(merchantStock.getProductid()))
                productExists = true;

        var merchants = merchantService.getMerchants();
        for (int i = 0; i < merchants.size(); i++)
            if (merchants.get(i).getId().equals(merchantStock.getMerchantid()))
                merchantExists = true;

        if (!productExists || !merchantExists)
            return false;

        merchantStockRepository.save(merchantStock);
        return true;
    }

    public boolean updateMerchantStock(Integer id, MerchantStock merchantStock) {
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);

        if (oldMerchantStock == null)
            return false;

        oldMerchantStock.setProductid(merchantStock.getProductid());
        oldMerchantStock.setMerchantid(merchantStock.getMerchantid());
        oldMerchantStock.setStock(merchantStock.getStock());

        merchantStockRepository.save(oldMerchantStock);
        return true;
    }

    public boolean deleteMerchantStock(Integer id) {
        MerchantStock merchantStock = merchantStockRepository.getById(id);

        if (merchantStock == null)
            return false;

        merchantStockRepository.delete(merchantStock);
        return true;
    }

    public boolean addMoreStocks(Integer productid, Integer merchantid, int amount) {

        var merchantStocks = merchantStockRepository.findAll();

        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getProductid().equals(productid) &&
                    merchantStocks.get(i).getMerchantid().equals(merchantid)) {

                int newStock = merchantStocks.get(i).getStock() + amount;
                merchantStocks.get(i).setStock(newStock);
                merchantStockRepository.save(merchantStocks.get(i));
                return true;
            }
        }
        return false;
    }

    public ArrayList<MerchantStock> getAlmostOver(Integer merchantID) {
        ArrayList<MerchantStock> result = new ArrayList<>();
        var merchantStocks = merchantStockRepository.findAll();

        for (MerchantStock m : merchantStocks) {
            if (m.getMerchantid().equals(merchantID) && m.getStock() < 10) {
                result.add(m);
            }
        }
        return result;
    }

    public ArrayList<Product> getMerchantProducts(Integer merchantID) {
        ArrayList<Product> result = new ArrayList<>();

        var merchantStocks = merchantStockRepository.findAll();
        var products = productService.getProducts();

        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getMerchantid().equals(merchantID)) {
                for (int j = 0; j < products.size(); j++)
                    if (products.get(j).getId().equals(merchantStocks.get(i).getProductid()))
                        result.add(products.get(j));
            }
        }
        return result;
    }
}
