package cl.retro.snes_games_api.infrastructure.web;

import cl.retro.snes_games_api.application.GetSnesGamesUseCase;
import cl.retro.snes_games_api.application.ReserveSnesGameUseCase;
import cl.retro.snes_games_api.domain.GameNotFoundException;
import cl.retro.snes_games_api.domain.SnesGame;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/snes-games")
public class SnesGameController {

    private final GetSnesGamesUseCase getSnesGamesUseCase;
    private final ReserveSnesGameUseCase reserveSnesGameUseCase;

    public SnesGameController(
            GetSnesGamesUseCase getSnesGamesUseCase,
            ReserveSnesGameUseCase reserveSnesGameUseCase
    ) {
        this.getSnesGamesUseCase = getSnesGamesUseCase;
        this.reserveSnesGameUseCase = reserveSnesGameUseCase;
    }

    @GetMapping
    public List<SnesGame> listAll() {
        return getSnesGamesUseCase.execute();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SnesGame> getById(@PathVariable Long id) {
        return getSnesGamesUseCase.execute().stream()
                .filter(game -> game.id().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new GameNotFoundException(id));
    }

    @PostMapping("/{id}/reserve")
    public ResponseEntity<SnesGame> reserve(@PathVariable Long id) {
        return ResponseEntity.ok(reserveSnesGameUseCase.execute(id));
    }
}