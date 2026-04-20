public class Goblin extends Monster {

    // Constructor
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // memanggil constructor parent
    }

    @Override
    public void monsterSound() {
        System.out.println("Kikikiki! Goblin mengendap-endap!");
    }
}