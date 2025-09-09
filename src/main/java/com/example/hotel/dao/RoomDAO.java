package com.example.hotel.dao;

import com.example.hotel.model.Room;
import com.example.hotel.persistence.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public class RoomDAO {
    public List<Room> byHotel(Long hotelId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT r FROM Room r WHERE r.hotel.id = :hid", Room.class)
                    .setParameter("hid", hotelId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Room find(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Room.class, id);
        } finally {
            em.close();
        }
    }
}
