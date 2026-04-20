public class Main {
    public static void main(String[] args) {

        Goblin goblin = new Goblin("Goblin Hijau", 100);
        Dragon dragon = new Dragon("Naga Merah", 300, 50);

        goblin.monsterSound();
        dragon.monsterSound();
    }
}