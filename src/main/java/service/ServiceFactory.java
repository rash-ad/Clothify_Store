package service;

import service.custom.Impl.EmployeeServiceImpl;
import service.custom.Impl.SupplierServiceImpl;
import util.ServiceType;

import static util.RepositoryType.EMPLOYEE;
import static util.RepositoryType.SUPPLIER;

public class ServiceFactory {
    private static ServiceFactory instance;

    private ServiceFactory(){}
    public static ServiceFactory getInstance(){
        return instance==null?instance=new ServiceFactory():instance;

    }

    public <T extends SuperService>T getServiceType(ServiceType serviceType){
        switch(serviceType){
            case EMPLOYEE:
                return (T) new EmployeeServiceImpl();
            case SUPPLIER:
                return (T) new SupplierServiceImpl();

        }
        return null;
    }
}
