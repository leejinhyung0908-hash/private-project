package site.kroaddy.api.soccer.stadium;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import site.kroaddy.api.soccer.schedule.Schedule;
import site.kroaddy.api.soccer.team.Team;

@Entity
@Table(name = "stadiums")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Stadium {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stadiumUk;

    private String hometeamUk;

    private String stadiumName;

    private Integer seatCount;

    private String address;

    private String ddd;

    private String tel;

    // ✅ stadium.hometeam_id → team.team_id
    @OneToMany(mappedBy = "stadium")
    private List<Team> teams;

    @OneToMany(mappedBy = "stadium")
    private List<Schedule> schedules;

    // 🔹 schedule.stadium_id → stadium.stadium_id
    // @OneToMany(mappedBy = "stadium", cascade = CascadeType.ALL)
    // private List<Schedule> schedules;
}
