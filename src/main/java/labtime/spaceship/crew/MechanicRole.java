package labtime.spaceship.crew;

/**
 * Função de mecânico.
 */
public class MechanicRole implements CrewRole {

    @Override
    public String getRoleName() {
        return "Mecanico";
    }

    @Override
    public String performDuty() {
        return "Realizando manutencao nos sistemas internos e reparos emergenciais.";
    }
}
