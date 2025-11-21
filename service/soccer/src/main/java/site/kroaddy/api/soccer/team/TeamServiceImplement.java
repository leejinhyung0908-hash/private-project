package site.kroaddy.api.soccer.team;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@Service
@RequiredArgsConstructor
public class TeamServiceImplement implements TeamService {
    private final TeamRepository teamRepository;

    @Override
    public Messenger save(TeamModel team) {
        return null;
    }

    @Override
    public Messenger saveAll(List<TeamModel> teams) {
        return null;
    }

    @Override
    public Messenger update(TeamModel team) {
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
