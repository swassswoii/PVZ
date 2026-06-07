import java.util.Random;

public class ZombieSpawner {

    private Random random = new Random();

    public Zombie createZombie() {

        int pilihan = random.nextInt(3);

        switch (pilihan) {

            case 0:
                return new NormalZombie();

            case 1:
                return new ShieldZombie();

            default:
                return new ScreenDoorZombie();
        }
    }

    public int randomLane() {
        return random.nextInt(5);
    }
}