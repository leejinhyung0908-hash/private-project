package site.kroaddy.api.soccer.player;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;
import site.kroaddy.api.soccer.team.Team;

@Repository
public class PlayerRepositoryImplement implements PlayerRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Player> findAll() {
        // team_uk로 조인하여 Player ID와 team_uk를 가져옴
        String sql = "SELECT DISTINCT p.id, p.team_uk FROM players p " +
                "LEFT JOIN teams t ON p.team_uk = t.team_uk";

        Query idQuery = entityManager.createNativeQuery(sql);

        @SuppressWarnings("unchecked")
        List<Object[]> results = idQuery.getResultList();

        if (results.isEmpty()) {
            return List.of();
        }

        // Player ID 리스트 추출
        List<Long> playerIds = results.stream()
                .map(row -> ((Number) row[0]).longValue())
                .collect(Collectors.toList());

        // team_uk로 Team 조회
        List<String> teamUks = results.stream()
                .map(row -> (String) row[1])
                .filter(uk -> uk != null)
                .distinct()
                .collect(Collectors.toList());

        // team_uk로 Team 조회
        Map<String, Team> teamMap = teamUks.stream()
                .map(uk -> {
                    String jpql = "SELECT t FROM Team t WHERE t.teamUk = :teamUk";
                    TypedQuery<Team> query = entityManager.createQuery(jpql, Team.class);
                    query.setParameter("teamUk", uk);
                    return query.getResultList().stream().findFirst().orElse(null);
                })
                .filter(team -> team != null)
                .collect(Collectors.toMap(Team::getTeamUk, team -> team));

        // Player 조회
        String jpql = "SELECT DISTINCT p FROM Player p WHERE p.id IN :ids";
        TypedQuery<Player> query = entityManager.createQuery(jpql, Player.class);
        query.setParameter("ids", playerIds);
        List<Player> players = query.getResultList();

        // Player에 Team 설정
        players.forEach(player -> {
            if (player.getTeamUk() != null) {
                Team team = teamMap.get(player.getTeamUk());
                if (team != null) {
                    player.setTeam(team);
                }
            }
        });

        return players;
    }

    @Override
    public List<Player> findByKeyword(String keyword) {
        // PostgreSQL에서 한글 검색을 위해 ILIKE 직접 사용
        // QueryDSL의 booleanTemplate에서 파라미터 바인딩 문제로 인해 네이티브 SQL 사용
        String searchPattern = "%" + keyword + "%";

        // 네이티브 SQL을 사용하여 ILIKE 검색 수행 (PostgreSQL 전용)
        // team_uk로 조인
        String sql = "SELECT DISTINCT p.id, p.team_uk FROM players p " +
                "LEFT JOIN teams t ON p.team_uk = t.team_uk " +
                "WHERE p.player_name ILIKE :pattern " +
                "OR p.position ILIKE :pattern " +
                "OR t.team_name ILIKE :pattern";

        Query idQuery = entityManager.createNativeQuery(sql);
        idQuery.setParameter("pattern", searchPattern);

        @SuppressWarnings("unchecked")
        List<Object[]> results = idQuery.getResultList();

        if (results.isEmpty()) {
            return List.of();
        }

        // Player ID 리스트 추출
        List<Long> playerIds = results.stream()
                .map(row -> ((Number) row[0]).longValue())
                .collect(Collectors.toList());

        // team_uk로 Team 조회
        List<String> teamUks = results.stream()
                .map(row -> (String) row[1])
                .filter(uk -> uk != null)
                .distinct()
                .collect(Collectors.toList());

        // team_uk로 Team 조회
        Map<String, Team> teamMap = teamUks.stream()
                .map(uk -> {
                    String jpql = "SELECT t FROM Team t WHERE t.teamUk = :teamUk";
                    TypedQuery<Team> query = entityManager.createQuery(jpql, Team.class);
                    query.setParameter("teamUk", uk);
                    return query.getResultList().stream().findFirst().orElse(null);
                })
                .filter(team -> team != null)
                .collect(Collectors.toMap(Team::getTeamUk, team -> team));

        // Player 조회
        String jpql = "SELECT DISTINCT p FROM Player p WHERE p.id IN :ids";
        TypedQuery<Player> query = entityManager.createQuery(jpql, Player.class);
        query.setParameter("ids", playerIds);
        List<Player> players = query.getResultList();

        // Player에 Team 설정
        players.forEach(player -> {
            if (player.getTeamUk() != null) {
                Team team = teamMap.get(player.getTeamUk());
                if (team != null) {
                    player.setTeam(team);
                }
            }
        });

        return players;
    }
}
