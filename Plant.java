import java.io.Serializable;

public abstract class Plant implements Serializable {

    private String nama;
    private int health;
    private int damage;

    public Plant(String nama, int health, int damage) {
        this.nama = nama;
        this.health = health;
        this.damage = damage;
    }

    public void terimaDamage(int damage) {
        this.health -= damage;

        System.out.println(this.nama
                + " terkena serangan. Sisa HP: "
                + this.health);
    }

    public abstract void attack();

    public abstract void takeDamage(int damage);

    public String getNama() {
        return nama;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }
}