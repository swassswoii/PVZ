public class GatlingBean extends Plant {

    public GatlingBean() {
        super("Gatling Bean", 150, 100);
    }

    @Override
    public void attack() {
        Projectile peluru = new Projectile(getDamage(), 10);

        System.out.println(getNama() + " Gatling Bean menembakkan projectile!");
        peluru.move();
    }

    @Override
    public void takeDamage(int damage) {
        terimaDamage(damage);
    }
}