package labtime.spaceship.crew;

/**
 * Define o comportamento executável de uma função da tripulação.
 */
public interface CrewRole {

    /**
     * Retorna o nome da função atual.
     *
     * @return nome da função
     */
    String getRoleName();

    /**
     * Executa a atividade principal da função.
     *
     * @return descrição da atividade executada
     */
    String performDuty();
}
