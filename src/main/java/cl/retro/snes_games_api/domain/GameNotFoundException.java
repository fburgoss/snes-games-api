package cl.retro.snes_games_api.domain;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(Long id) {
        super("SNES game not found with id: " + id);
    }
}