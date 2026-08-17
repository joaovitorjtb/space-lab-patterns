package labtime.spaceship.core;

/**
 * Painéis de navegação da nave.
 */
public class NavigationPanel implements CoreObserver {

    @Override
    public void onCoreStatusChanged(int energyLevel, boolean critical) {
        if (critical) {
            System.out.println("Painéis: exibindo alerta de energia crítica.");
        } else {
            System.out.println("Painéis: removendo alerta de energia crítica.");
        }
    }
}
