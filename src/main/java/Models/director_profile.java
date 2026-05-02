package Models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "directorProfile")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class director_profile {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "profile_seq")
    @SequenceGenerator(name = "profile_seq", sequenceName = "profile_seq", allocationSize = 1)
    @Column(name = "director_profile_id")
    private Integer id;
    @Column(name = "bio")
    private String bio;

}
