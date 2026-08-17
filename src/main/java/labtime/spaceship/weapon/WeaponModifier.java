package labtime.spaceship.weapon;

/**
 * Base para modificadores dinâmicos de arma.
 */
public abstract class WeaponModifier implements Weapon {

    private final Weapon weapon;

    /**
     * Cria um modificador para a arma informada.
     *
     * @param weapon arma a ser decorada
     */
    protected WeaponModifier(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Retorna a arma decorada.
     *
     * @return arma encapsulada
     */
    protected Weapon getWeapon() {
        return weapon;
    }
}
