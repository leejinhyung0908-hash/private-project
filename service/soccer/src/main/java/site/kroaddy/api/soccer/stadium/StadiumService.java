package site.kroaddy.api.soccer.stadium;

import java.util.List;

import site.kroaddy.api.soccer.common.Messenger;

public interface StadiumService {
    Messenger save(StadiumModel stadium);

    Messenger update(StadiumModel stadium);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<StadiumModel> stadiums);

    Messenger findByKeyword(String keyword);
}
