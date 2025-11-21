package site.kroaddy.api.soccer.player;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long>, PlayerRepositoryCustom {
    // findAll은 PlayerRepositoryCustom에서 구현
}
