package labtime.spaceship.weapon;

/**
 * Adiciona dano elemental de fogo à arma.
 */
public class FireDamageModifier extends WeaponModifier {

    /**
     * Cria o modificador de fogo.
     *
     * @param weapon arma a ser decorada
     */
    public FireDamageModifier(Weapon weapon) {
        super(weapon);
    }

    @Override
    public String getName() {
        return getWeapon().getName() + " + Fogo";
    }

    @Override
    public String getDescription() {
        return getWeapon().getDescription() + " Acrescenta dano incendiario ao impacto.";
    }

    @Override
    public String fire() {
        return getWeapon().fire() + " O alvo tambem sofre combustao.";
    }
}
