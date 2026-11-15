import { Component, signal, OnInit } from "@angular/core";
import {FormControl, FormGroup, Validators, ReactiveFormsModule } from "@angular/forms";

interface RegisterProductsForm{
     name: FormControl<string>;
     category: FormControl<string | null>;
     barcode: FormControl<string | null>;
     stockQuantity: FormControl<number>;
     price: FormControl<number>;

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

      ngOnInit(): void {
        this.form = new FormGroup<RegisterProductsForm>({
          name: new FormControl('' , {nonNullable: true, validators: Validators.required}),
          category: new FormControl<string | null>(null),
          barcode: new FormControl<string | null>(null),
          stockQuantity: new FormControl(0 , {nonNullable: true, validators:[  Validators.required , Validators.min(0)]}),
          price: new FormControl(0, {nonNullable: true, validators: [Validators.required , Validators.min(0.01)]})

        });
      }


      handleSubmit(){
        console.log(this.form.value); 

      }
   
     
   

}
