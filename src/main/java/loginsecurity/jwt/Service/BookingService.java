package loginsecurity.jwt.Service;

import loginsecurity.jwt.Entity.Booking;

import java.util.List;

public interface BookingService {

    public List<Booking> listBooking();

    public Booking getBooking(Integer id);

    public Booking saveBooking(Booking booking);

    public Booking updateBooking(Integer id, Booking booking);
    public  void deleteBookin(Integer id);
}
