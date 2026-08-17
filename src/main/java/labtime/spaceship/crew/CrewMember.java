package labtime.spaceship.crew;

/**
 * Representa um tripulante capaz de trocar de função em tempo de execução.
 */
public class CrewMember {

    private final String name;
    private CrewRole role;

    /**
     * Cria um novo tripulante com uma função inicial.
     *
     * @param name nome do tripulante
     * @param role função inicial
     */
    public CrewMember(String name, CrewRole role) {
        this.name = name;
        this.role = role;
    }

    /**
     * Atualiza a função atual do tripulante.
     *
     * @param role nova função
     */
    public void setRole(CrewRole role) {
        this.role = role;
    }

    /**
     * Retorna o nome do tripulante.
     *
     * @return nome do tripulante
     */
    public String getName() {
        return name;
    }

    /**
     * Retorna o nome da função atual.
     *
     * @return nome da função
     */
    public String getRoleName() {
        return role.getRoleName();
    }

    /**
     * Executa a tarefa da função atual.
     *
     * @return descrição da ação executada
     */
    public String performDuty() {
        return role.performDuty();
    }

    /**
     * Retorna um resumo textual do tripulante.
     *
     * @return status do tripulante
     */
    public String getStatusReport() {
        return "Tripulante: " + name + " | Funcao atual: " + getRoleName();
    }
}
