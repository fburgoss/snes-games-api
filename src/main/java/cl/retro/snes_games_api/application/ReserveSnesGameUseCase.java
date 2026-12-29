package cl.retro.snes_games_api.application;

import cl.retro.snes_games_api.domain.GameNotFoundException;
import cl.retro.snes_games_api.domain.SnesGame;
import cl.retro.snes_games_api.domain.SnesGameRepository;
import org.springframework.stereotype.Service;

@Service
public class ReserveSnesGameUseCase {

    private final SnesGameRepository repository;

    public ReserveSnesGameUseCase(SnesGameRepository repository) {
        this.repository = repository;
    }

    public SnesGame execute(Long id) {
        SnesGame game = repository.findById(id)
                .orElseThrow(() -> new GameNotFoundException(id));
        SnesGame updated = game.reserveOne();
        return repository.save(updated);
    }
}