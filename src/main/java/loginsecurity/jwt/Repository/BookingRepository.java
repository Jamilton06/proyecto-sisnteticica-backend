package loginsecurity.jwt.Repository;

import loginsecurity.jwt.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Integer> {


    public Booking findAllById(Integer id);

}
