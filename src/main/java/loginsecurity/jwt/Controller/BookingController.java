package loginsecurity.jwt.Controller;

import loginsecurity.jwt.Entity.Booking;
import loginsecurity.jwt.Service.BookingService;
import loginsecurity.jwt.Service.IMPL.BookingServiceIMPL;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @GetMapping(value = "/")
    public List<Booking> listBooking(){
        return  bookingService.listBooking();
    }

    @GetMapping(value = "{id}")
    public Booking getBooking(@PathVariable("id") Integer id){
        return bookingService.getBooking(id);
    }

    @DeleteMapping(value = "{id}")
    public void deleteBooking(@PathVariable("id") Integer id){
        bookingService.deleteBookin(id);
        return;
    }

    @PostMapping(value = "/")
    public Booking saveBooking(@RequestBody Booking booking) throws  Exception{
    return bookingService.saveBooking(booking);
    }

    @PutMapping(value = "{id}")
    public Booking updateBooking(@PathVariable("id") Integer id,@RequestBody Booking booking){
        return bookingService.updateBooking(id,booking);
    }

}
