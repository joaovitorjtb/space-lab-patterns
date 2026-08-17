package labtime.spaceship.core;

/**
 * Observador do núcleo de energia.
 */
public interface CoreObserver {

    /**
     * Reage a uma mudança de estado do núcleo.
     *
     * @param energyLevel nível atual de energia
     * @param critical indica se o núcleo está em estado crítico
     */
    void onCoreStatusChanged(int energyLevel, boolean critical);
}
