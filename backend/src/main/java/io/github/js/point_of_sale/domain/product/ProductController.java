package io.github.js.point_of_sale.domain.product;

import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.model.Product;
import io.github.js.point_of_sale.domain.product.services.ProductRegister;
import io.github.js.point_of_sale.domain.product.services.ProductGetService;
import io.github.js.point_of_sale.domain.product.services.ProductUpdateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.RequestScope;

import java.util.UUID;

@RestController
@RequestMapping("product")
@CrossOrigin("*")
public class ProductController {



   @Autowired
   private ProductRegister productRegister;
   @Autowired
   private ProductGetService productGetService;
   @Autowired
   private ProductUpdateService productUpdateService;

    @GetMapping("/")
    public String test(){
        return "test";
    }


    @GetMapping
    public ResponseEntity<ProductDetail> getProduct(
            @RequestParam(required = false) UUID id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String barcode
    ){
        if(id != null){
            return ResponseEntity.ok(productGetService.ProductById(id));
        }
        if(name != null){
            return ResponseEntity.ok(productGetService.ProductByName(name));
        }
        if(barcode != null){
            return ResponseEntity.ok(productGetService.ProductByBarcode(barcode));
        }
        return ResponseEntity.badRequest().build();
    }


   @PostMapping
   public ResponseEntity<ProductDetail> register(@RequestBody @Valid ProductForm form){
       ProductDetail detail = productRegister.register(form);
        return ResponseEntity.status(HttpStatus.CREATED).body(detail);
   }


   @PutMapping("{id}")
    public ResponseEntity<Void> update(
            @PathVariable UUID id,
            @RequestBody ProductForm productForm
   ){
        productUpdateService.update(id, productForm);
        return ResponseEntity.noContent().build();
   }

}
