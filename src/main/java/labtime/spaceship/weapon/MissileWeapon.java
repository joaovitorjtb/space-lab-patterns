package labtime.spaceship.weapon;

/**
 * Implementação base da arma de mísseis.
 */
public class MissileWeapon implements Weapon {

    @Override
    public String getName() {
        return "Misseis";
    }

    @Override
    public String getDescription() {
        return "Carga explosiva guiada para impactos de alto dano.";
    }

    @Override
    public String fire() {
        return "Lancando salva de misseis teleguiados contra o alvo.";
    }
}
