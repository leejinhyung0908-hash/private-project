package site.kroaddy.api.soccer.schedule;

import java.util.List;

import site.kroaddy.api.soccer.common.Messenger;

public interface ScheduleService {
    Messenger save(ScheduleModel schedule);

    Messenger update(ScheduleModel schedule);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<ScheduleModel> schedules);

    Messenger findByKeyword(String keyword);
}
