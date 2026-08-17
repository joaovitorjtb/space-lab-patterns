package labtime.spaceship;

import java.util.Scanner;
import labtime.spaceship.core.EnergyCore;
import labtime.spaceship.core.LightSystem;
import labtime.spaceship.core.NavigationPanel;
import labtime.spaceship.core.ShieldSystem;
import labtime.spaceship.crew.CannonOperatorRole;
import labtime.spaceship.crew.CrewMember;
import labtime.spaceship.crew.MechanicRole;
import labtime.spaceship.weapon.LaserWeapon;
import labtime.spaceship.weapon.MissileWeapon;
import labtime.spaceship.weapon.ShipArmament;

/**
 * Ponto de entrada da aplicação.
 */
public class Main {

    private static final int DAMAGE_AMOUNT = 30;
    private static final int RECHARGE_AMOUNT = 20;
    private static final String MAIN_MENU = """
            Escolha uma opcao:
            1 - Ticket 1: Sistema do nucleo
            2 - Ticket 2: Tripulacao
            3 - Ticket 3: Armamento
            4 - Sair
            """;
    private static final String CORE_MENU = """
            Ticket 1 - Sistema do nucleo:
            1 - Ver status do nucleo
            2 - Reduzir energia
            3 - Recarregar energia
            4 - Voltar ao menu principal
            """;
    private static final String CREW_MENU = """
            Ticket 2 - Tripulacao:
            1 - Ver status do tripulante
            2 - Definir como Operador de Canhoes
            3 - Definir como Mecanico
            4 - Executar tarefa atual
            5 - Voltar ao menu principal
            """;

    /**
     * Inicia o sistema da nave.
     *
     * @param args argumentos de linha de comando
     */
    public static void main(String[] args) {
        System.out.println("Sistema da nave iniciado.");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            printMainMenu();

            while (running) {
                System.out.print("> ");

                if (!scanner.hasNextLine()) {
                    break;
                }

                String command = scanner.nextLine().trim();

                switch (command) {
                    case "1" -> runCoreMenu(scanner);
                    case "2" -> runCrewMenu(scanner);
                    case "3" -> runWeaponMenu(scanner);
                    case "4" -> running = false;
                    default -> System.out.println("Opcao invalida.");
                }

                if (running) {
                    printMainMenu();
                }
            }
        }
    }

    private static void runCoreMenu(Scanner scanner) {
        EnergyCore energyCore = new EnergyCore();
        energyCore.addObserver(new ShieldSystem());
        energyCore.addObserver(new LightSystem());
        energyCore.addObserver(new NavigationPanel());

        printCoreMenu();

        boolean running = true;

        while (running) {
            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String command = scanner.nextLine().trim();

            switch (command) {
                case "1" -> System.out.println(energyCore.getStatusReport());
                case "2" -> {
                    energyCore.reduceEnergy(DAMAGE_AMOUNT);
                    System.out.println(energyCore.getStatusReport());
                }
                case "3" -> {
                    energyCore.rechargeEnergy(RECHARGE_AMOUNT);
                    System.out.println(energyCore.getStatusReport());
                }
                case "4" -> running = false;
                default -> System.out.println("Opcao invalida.");
            }

            if (running) {
                printCoreMenu();
            }
        }
    }

    private static void runCrewMenu(Scanner scanner) {
        CrewMember crewMember = new CrewMember("Rhea", new CannonOperatorRole());

        printCrewMenu();

        boolean running = true;

        while (running) {
            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String command = scanner.nextLine().trim();

            switch (command) {
                case "1" -> System.out.println(crewMember.getStatusReport());
                case "2" -> {
                    crewMember.setRole(new CannonOperatorRole());
                    System.out.println("Funcao atualizada: " + crewMember.getRoleName());
                }
                case "3" -> {
                    crewMember.setRole(new MechanicRole());
                    System.out.println("Funcao atualizada: " + crewMember.getRoleName());
                }
                case "4" -> System.out.println(crewMember.performDuty());
                case "5" -> running = false;
                default -> System.out.println("Opcao invalida.");
            }

            if (running) {
                printCrewMenu();
            }
        }
    }

    private static void runWeaponMenu(Scanner scanner) {
        ShipArmament shipArmament = new ShipArmament(new LaserWeapon());

        printWeaponMenu(shipArmament);

        boolean running = true;

        while (running) {
            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String command = scanner.nextLine().trim();

            switch (command) {
                case "1" -> System.out.println(shipArmament.getStatusReport());
                case "2" -> {
                    shipArmament.setWeapon(new LaserWeapon());
                    System.out.println("Arma equipada: " + shipArmament.getWeaponName());
                }
                case "3" -> {
                    shipArmament.setWeapon(new MissileWeapon());
                    System.out.println("Arma equipada: " + shipArmament.getWeaponName());
                }
                case "4" -> {
                    shipArmament.addFireDamage();
                    System.out.println("Modificador aplicado: " + shipArmament.getWeaponName());
                }
                case "5" -> {
                    shipArmament.addPiercing();
                    System.out.println("Modificador aplicado: " + shipArmament.getWeaponName());
                }
                case "6" -> System.out.println(shipArmament.fire());
                case "7" -> running = false;
                default -> System.out.println("Opcao invalida.");
            }

            if (running) {
                printWeaponMenu(shipArmament);
            }
        }
    }

    private static void printMainMenu() {
        System.out.println(MAIN_MENU);
    }

    private static void printCoreMenu() {
        System.out.println(CORE_MENU);
    }

    private static void printCrewMenu() {
        System.out.println(CREW_MENU);
    }

    private static void printWeaponMenu(ShipArmament shipArmament) {
        System.out.println("Ticket 3 - Armamento (arma: "
                + shipArmament.getBaseWeaponName()
                + " | buffs: "
                + shipArmament.getActiveModifiersSummary()
                + "):");
        System.out.println("1 - Ver status do armamento");
        System.out.println("2 - Equipar Laser");
        System.out.println("3 - Equipar Misseis");
        System.out.println("4 - Adicionar dano de Fogo");
        System.out.println("5 - Adicionar Perfuracao");
        System.out.println("6 - Disparar arma atual");
        System.out.println("7 - Voltar ao menu principal");
    }
}
