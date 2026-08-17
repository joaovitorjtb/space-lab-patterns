package labtime.spaceship.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class EnergyCoreTest {

    @Test
    void shouldStartWithFullEnergyAndNormalState() {
        EnergyCore energyCore = new EnergyCore();

        assertEquals(100, energyCore.getEnergyLevel());
        assertFalse(energyCore.isCritical());
        assertEquals("Energia atual: 100% | Estado: NORMAL", energyCore.getStatusReport());
    }

    @Test
    void shouldEnterCriticalStateAndNotifyObserversOnceWhenThresholdIsReached() {
        EnergyCore energyCore = new EnergyCore();
        RecordingObserver observer = new RecordingObserver();
        energyCore.addObserver(observer);

        energyCore.reduceEnergy(70);

        assertEquals(30, energyCore.getEnergyLevel());
        assertTrue(energyCore.isCritical());
        assertEquals(List.of("30:true"), observer.events);
    }

    @Test
    void shouldLeaveCriticalStateAndNotifyObserversWhenEnergyIsRecovered() {
        EnergyCore energyCore = new EnergyCore();
        RecordingObserver observer = new RecordingObserver();
        energyCore.addObserver(observer);
        energyCore.reduceEnergy(80);

        energyCore.rechargeEnergy(20);

        assertEquals(40, energyCore.getEnergyLevel());
        assertFalse(energyCore.isCritical());
        assertEquals(List.of("20:true", "40:false"), observer.events);
    }

    @Test
    void shouldIgnoreNonPositiveChanges() {
        EnergyCore energyCore = new EnergyCore();
        RecordingObserver observer = new RecordingObserver();
        energyCore.addObserver(observer);

        energyCore.reduceEnergy(0);
        energyCore.reduceEnergy(-10);
        energyCore.rechargeEnergy(0);
        energyCore.rechargeEnergy(-5);

        assertEquals(100, energyCore.getEnergyLevel());
        assertFalse(energyCore.isCritical());
        assertTrue(observer.events.isEmpty());
    }

    @Test
    void shouldClampEnergyBetweenZeroAndOneHundred() {
        EnergyCore energyCore = new EnergyCore();

        energyCore.reduceEnergy(150);
        assertEquals(0, energyCore.getEnergyLevel());
        assertTrue(energyCore.isCritical());

        energyCore.rechargeEnergy(200);
        assertEquals(100, energyCore.getEnergyLevel());
        assertFalse(energyCore.isCritical());
    }

    private static final class RecordingObserver implements CoreObserver {
        private final List<String> events = new ArrayList<>();

        @Override
        public void onCoreStatusChanged(int energyLevel, boolean critical) {
            events.add(energyLevel + ":" + critical);
        }
    }
}
