package io.github.js.point_of_sale.common.exceptions;

import io.github.js.point_of_sale.common.validation.InvalidData;

import java.util.List;

public class ValidationException extends  RuntimeException{

    private final List<InvalidData> invalidData;

    public ValidationException(List<InvalidData> invalidData){
        super("Validation Error. ");
        this.invalidData = invalidData;

    }

    public List<InvalidData> getInvalidData() {
        return invalidData;
    }
}
