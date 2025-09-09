package com.example.hotel.dao;

import com.example.hotel.model.Hotel;
import com.example.hotel.persistence.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public class HotelDAO {
    public List<Hotel> searchByCity(String city) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT h FROM Hotel h WHERE LOWER(h.city) LIKE LOWER(:c)", Hotel.class)
                    .setParameter("c", "%" + city + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Hotel find(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Hotel.class, id);
        } finally {
            em.close();
        }
    }
}
