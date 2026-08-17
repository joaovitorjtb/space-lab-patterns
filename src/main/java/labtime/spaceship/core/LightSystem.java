package labtime.spaceship.core;

/**
 * Sistema de iluminação da nave.
 */
public class LightSystem implements CoreObserver {

    @Override
    public void onCoreStatusChanged(int energyLevel, boolean critical) {
        if (critical) {
            System.out.println("Luzes: apagando iluminação das salas para economia de energia.");
        } else {
            System.out.println("Luzes: restaurando iluminação normal das salas.");
        }
    }
}
