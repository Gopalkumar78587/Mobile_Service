package com.infy.validator;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.infy.exception.MobileServiceException;
import com.infy.model.ServiceRequest;

public class Validator {

    public void validate(ServiceRequest service) throws MobileServiceException{    
        if(!isValidBrand(service.getBrand())) {
            throw new MobileServiceException("Validator.INVALID_BRAND");
        }
        if(!isValidIssues(service.getIssues())) {
            throw new MobileServiceException("Validator.INVALID_NO_OF_ISSUES");
        }
        if(!isValidIMEINumber(service.getiMEINumber())) {
            throw new MobileServiceException("Validator.INVALID_IMEI_NUMBER");
        }
        if(!isValidContactNumber(service.getContactNumber())) {
            throw new MobileServiceException("Validator.INVALID_CONTACT_NUMBER");
        }
        if(!isValidCustomerName(service.getCustomerName())) {
            throw new MobileServiceException("Validator.INVALID_CUSTOMER_NAME");
        }
    }    

    
    // validates the brand
    // brand should always start with a upper case alphabet 
    // and can be followed by one or more alphabets (lower case or upper case) 
    public Boolean isValidBrand(String brand){
        if(brand == null)
            return false;
        brand = brand.trim();
        return brand.matches("^[A-Z][a-zA-Z]+$");
    }

    // validates the list of issues
    // checks if the list is null or empty
    public Boolean isValidIssues(List<String> issues) {
        return issues != null && !issues.isEmpty();
    }

    // validates the IMEINumber
    // it should be a 16 digit number 
    public Boolean isValidIMEINumber(Long iMEINumber) {
        if(iMEINumber == null)
            return false;
        String s = String.valueOf(iMEINumber);
        return s.matches("\\d{16}");
    }
    // validates the contact number
    // should contain 10 numeric characters and should not contain 10 repetitive characters
    public Boolean isValidContactNumber(Long contactNumber) {
        if(contactNumber == null)
            return false;
        String s = String.valueOf(contactNumber);
        if(!s.matches("\\d{10}"))
            return false;
        Set<Character> unique = s.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.toSet());
        return unique.size() != 1;
    }

    // validates the customer name
    // should contain at least one word and each word separated by a single space should contain at least one letter.
    // the first letter of every word should be an upper case character 
    public Boolean isValidCustomerName(String customerName) {
        if(customerName == null)
            return false;
        customerName = customerName.trim();
        String pattern = "^[A-Z][A-Za-z]+( [A-Z][A-Za-z]+)*$";
        return customerName.matches(pattern);
    }
}