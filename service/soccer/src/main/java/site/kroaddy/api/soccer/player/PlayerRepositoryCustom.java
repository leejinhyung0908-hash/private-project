package site.kroaddy.api.soccer.player;

import java.util.List;

public interface PlayerRepositoryCustom {
    List<Player> findAll();

    List<Player> findByKeyword(String keyword);
}
