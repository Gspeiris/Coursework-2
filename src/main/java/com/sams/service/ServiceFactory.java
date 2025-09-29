package com.sams.service;

public class ServiceFactory {
    private static ServiceFactory serviceFactory;

    private ServiceFactory() {
    }

    public static ServiceFactory getInstance() {
        return (serviceFactory == null) ? serviceFactory = new ServiceFactory() : serviceFactory;
    }

    public <T extends SuperService> T getService(ServiceTypes serviceType) {
        switch (serviceType) {
            case COURSE:
                return (T) new CourseServiceImpl();
            case STUDENT:
                return (T) new StudentServiceImpl();
            case LECTURER:
                return (T) new LecturerServiceImpl();
            case SUBJECT:
                return (T) new SubjectServiceImpl();
            case CLASS_SCHEDULE:
                return (T) new ClassScheduleServiceImpl();
            case ATTENDANCE:
                return (T) new AttendanceServiceImpl();
            default:
                return null;
        }
    }
}
