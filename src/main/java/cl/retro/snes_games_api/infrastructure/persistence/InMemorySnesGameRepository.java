package cl.retro.snes_games_api.infrastructure.persistence;

import cl.retro.snes_games_api.domain.SnesGame;
import cl.retro.snes_games_api.domain.SnesGameRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySnesGameRepository implements SnesGameRepository {

    private final Map<Long, SnesGame> storage = new ConcurrentHashMap<>();

    public InMemorySnesGameRepository() {
        storage.put(1L, new SnesGame(1L, "Chrono Trigger", 1995, "RPG"));
        storage.put(2L, new SnesGame(2L, "Super Metroid", 1994, "Action-Adventure"));
        storage.put(3L, new SnesGame(3L, "Donkey Kong Country 2", 1995, "Platformer"));
    }

    @Override
    public List<SnesGame> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public Optional<SnesGame> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }
}