package labtime.spaceship.weapon;

/**
 * Adiciona perfuração à arma.
 */
public class PiercingModifier extends WeaponModifier {

    /**
     * Cria o modificador de perfuração.
     *
     * @param weapon arma a ser decorada
     */
    public PiercingModifier(Weapon weapon) {
        super(weapon);
    }

    @Override
    public String getName() {
        return getWeapon().getName() + " + Perfuracao";
    }

    @Override
    public String getDescription() {
        return getWeapon().getDescription() + " Aumenta a capacidade de atravessar blindagens.";
    }

    @Override
    public String fire() {
        return getWeapon().fire() + " O disparo atravessa camadas extras de blindagem.";
    }
}
