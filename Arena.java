public class Arena {

    private Plant[][] plants;
    private Zombie[][] zombies;

    public Arena() {
        plants = new Plant[5][5];
        zombies = new Zombie[5][5];
    }

    public boolean placePlant(Plant plant, int row, int col) {

        if (plants[row][col] == null) {
            plants[row][col] = plant;
            return true;
        }

        return false;
    }

    public Plant[][] getPlants() {
        return plants;
    }

    public Zombie[][] getZombies() {
        return zombies;
    }

    public void tampilkanArena() {

        System.out.println("\n===== ARENA =====");

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                if (plants[i][j] instanceof FireBean)
                    System.out.print("[F]");

                else if (plants[i][j] instanceof GatlingBean)
                    System.out.print("[G]");

                else if (plants[i][j] instanceof ProtectiveNuts)
                    System.out.print("[N]");

                else if (zombies[i][j] != null)
                    System.out.print("[Z]");

                else
                    System.out.print("[ ]");
            }

            System.out.println();
        }
    }
}