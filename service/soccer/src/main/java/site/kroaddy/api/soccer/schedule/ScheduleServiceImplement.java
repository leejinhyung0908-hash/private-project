package site.kroaddy.api.soccer.schedule;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImplement implements ScheduleService {
    private final ScheduleRepository scheduleRepository;

    @Override
    public Messenger save(ScheduleModel schedule) {
        return null;
    }

    @Override
    public Messenger saveAll(List<ScheduleModel> schedules) {
        return null;
    }

    @Override
    public Messenger update(ScheduleModel schedule) {
        return null;
    }

    @Override
    public Messenger delete(String id) {
        return null;
    }

    @Override
    public Messenger findById(String id) {
        return null;
    }

    @Override
    public Messenger findAll() {
        return null;
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        return null;
    }
}
