import { Component, signal } from "@angular/core";

@Component({
  selector: "app-register-products",
  imports: [],
  templateUrl: "./register-products.html",
  styleUrl: "./register-products.scss",
})



export class RegisterProducts {

      modalForm = signal(false); 

      showModal(){
          this.modalForm.set(true); 
      }

      closeModal(){
        this.modalForm.set(false); 
      }

}
