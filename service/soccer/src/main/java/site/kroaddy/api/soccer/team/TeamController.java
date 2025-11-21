package site.kroaddy.api.soccer.team;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@RestController
@RequiredArgsConstructor
@RequestMapping("/soccer/teams")
public class TeamController {

    private final TeamService teamService;

    @PostMapping("")
    public Messenger save(TeamModel team) {
        Messenger messenger = teamService.save(team);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @PutMapping("/{id}")
    public Messenger update(TeamModel team) {
        Messenger messenger = teamService.update(team);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @DeleteMapping("/{id}")
    public Messenger delete(String id) {
        Messenger messenger = teamService.delete(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/id/{id}")
    public Messenger findById(String id) {
        Messenger messenger = teamService.findById(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/all")
    public Messenger findAll() {
        Messenger messenger = teamService.findAll();
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }
}
