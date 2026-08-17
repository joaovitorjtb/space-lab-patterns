package labtime.spaceship.weapon;

import java.util.ArrayList;
import java.util.List;

/**
 * Contexto responsável por equipar e disparar o armamento atual da nave.
 */
public class ShipArmament {

    private Weapon weapon;

    /**
     * Cria um armamento com uma arma inicial.
     *
     * @param weapon arma inicial
     */
    public ShipArmament(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Troca a arma base atual.
     *
     * @param weapon nova arma
     */
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Adiciona modificador de fogo à arma atual.
     */
    public void addFireDamage() {
        weapon = new FireDamageModifier(weapon);
    }

    /**
     * Adiciona modificador de perfuração à arma atual.
     */
    public void addPiercing() {
        weapon = new PiercingModifier(weapon);
    }

    /**
     * Retorna o nome atual do armamento.
     *
     * @return nome da arma
     */
    public String getWeaponName() {
        return weapon.getName();
    }

    /**
     * Retorna o nome da arma base atualmente equipada.
     *
     * @return nome da arma base
     */
    public String getBaseWeaponName() {
        return findBaseWeapon(weapon).getName();
    }

    /**
     * Retorna um resumo textual dos modificadores ativos.
     *
     * @return resumo dos modificadores
     */
    public String getActiveModifiersSummary() {
        List<String> modifiers = new ArrayList<>();
        collectModifiers(weapon, modifiers);
        return modifiers.isEmpty() ? "nenhum" : String.join(", ", modifiers);
    }

    /**
     * Executa o disparo da arma atual.
     *
     * @return descrição do disparo
     */
    public String fire() {
        return weapon.fire();
    }

    /**
     * Retorna um resumo textual do armamento atual.
     *
     * @return status do armamento
     */
    public String getStatusReport() {
        return "Armamento atual: " + weapon.getName() + " | " + weapon.getDescription();
    }

    private Weapon findBaseWeapon(Weapon currentWeapon) {
        if (currentWeapon instanceof WeaponModifier modifier) {
            return findBaseWeapon(modifier.getWeapon());
        }

        return currentWeapon;
    }

    private void collectModifiers(Weapon currentWeapon, List<String> modifiers) {
        if (!(currentWeapon instanceof WeaponModifier modifier)) {
            return;
        }

        collectModifiers(modifier.getWeapon(), modifiers);
        modifiers.add(extractModifierName(modifier));
    }

    private String extractModifierName(WeaponModifier modifier) {
        if (modifier instanceof FireDamageModifier) {
            return "Fogo";
        }

        if (modifier instanceof PiercingModifier) {
            return "Perfuracao";
        }

        return modifier.getClass().getSimpleName();
    }
}
