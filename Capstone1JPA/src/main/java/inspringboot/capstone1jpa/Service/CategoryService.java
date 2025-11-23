package inspringboot.capstone1jpa.Service;

import inspringboot.capstone1jpa.Model.Category;
import inspringboot.capstone1jpa.Repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository ;

    public List<Category> getCategory(){
        return categoryRepository.findAll();
    }


    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer id , Category category) {
        Category oldCategory = categoryRepository.getById(id);

        if(oldCategory==null){
            return false ;
        }

        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true ;
    }
    public boolean delete(Integer id ){
        Category category = categoryRepository.getById(id);
        if(category==null)
            return false ;
        categoryRepository.delete(category);
        return true ;
    }

}
