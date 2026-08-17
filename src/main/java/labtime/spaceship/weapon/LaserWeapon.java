package labtime.spaceship.weapon;

/**
 * Implementação base da arma laser.
 */
public class LaserWeapon implements Weapon {

    @Override
    public String getName() {
        return "Laser";
    }

    @Override
    public String getDescription() {
        return "Feixe energetico de alta precisao.";
    }

    @Override
    public String fire() {
        return "Disparando laser concentrado contra o alvo.";
    }
}
