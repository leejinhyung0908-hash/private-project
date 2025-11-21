package site.kroaddy.api.soccer.stadium;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@Service
@RequiredArgsConstructor
public class StadiumServiceImplement implements StadiumService {
    private final StadiumRepository stadiumRepository;

    @Override
    public Messenger save(StadiumModel stadium) {
        return null;
    }

    @Override
    public Messenger saveAll(List<StadiumModel> stadiums) {
        return null;
    }

    @Override
    public Messenger update(StadiumModel stadium) {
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
