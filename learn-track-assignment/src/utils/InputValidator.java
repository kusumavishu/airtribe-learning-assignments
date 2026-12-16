package utils;

import exception.InvalidInputException;

public final class InputValidator {
    private InputValidator(){}

    public static int positiveInt(
            String raw,
            String field
    )throws InvalidInputException {
        try{
            int n=Integer.parseInt(raw.trim());
            if(n>0)
                return n;
        }catch(NumberFormatException ignored){}
        throw new InvalidInputException(field+" must be a positive whole number.");
    }

    public static String required(
            String raw,
            String field
    )throws InvalidInputException{
        if(raw==null||raw.trim().isEmpty())
            throw new InvalidInputException(field+" cannot be empty.");
        return raw.trim();
    }
}

