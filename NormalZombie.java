public class NormalZombie extends Zombie {

    public NormalZombie() {
        super("Normal Zombie", 75, 25);
    }

    @Override
    public void serangPemain() {
        System.out.println(getNama() + " Normal Zombie menyerang tanaman!");
    }

    @Override
    public void suaraKhas() {
        System.out.println(getNama() + " Normal Zombie mengeluarkan suara: Braaaains!");
    }
}