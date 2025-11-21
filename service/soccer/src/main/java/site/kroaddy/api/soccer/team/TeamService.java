package site.kroaddy.api.soccer.team;

import java.util.List;

import site.kroaddy.api.soccer.common.Messenger;

public interface TeamService {
    Messenger save(TeamModel team);

    Messenger update(TeamModel team);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<TeamModel> teams);

    Messenger findByKeyword(String keyword);
}
