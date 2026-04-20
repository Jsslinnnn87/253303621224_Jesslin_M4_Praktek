public class Dragon extends Monster {
    private int fireDamage;

    // Constructor
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp); // panggil parent
        this.fireDamage = fireDamage;
    }

    @Override
    public void monsterSound() {
        System.out.println("ROOAARR! Naga menyemburkan api!");
    }
}