package labtime.spaceship.weapon;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShipArmamentTest {

    @Test
    void shouldExposeBaseWeaponBehavior() {
        ShipArmament shipArmament = new ShipArmament(new LaserWeapon());

        assertEquals("Laser", shipArmament.getWeaponName());
        assertEquals("Disparando laser concentrado contra o alvo.", shipArmament.fire());
    }

    @Test
    void shouldChangeBaseWeaponAtRuntime() {
        ShipArmament shipArmament = new ShipArmament(new LaserWeapon());

        shipArmament.setWeapon(new MissileWeapon());

        assertEquals("Misseis", shipArmament.getWeaponName());
        assertEquals("Lancando salva de misseis teleguiados contra o alvo.", shipArmament.fire());
    }

    @Test
    void shouldComposeDecoratorsDynamically() {
        ShipArmament shipArmament = new ShipArmament(new LaserWeapon());

        shipArmament.addFireDamage();
        shipArmament.addPiercing();

        assertEquals("Laser + Fogo + Perfuracao", shipArmament.getWeaponName());
        assertEquals(
                "Disparando laser concentrado contra o alvo. O alvo tambem sofre combustao. O disparo atravessa camadas extras de blindagem.",
                shipArmament.fire());
    }
}
