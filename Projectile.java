import java.io.Serializable;

public class Projectile implements Serializable {

    private int damage;
    private int speed;

    public Projectile(int damage, int speed) {
        this.damage = damage;
        this.speed = speed;
    }

    public void move() {
        System.out.println("Projectile bergerak dengan kecepatan " + speed);
    }

    public void hitTarget(Zombie zombie) {
        System.out.println("Projectile mengenai " + zombie.getNama());

        zombie.terimaDamage(damage);

        if (zombie.getHealth() <= 0) {
            System.out.println(zombie.getNama() + " berhasil dikalahkan!");
        }
    }

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }
}