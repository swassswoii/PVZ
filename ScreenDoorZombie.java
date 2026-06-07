public class ScreenDoorZombie extends Zombie {

    public ScreenDoorZombie() {
        super("Screen Door Zombie", 250, 15);
    }

    @Override
    public void serangPemain() {
        System.out.println(getNama() + " Screen Door Zombie menyerang tanaman!");
    }

    @Override
    public void suaraKhas() {
        System.out.println(getNama() + " Screen Door Zombie mengeluarkan suara: CLANG! CLANG! Braaaains!");
    }
}