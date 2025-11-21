package site.kroaddy.api.soccer.team;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import site.kroaddy.api.soccer.player.Player;
import site.kroaddy.api.soccer.stadium.Stadium;

@Entity
@Table(name = "teams")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String teamUk;

    private String regionName;

    private String teamName;

    private String eTeamName;

    private String origYyyy;

    private String zipCode1;

    private String zipCode2;

    private String address;

    private String ddd;

    private String tel;

    private String fax;

    private String homepage;

    private String owner;

    @ManyToOne
    @JoinColumn(name = "stadium_id")
    private Stadium stadium;

    // 🔹 관계 설정
    @OneToMany(mappedBy = "team")
    private List<Player> players;

    private String stadiumUk;

    // @OneToMany(mappedBy = "homeTeam", cascade = CascadeType.ALL)
    // private List<Schedule> homeSchedules;

    // @OneToMany(mappedBy = "awayTeam", cascade = CascadeType.ALL)
    // private List<Schedule> awaySchedules;
}
