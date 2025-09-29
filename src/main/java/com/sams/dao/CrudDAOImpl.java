package com.sams.dao;

import com.sams.db.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.List;

public class CrudDAOImpl<T, ID extends Serializable> implements CrudDAO<T, ID> {

    protected Session getSession() {
        return HibernateUtil.getSessionFactory().openSession();
    }

    private final Class<T> entityClass;

    public CrudDAOImpl() {
        this.entityClass = (Class<T>) ((ParameterizedType) this.getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }

    @Override
    public boolean save(T entity) throws Exception {
        try (Session session = getSession()) {
            session.beginTransaction();
            session.save(entity);
            session.getTransaction().commit();
            return true;
        }
    }

    @Override
    public boolean update(T entity) throws Exception {
        try (Session session = getSession()) {
            session.beginTransaction();
            session.update(entity);
            session.getTransaction().commit();
            return true;
        }
    }

    @Override
    public boolean delete(ID id) throws Exception {
        try (Session session = getSession()) {
            session.beginTransaction();
            T entity = session.get(entityClass, id);
            if (entity != null) {
                session.delete(entity);
                session.getTransaction().commit();
                return true;
            }
            return false;
        }
    }

    @Override
    public T find(ID id) throws Exception {
        try (Session session = getSession()) {
            return session.get(entityClass, id);
        }
    }

    @Override
    public List<T> findAll() throws Exception {
        try (Session session = getSession()) {
            return session.createQuery("FROM " + entityClass.getName(), entityClass).list();
        }
    }
}
