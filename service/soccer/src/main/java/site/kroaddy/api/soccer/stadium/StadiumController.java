package site.kroaddy.api.soccer.stadium;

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
@RequestMapping("/soccer/stadiums")
public class StadiumController {

    private final StadiumService stadiumService;

    @PostMapping("")
    public Messenger save(StadiumModel stadium) {
        Messenger messenger = stadiumService.save(stadium);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @PutMapping("/{id}")
    public Messenger update(StadiumModel stadium) {
        Messenger messenger = stadiumService.update(stadium);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @DeleteMapping("/{id}")
    public Messenger delete(String id) {
        Messenger messenger = stadiumService.delete(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/id/{id}")
    public Messenger findById(String id) {
        Messenger messenger = stadiumService.findById(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/all")
    public Messenger findAll() {
        Messenger messenger = stadiumService.findAll();
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }
}
