package site.kroaddy.api.soccer.schedule;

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
@RequestMapping("/soccer/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("")
    public Messenger save(ScheduleModel schedule) {
        Messenger messenger = scheduleService.save(schedule);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @PutMapping("/{id}")
    public Messenger update(ScheduleModel schedule) {
        Messenger messenger = scheduleService.update(schedule);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @DeleteMapping("/{id}")
    public Messenger delete(String id) {
        Messenger messenger = scheduleService.delete(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/id/{id}")
    public Messenger findById(String id) {
        Messenger messenger = scheduleService.findById(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/all")
    public Messenger findAll() {
        Messenger messenger = scheduleService.findAll();
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }
}
