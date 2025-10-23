package loginsecurity.jwt.Service.IMPL;

import loginsecurity.jwt.Entity.Booking;
import loginsecurity.jwt.Repository.BookingRepository;
import loginsecurity.jwt.Service.BookingService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceIMPL implements BookingService {

    private  final BookingRepository bookingRepository;



    @Override
    public List<Booking> listBooking() {
        return bookingRepository.findAll() ;
    }

    @Override
    public Booking getBooking(Integer id) {
        return  bookingRepository.findAllById(id);
    }

    @Override
    public Booking saveBooking(Booking booking) {
        Booking bookingNew=Booking.builder()
                .user(booking.getUser())
                .sintetica(booking.getSintetica())
                .hora(booking.getHora())
                .price(booking.getPrice())
                .build();

        return bookingRepository.save(bookingNew);
    }

    @Override
    public Booking updateBooking(Integer id, Booking booking) {
        Booking bookingActu= bookingRepository.findAllById(id);

        bookingActu.setUser(booking.getUser());
        bookingActu.setSintetica(booking.getSintetica());
        bookingActu.setHora(booking.getHora());
        bookingActu.setPrice(booking.getPrice());

        return bookingRepository.save(bookingActu);
    }

    @Override
    public void deleteBookin(Integer id) {

    }
}
