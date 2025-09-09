package com.example.hotel.web;

import com.example.hotel.dao.HotelDAO;
import com.example.hotel.dao.RoomDAO;
import com.example.hotel.model.Hotel;
import com.example.hotel.model.Room;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class FrontController extends HttpServlet {

    private final HotelDAO hotelDAO = new HotelDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null || "/".equals(path)) {
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }
        switch (path) {
            case "/search":
                String city = req.getParameter("city");
                if (city == null) city = "";
                req.setAttribute("hotels", hotelDAO.searchByCity(city));
                req.getRequestDispatcher("/WEB-INF/views/hotels.jsp").forward(req, resp);
                break;
            case "/rooms":
                Long hotelId = Long.parseLong(req.getParameter("hotelId"));
                List<Room> rooms = roomDAO.byHotel(hotelId);
                Hotel hotel = rooms.isEmpty() ? null : rooms.get(0).getHotel();
                req.setAttribute("hotel", hotel);
                req.setAttribute("rooms", rooms);
                req.getRequestDispatcher("/WEB-INF/views/rooms.jsp").forward(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
