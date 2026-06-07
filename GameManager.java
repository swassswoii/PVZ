import java.util.Scanner;

public class GameManager {

    private Arena arena;
    private ZombieSpawner spawner;
    private Scanner input;

    private int zombieDikalahkan = 0;
    private final int TARGET_KILL = 10;
    private final int MAX_PLANT = 10;

    public GameManager() {

        arena = new Arena();
        spawner = new ZombieSpawner();
        input = new Scanner(System.in);
    }

public void fasePersiapan() {

    System.out.println("=== FASE PERSIAPAN ===");

    for (int i = 0; i < MAX_PLANT; i++) {

        System.out.println("\nPlant ke-" + (i + 1));

        System.out.println("1. Fire Bean");
        System.out.println("2. Gatling Bean");
        System.out.println("3. Protective Nuts");

        int pilihan = input.nextInt();

        System.out.print("Baris (0-4): ");
        int row = input.nextInt();

        System.out.print("Kolom (0-4): ");
        int col = input.nextInt();

        Plant plant;

        switch (pilihan) {

            case 1:
                plant = new FireBean();
                break;

            case 2:
                plant = new GatlingBean();
                break;

            default:
                plant = new ProtectiveNuts();
                break;
        }

        if (arena.placePlant(plant, row, col)) {

            System.out.println(
                    plant.getNama()
                    + " berhasil ditempatkan!"
            );

        } else {

            System.out.println(
                    "Petak sudah terisi!"
            );

            i--;
        }
    }
}

    public void spawnZombie() {

        int lane = spawner.randomLane();

        if (arena.getZombies()[lane][4] == null) {

            Zombie zombie = spawner.createZombie();

            arena.getZombies()[lane][4] = zombie;

            System.out.println(
                    "\nZombie muncul di lane "
                            + lane
                            + " : "
                            + zombie.getNama());
        }
    }

    public void plantAttack() {

        for (int row = 0; row < 5; row++) {

            for (int col = 0; col < 5; col++) {

                Plant plant =
                        arena.getPlants()[row][col];

                if (plant == null)
                    continue;

                if (plant instanceof ProtectiveNuts)
                    continue;

                for (int z = col + 1; z < 5; z++) {

                    Zombie zombie =
                            arena.getZombies()[row][z];

                    if (zombie != null) {

                        plant.attack();

                        zombie.terimaDamage(
                                plant.getDamage());

                        if (zombie.getHealth() <= 0) {

                            System.out.println(
                                    zombie.getNama()
                                            + " mati!");

                            arena.getZombies()[row][z] =
                                    null;

                            zombieDikalahkan++;
                        }

                        break;
                    }
                }
            }
        }
    }

    public boolean moveZombie() {

        for (int row = 0; row < 5; row++) {

            for (int col = 1; col < 5; col++) {

                Zombie zombie =
                        arena.getZombies()[row][col];

                if (zombie == null)
                    continue;

                Plant plant =
                        arena.getPlants()[row][col - 1];

                if (plant != null) {

                    plant.takeDamage(
                            zombie.getSpeed());

                    zombie.serangPemain();

                    if (plant.getHealth() <= 0) {

                        System.out.println(
                                plant.getNama()
                                        + " hancur!");

                        arena.getPlants()[row][col - 1] =
                                null;
                    }

                } else {

                    arena.getZombies()[row][col - 1] =
                            zombie;

                    arena.getZombies()[row][col] = null;

                    if (col - 1 == 0) {

                        System.out.println(
                                "\nZOMBIE BERHASIL MENEMBUS!");

                        return true;
                    }
                }
            }
        }

        return false;
    }

    public void startGame() {

        fasePersiapan();

        boolean gameOver = false;

        while (!gameOver
                && zombieDikalahkan < TARGET_KILL) {

            spawnZombie();

            plantAttack();

            gameOver = moveZombie();

            arena.tampilkanArena();

            System.out.println(
                    "Zombie dikalahkan: "
                            + zombieDikalahkan);

            try {
                Thread.sleep(1500);
            } catch (Exception e) {
            }
        }

        if (zombieDikalahkan >= TARGET_KILL) {

            System.out.println(
                    "\nSELAMAT! KAMU MENANG!");
        } else {

            System.out.println(
                    "\nGAME OVER!");
        }
    }
}