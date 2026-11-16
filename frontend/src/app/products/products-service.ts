import { Injectable , inject } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { ProductDetail, ProductForm } from "./products-data";
import { Observable } from "rxjs";


@Injectable({
  providedIn: "root",
})

export class ProductsService {


    http = inject(HttpClient);

    register(data: ProductForm) : Observable<ProductDetail> {
        const url = 'http://localhost:8080/product';
        return this.http.post<ProductDetail>(url , data); 
    }
    

}
