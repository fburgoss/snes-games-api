package cl.retro.snes_games_api.domain;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(Long id) {
        super("No stock available for SNES game id: " + id);
    }
}