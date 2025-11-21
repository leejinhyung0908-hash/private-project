package site.kroaddy.api.soccer.player;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import site.kroaddy.api.soccer.team.Team;

@Entity
@Table(name = "players")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String playerUk;

    private String playerName;

    private String ePlayerName;

    private String nickname;

    private String joinYyyy;

    private String position;

    private Integer backNo;

    private String nation;

    private LocalDate birthDate;

    private String solar;

    private Integer height;
    private Integer weight;

    private String teamUk;

    // team_id → team(team_id)
    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;
}
