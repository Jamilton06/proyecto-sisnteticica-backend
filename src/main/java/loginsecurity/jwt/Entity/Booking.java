package loginsecurity.jwt.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@Builder // contruuir los objetos
@NoArgsConstructor
@Table(name = "bookig")
public class Booking {

    @Id
    @GeneratedValue
    Integer id;

    String user;
    String sintetica;
    String hora;
    Integer price;


}
