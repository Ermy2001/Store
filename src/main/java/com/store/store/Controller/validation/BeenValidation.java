package com.store.store.Controller.validation;

import jakarta.validation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BeenValidation <T>{
    public Map<String,String> validate(T t){

        ValidatorFactory validatorFactory = Validation.buildDefaultValidatorFactory();
        Validator validator = validatorFactory.getValidator();

        Set<ConstraintViolation<T>> violations = validator.validate(t);
        Map<String,String> errors = new HashMap<>();
        for (ConstraintViolation<T> violation : violations){
            errors.put(violation.getPropertyPath().toString(), violation.getMessage());
        }
        return errors;
    }
}
