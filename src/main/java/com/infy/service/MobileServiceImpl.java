package com.infy.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.infy.dao.MobileServiceDAO;
import com.infy.dao.MobileServiceDAOImpl;
import com.infy.exception.MobileServiceException;
import com.infy.model.ServiceReport;
import com.infy.model.ServiceRequest;
import com.infy.model.Status;
import com.infy.validator.Validator;

public class MobileServiceImpl implements MobileService{
    private MobileServiceDAO dao=new MobileServiceDAOImpl();
    private Validator validator=new Validator();
    @Override
    public ServiceRequest registerRequest(ServiceRequest service) throws MobileServiceException {
        try {
            validator.validate(service);
            Float cost = calculateEstimateCost(service.getIssues());
            if(cost <= 0) {
                throw new MobileServiceException("Service.INVALID_ISSUES");
            }
            service.setServiceFee(cost);
            service.setStatus(Status.ACCEPTED);
            service.setTimeOfRequest(LocalDateTime.now());
            ServiceRequest request = dao.registerRequest(service);
            return request;
        }catch (Exception e) {
            throw new MobileServiceException(e.getMessage());
        }
    }

    @Override
    public Float calculateEstimateCost(List<String> issues) throws MobileServiceException {
        float cost = 0f;
        for(String issue : issues) {
            if(issue.equalsIgnoreCase("battery")) {
                cost += 10f;
            }else if(issue.equalsIgnoreCase("camera")) {
                cost += 5f;
            }else if(issue.equalsIgnoreCase("screen")) {
                cost += 15f;
            }
        }
        return cost;
    }

    @Override
    public List<ServiceReport> getServices(Status status) throws MobileServiceException {
        List<ServiceRequest> request = dao.getServices();
        List<ServiceReport> reports;
        try {
            reports = request.stream().filter(service -> service.getStatus() == status).map(this::convertToReport).collect(Collectors.toList());
            if(reports.size() == 0)
                throw new MobileServiceException("Service.NO_RECORDS_FOUND");
            return reports;
        } catch (Exception e) {
            throw new MobileServiceException(e.getMessage());
        }
    }
    private ServiceReport convertToReport(ServiceRequest request) {
        return new ServiceReport(request.getServiceId(), request.getBrand(), request.getIssues(), request.getServiceFee());
    }

}