package inspringboot.capstone1jpa.Service;

import inspringboot.capstone1jpa.Model.Merchant;
import inspringboot.capstone1jpa.Repository.MerchantRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository ;

    public List<Merchant> getMerchants(){
        return merchantRepository.findAll();
    }


    public void addMerchant(Merchant merchant) {
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer id, Merchant merchant) {
        Merchant oldMerchant = merchantRepository.getById(id);

        if(oldMerchant==null){
            return false ;
        }
        oldMerchant.setName(merchant.getName());
        return true ;
    }

    public boolean deleteMerchant(Integer id) {
        Merchant merchant = merchantRepository.getById(id);

        if(merchant==null){
            return false ;
        }

        merchantRepository.delete(merchant);
        return true ;
    }

}

