package site.kroaddy.api.soccer.player;

import java.util.List;

import site.kroaddy.api.soccer.common.Messenger;

public interface PlayerService {
    Messenger save(PlayerModel player);

    Messenger update(PlayerModel player);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<PlayerModel> players);

    Messenger findByKeyword(String keyword);
}
