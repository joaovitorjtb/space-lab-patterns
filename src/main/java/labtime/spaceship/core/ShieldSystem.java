package labtime.spaceship.core;

/**
 * Sistema de escudos da nave.
 */
public class ShieldSystem implements CoreObserver {

    @Override
    public void onCoreStatusChanged(int energyLevel, boolean critical) {
        if (critical) {
            System.out.println("Escudos: redirecionando foco de defesa para setores vitais.");
        } else {
            System.out.println("Escudos: retornando ao modo de defesa padrão.");
        }
    }
}
