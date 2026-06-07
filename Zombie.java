import java.io.Serializable;

public abstract class Zombie implements Serializable {

    private String nama;
    private int health;
    private int speed;

    public Zombie(String nama, int hp, int speed) {
        this.nama = nama;
        this.health = hp;
        this.speed = speed;
    }

    public void terimaDamage(int damage) {
        this.health -= damage;

        System.out.println(this.nama
                + " terkena serangan. Sisa HP: "
                + this.health);
    }

    public String getNama() {
        return nama;
    }

    public int getHealth() {
        return health;
    }

    public int getSpeed() {
        return speed;
    }

    public abstract void serangPemain();

    public abstract void suaraKhas();
}