package labtime.spaceship.crew;

/**
 * Função de operador de canhões.
 */
public class CannonOperatorRole implements CrewRole {

    @Override
    public String getRoleName() {
        return "Operador de Canhoes";
    }

    @Override
    public String performDuty() {
        return "Operando os canhoes da nave e monitorando a cadencia de disparo.";
    }
}
