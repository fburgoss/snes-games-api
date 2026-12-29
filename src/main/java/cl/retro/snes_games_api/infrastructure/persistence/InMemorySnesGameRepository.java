package cl.retro.snes_games_api.infrastructure.persistence;

import cl.retro.snes_games_api.domain.SnesGame;
import cl.retro.snes_games_api.domain.SnesGameRepository;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySnesGameRepository implements SnesGameRepository {

    private final Map<Long, SnesGame> storage = new ConcurrentHashMap<>();

    public InMemorySnesGameRepository() {
        save(new SnesGame(1L, "Chrono Trigger", 1995, "RPG", 4));
        save(new SnesGame(2L, "Super Metroid", 1994, "Action-Adventure", 2));
        save(new SnesGame(3L, "Donkey Kong Country 2", 1995, "Platformer", 0));
    }

    @Override
    public List<SnesGame> findAll() {
        return storage.values().stream()
                .sorted(Comparator.comparing(SnesGame::id))
                .toList();
    }

    @Override
    public Optional<SnesGame> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public SnesGame save(SnesGame game) {
        storage.put(game.id(), game);
        return game;
    }
}