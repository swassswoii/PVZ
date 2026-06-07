public class ShieldZombie extends Zombie {

    private int shield;

    public ShieldZombie() {
        super("Shield Zombie", 200, 20);
        this.shield = 100;
    }

    public int getShield() {
        return shield;
    }

    @Override
    public void terimaDamage(int damage) {
        if (shield > 0) {
            shield -= damage;

            if (shield < 0) {
                int sisaDamage = -shield;
                shield = 0;
                super.terimaDamage(sisaDamage);
            }

            System.out.println(getNama() + " Shield tersisa: " + shield);
        } else {
            super.terimaDamage(damage);
        }
    }

    @Override
    public void serangPemain() {
        System.out.println(getNama() + " Shield Zombie menyerang tanaman dengan perisai!");
    }

    @Override
    public void suaraKhas() {
        System.out.println(getNama() + " Shield Zombie mengeluarkan suara: CLANK! Braaaains!");
    }
}