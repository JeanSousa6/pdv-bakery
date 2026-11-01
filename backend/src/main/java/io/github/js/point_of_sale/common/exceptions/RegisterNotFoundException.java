package io.github.js.point_of_sale.common.exceptions;



public class RegisterNotFoundException extends RuntimeException {

    public RegisterNotFoundException(){
        super("Register not found.");
    }

}
