package labtime.spaceship.weapon;

/**
 * Define o contrato comum para armas da nave.
 */
public interface Weapon {

    /**
     * Retorna o nome atual da arma.
     *
     * @return nome da arma
     */
    String getName();

    /**
     * Retorna uma descrição resumida da arma.
     *
     * @return descrição da arma
     */
    String getDescription();

    /**
     * Dispara a arma atual.
     *
     * @return descrição do disparo
     */
    String fire();
}
