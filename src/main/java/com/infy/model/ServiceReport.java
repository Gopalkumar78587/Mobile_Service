package com.infy.model;

 

import java.util.List;

 

public class ServiceReport {

private int serviceId;

private String brand;

private List<String> issues;

private float serviceFee;

 

public ServiceReport(int serviceId, String brand, List<String> issues, float serviceFee) {

this.serviceId = serviceId;

this.brand = brand;

this.issues = issues;

this.serviceFee = serviceFee;

}

 

public int getServiceId() {

return serviceId;

}

 

public void setServiceId(int serviceId) {

this.serviceId = serviceId;

}

 

public String getBrand() {

return brand;

}

 

public void setBrand(String brand) {

this.brand = brand;

}

 

public List<String> getIssues() {

return issues;

}

 

public void setIssues(List<String> issues) {

this.issues = issues;

}

 

public float getServiceFee() {

return serviceFee;

}

 

public void setServiceFee(float serviceFee) {

this.serviceFee = serviceFee;

}

 

}