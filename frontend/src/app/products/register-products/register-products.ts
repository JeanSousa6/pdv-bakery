import { Component, signal, OnInit, inject } from "@angular/core";
import {FormControl, FormGroup, Validators, ReactiveFormsModule } from "@angular/forms";
import { ProductsService } from "../products-service";
import { ProductDetail, ProductForm } from "../products-data";
import { ValidationErrorResponse } from "../../commom/validation/validation-error-response";


interface RegisterProductsForm{
     name: FormControl<string>;
     category: FormControl<string | null>;
     barcode: FormControl<string | null>;
     stockQuantity: FormControl<number | null>;
     price: FormControl<number | null>;
}

@Component({
  selector: "app-register-products",
  imports: [ReactiveFormsModule],
  templateUrl: "./register-products.html",
  styleUrl: "./register-products.scss",
})

export class RegisterProducts implements OnInit {

     modalForm = signal(false); 
      showModal(){
          this.modalForm.set(true); 
      }
      closeModal(){
        this.modalForm.set(false); 
      }
     
      form! : FormGroup<RegisterProductsForm>;
      service = inject(ProductsService); 

      ngOnInit(): void {
        this.form = new FormGroup<RegisterProductsForm>({
          name: new FormControl('' , {nonNullable: true, validators: Validators.required}),
          category: new FormControl<string | null>(null),
          barcode: new FormControl<string | null>(null),
          stockQuantity: new FormControl( null, {validators:[  Validators.required , Validators.min(0)]}),
          price: new FormControl( null, { validators: [Validators.required , Validators.min(0.01)]})

        });
      }


      handleSubmit(){

        const dataProduct = this.form.value as ProductForm; 
        
        console.log(dataProduct); 
        this.service.register(dataProduct).subscribe({
            next: (response: ProductDetail) => {
              console.log('response received from server ' , response); 

            },

            error: (error) => this.onApiError(error)
              
        });

      }


      private ValidationError(error: ValidationErrorResponse){
        error.invalidData.forEach(ci => {
            const control = this.form.get(ci.field);
          
            if(control){
              control.setErrors({ apiError : ci.error});
              control.markAllAsTouched(); 
            }

        })
      }

      private onApiError(response: any) : void {

        if(response.status === 422){
          this.ValidationError(response.error)
          return;
        }
        


      }

}