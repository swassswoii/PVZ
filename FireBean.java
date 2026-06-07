public class FireBean extends Plant {

    public FireBean() {
        super("Fire Bean", 100, 70);
    }

    @Override
    public void attack() {
        Projectile api = new Projectile(getDamage(), 10);

        System.out.println(getNama() + " Fire Bean menembakkan bola api!");
        api.move();
}

    @Override
    public void takeDamage(int damage) {
        terimaDamage(damage);
    }
}