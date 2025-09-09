package com.example.hotel.dao;

import com.example.hotel.model.Booking;
import com.example.hotel.model.User;
import com.example.hotel.persistence.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public class BookingDAO {

    public void save(Booking b) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(b);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    public List<Booking> byUser(User u) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT b FROM Booking b WHERE b.user = :u ORDER BY b.checkIn DESC", Booking.class)
                    .setParameter("u", u)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
