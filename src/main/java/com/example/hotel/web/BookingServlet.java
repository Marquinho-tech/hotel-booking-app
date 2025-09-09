package com.example.hotel.web;

import com.example.hotel.dao.BookingDAO;
import com.example.hotel.dao.RoomDAO;
import com.example.hotel.model.Booking;
import com.example.hotel.model.Room;
import com.example.hotel.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BookingServlet extends HttpServlet {

    private final BookingDAO bookingDAO = new BookingDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if ("/my".equals(path)) {
            User user = (User) req.getSession().getAttribute("user");
            if (user == null) {
                resp.sendRedirect(req.getContextPath() + "/auth");
                return;
            }
            req.setAttribute("bookings", bookingDAO.byUser(user));
            req.getRequestDispatcher("/WEB-INF/views/bookings.jsp").forward(req, resp);
        } else {
            Long roomId = Long.parseLong(req.getParameter("roomId"));
            req.setAttribute("room", roomDAO.find(roomId));
            req.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        try {
            Long roomId = Long.parseLong(req.getParameter("roomId"));
            LocalDate checkIn = LocalDate.parse(req.getParameter("checkIn"));
            LocalDate checkOut = LocalDate.parse(req.getParameter("checkOut"));
            int guests = Integer.parseInt(req.getParameter("guests"));

            if (!checkOut.isAfter(checkIn)) {
                req.setAttribute("error", "La fecha de salida debe ser posterior a la de entrada.");
                req.setAttribute("room", roomDAO.find(roomId));
                req.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(req, resp);
                return;
            }

            Room room = roomDAO.find(roomId);
            Booking b = new Booking();
            b.setUser(user);
            b.setRoom(room);
            b.setCheckIn(checkIn);
            b.setCheckOut(checkOut);
            b.setGuests(guests);

            bookingDAO.save(b);
            resp.sendRedirect(req.getContextPath() + "/booking/my");
        } catch (DateTimeParseException | NumberFormatException e) {
            req.setAttribute("error", "Datos de reserva inválidos.");
            req.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(req, resp);
        }
    }
}
