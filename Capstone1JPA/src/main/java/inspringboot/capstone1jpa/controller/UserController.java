package inspringboot.capstone1jpa.controller;

import inspringboot.capstone1jpa.ApiResponse.ApiResponse;
import inspringboot.capstone1jpa.Model.User;
import inspringboot.capstone1jpa.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        userService.addUser(user);
        return ResponseEntity.status(200)
                .body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @Valid @RequestBody User user,
                                        Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        if (userService.updateUser(id, user))
            return ResponseEntity.status(200)
                    .body(new ApiResponse("User updated successfully"));

        return ResponseEntity.status(400)
                .body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        if (userService.deleteUser(id))
            return ResponseEntity.status(200)
                    .body(new ApiResponse("User deleted successfully"));

        return ResponseEntity.status(400)
                .body(new ApiResponse("User not found"));
    }

    @GetMapping("/search-products/{name}")
    public ResponseEntity<?> searchProducts(@PathVariable String name) {
        var result = userService.searchProducts(name);

        if (result.isEmpty())
            return ResponseEntity.status(400)
                    .body(new ApiResponse("No matching products found"));

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/products-range/{categoryID}/{min}/{max}")
    public ResponseEntity<?> getProductsByRange(@PathVariable Integer categoryID,
                                                @PathVariable double min,
                                                @PathVariable double max) {

        var result = userService.getProductsByPriceRange(categoryID, min, max);

        if (result.isEmpty())
            return ResponseEntity.status(400)
                    .body(new ApiResponse("No products found in this range for this category"));

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/sort-by-price/{categoryID}")
    public ResponseEntity<?> sortByPrice(@PathVariable Integer categoryID) {
        return ResponseEntity.status(200).body(userService.sortByPrice(categoryID));
    }

    @PutMapping("/buy/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userID,
                                        @PathVariable Integer productID,
                                        @PathVariable Integer merchantID) {

        var response = userService.buyProduct(userID, productID, merchantID);

        if (response.getMessage().equals("success buy"))
            return ResponseEntity.status(200).body(response);

        return ResponseEntity.status(400).body(response);
    }

    @PutMapping("/buy-with-discount/{userID}/{productID}/{merchantID}/{code}")
    public ResponseEntity<?> buyProductWithDiscount(@PathVariable Integer userID, @PathVariable Integer productID, @PathVariable Integer merchantID, @PathVariable String code) {

        var response = userService.buyProductWithDiscount(userID, productID, merchantID, code);

        if (response.getMessage().startsWith("success"))
            return ResponseEntity.status(200).body(response);

        return ResponseEntity.status(400).body(response);
    }
}
