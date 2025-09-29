package com.sams.dao;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory() {
    }

    public static DAOFactory getInstance() {
        return (daoFactory == null) ? daoFactory = new DAOFactory() : daoFactory;
    }

    public <T extends SuperDAO> T getDAO(DAOTypes daoType) {
        switch (daoType) {
            case COURSE:
                return (T) new CourseDAOImpl();
            case STUDENT:
                return (T) new StudentDAOImpl();
            case LECTURER:
                return (T) new LecturerDAOImpl();
            case SUBJECT:
                return (T) new SubjectDAOImpl();
            case CLASS_SCHEDULE:
                return (T) new ClassScheduleDAOImpl();
            case ATTENDANCE:
                return (T) new AttendanceDAOImpl();
            default:
                return null;
        }
    }
}
