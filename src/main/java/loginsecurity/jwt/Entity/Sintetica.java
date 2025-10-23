package loginsecurity.jwt.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder // contruuir los objetos
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "sintetica", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"name"})})
public class Sintetica {

    @Id
    @GeneratedValue
    Integer id;

    String name;
    Integer id_establecimiento;

}
