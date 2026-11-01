package io.github.js.point_of_sale.common.validation;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private List<InvalidData> invalidData;

    private ValidationResult(List<InvalidData> invalidData) {
        this.invalidData = invalidData;
    }

    public static ValidationResult newResult(){
        return new ValidationResult(new ArrayList<>());
    }

    public void add(InvalidData invalidData){
        this.invalidData.add(invalidData);
    }

    public boolean isInvalid(){
        return !invalidData.isEmpty();
    }

    public List<InvalidData> getInvalidData() {
        return invalidData;
    }

}


