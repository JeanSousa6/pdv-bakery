package io.github.js.point_of_sale.domain.product;

import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.model.Product;
import io.github.js.point_of_sale.domain.product.services.ProductRegister;
import io.github.js.point_of_sale.domain.product.services.ProductGetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("product")
public class ProductController {


   @Autowired
   private ProductRegister productRegister;
   @Autowired
   private ProductGetService productGetService;

   @GetMapping("/")
   public String test(){
       return "test";
   }


    @GetMapping("/{id}")
   public ResponseEntity<ProductDetail> getProduct(@PathVariable UUID id){
       ProductDetail detail = productGetService.ProductById(id);
       return ResponseEntity.status(HttpStatus.OK).body(detail);
    }

    @GetMapping("/product/{name}")
    public ResponseEntity<ProductDetail> getProductByName(@PathVariable String name){
        ProductDetail detail = productGetService.ProductByName(name);
        return ResponseEntity.status(HttpStatus.OK).body(detail);
    }

    @GetMapping("/productbarcode/{barcode}")
    public ResponseEntity<ProductDetail> getProductByBarcode(@PathVariable String barcode){
       ProductDetail detail = productGetService.ProductByBarcode(barcode);
       return ResponseEntity.status(HttpStatus.OK).body(detail);
    }

   @PostMapping
   public ResponseEntity<ProductDetail> register(@RequestBody @Valid ProductForm form){
       ProductDetail detail = productRegister.register(form);
        return ResponseEntity.status(HttpStatus.CREATED).body(detail);
   }

}
