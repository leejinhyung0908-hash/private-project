package site.kroaddy.api.soccer.player;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@Service
@RequiredArgsConstructor
public class PlayerServiceImplement implements PlayerService {
    private final PlayerRepository playerRepository;

    @Override
    public Messenger save(PlayerModel player) {
        return null;
    }

    @Override
    public Messenger saveAll(List<PlayerModel> players) {
        return null;
    }

    @Override
    public Messenger update(PlayerModel player) {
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
        try {

            List<Player> players = playerRepository.findAll();

            if (players.isEmpty()) {

                return Messenger.builder()
                        .code(200)
                        .message("등록된 선수가 없습니다.")
                        .build();
            }

            String message = players.stream()
                    .map(player -> String.format(
                            "ID: %d, 이름: %s, 포지션: %s, 등번호: %s, 팀: %s",
                            player.getId(),
                            player.getPlayerName() != null ? player.getPlayerName() : "N/A",
                            player.getPosition() != null ? player.getPosition() : "N/A",
                            player.getBackNo() != null ? player.getBackNo().toString() : "N/A",
                            player.getTeam() != null && player.getTeam().getTeamName() != null
                                    ? player.getTeam().getTeamName()
                                    : "N/A"))
                    .collect(Collectors.joining("\n"));

            String finalMessage = String.format("총 %d명의 선수 정보:\n%s", players.size(), message);

            return Messenger.builder()
                    .code(200)
                    .message(finalMessage)
                    .build();
        } catch (Exception e) {

            return Messenger.builder()
                    .code(500)
                    .message("선수 정보 조회 중 오류가 발생했습니다: " + e.getMessage())
                    .build();
        }
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        try {
            List<Player> players = playerRepository.findByKeyword(keyword);

            if (players.isEmpty()) {
                return Messenger.builder()
                        .code(200)
                        .message("검색 결과가 없습니다.")
                        .build();
            }

            String message = players.stream()
                    .map(p -> String.format(
                            "ID: %d, 이름: %s, 포지션: %s, 등번호: %s, 팀: %s",
                            p.getId(),
                            p.getPlayerName() != null ? p.getPlayerName() : "N/A",
                            p.getPosition() != null ? p.getPosition() : "N/A",
                            p.getBackNo() != null ? p.getBackNo().toString() : "N/A",
                            p.getTeam() != null && p.getTeam().getTeamName() != null ? p.getTeam().getTeamName()
                                    : "N/A"))
                    .collect(Collectors.joining("\n"));

            String finalMessage = String.format("총 %d명의 선수 정보:\n%s", players.size(), message);

            return Messenger.builder()
                    .code(200)
                    .message(finalMessage)
                    .build();

        } catch (Exception e) {
            return Messenger.builder()
                    .code(500)
                    .message("선수 검색 중 오류가 발생했습니다: " + e.getMessage())
                    .build();
        }
    }

}
