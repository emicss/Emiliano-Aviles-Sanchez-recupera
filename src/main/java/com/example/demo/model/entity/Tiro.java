import jakarta.persistence.*;

@ManyToOne
@JoinColumn(name="jugador_id")
private Jugador jugador;

@Entity
@Table(name = "tiro")
public class Tiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Double valor1;
    private Double valor2;


    private Double suma;
    private Boolean esGanador;
}
