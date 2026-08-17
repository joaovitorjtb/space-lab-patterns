package labtime.spaceship.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa o núcleo de energia da nave.
 */
public class EnergyCore {

    private static final int DEFAULT_ENERGY = 100;
    private static final int CRITICAL_THRESHOLD = 30;

    private final List<CoreObserver> observers = new ArrayList<>();
    private int energyLevel = DEFAULT_ENERGY;
    private boolean critical;

    /**
     * Registra um observador do núcleo.
     *
     * @param observer observador a ser registrado
     */
    public void addObserver(CoreObserver observer) {
        observers.add(observer);
    }

    /**
     * Remove um observador do núcleo.
     *
     * @param observer observador a ser removido
     */
    public void removeObserver(CoreObserver observer) {
        observers.remove(observer);
    }

    /**
     * Reduz a energia do núcleo.
     *
     * @param amount quantidade a reduzir
     */
    public void reduceEnergy(int amount) {
        if (amount <= 0) {
            return;
        }

        energyLevel = Math.max(0, energyLevel - amount);
        updateCriticalState();
    }

    /**
     * Recarrega a energia do núcleo.
     *
     * @param amount quantidade a recarregar
     */
    public void rechargeEnergy(int amount) {
        if (amount <= 0) {
            return;
        }

        energyLevel = Math.min(DEFAULT_ENERGY, energyLevel + amount);
        updateCriticalState();
    }

    /**
     * Retorna o nível atual de energia.
     *
     * @return nível de energia
     */
    public int getEnergyLevel() {
        return energyLevel;
    }

    /**
     * Indica se o núcleo está em estado crítico.
     *
     * @return {@code true} quando está crítico
     */
    public boolean isCritical() {
        return critical;
    }

    /**
     * Retorna um resumo textual do estado atual.
     *
     * @return status do núcleo
     */
    public String getStatusReport() {
        return "Energia atual: " + energyLevel + "% | Estado: " + (critical ? "CRITICO" : "NORMAL");
    }

    private void updateCriticalState() {
        boolean currentCriticalState = energyLevel <= CRITICAL_THRESHOLD;

        if (currentCriticalState != critical) {
            critical = currentCriticalState;
            notifyObservers();
            return;
        }

        critical = currentCriticalState;
    }

    private void notifyObservers() {
        for (CoreObserver observer : observers) {
            observer.onCoreStatusChanged(energyLevel, critical);
        }
    }
}
