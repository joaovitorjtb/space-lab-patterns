package labtime.spaceship.crew;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CrewMemberTest {

    @Test
    void shouldExposeInitialRoleAndDelegateDuty() {
        CrewMember crewMember = new CrewMember("Rhea", new CannonOperatorRole());

        assertEquals("Tripulante: Rhea | Funcao atual: Operador de Canhoes", crewMember.getStatusReport());
        assertEquals("Operando os canhoes da nave e monitorando a cadencia de disparo.", crewMember.performDuty());
    }

    @Test
    void shouldChangeBehaviorWhenRoleChangesAtRuntime() {
        CrewMember crewMember = new CrewMember("Rhea", new CannonOperatorRole());

        crewMember.setRole(new MechanicRole());

        assertEquals("Mecanico", crewMember.getRoleName());
        assertEquals("Realizando manutencao nos sistemas internos e reparos emergenciais.", crewMember.performDuty());
    }
}
