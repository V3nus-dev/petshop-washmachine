public class PetCleanMachine {

    private boolean clean;
    private boolean isOn;
    private int water;
    private int shampoo;
    private Pet pet;

    public PetCleanMachine() {
        this.clean = true;
        this.water = 30;
        this.shampoo = 10;
        this.isOn = true;
    }

    public void takeShowerInPet() throws InterruptedException {

        if (!this.isOn) {
            System.out.println("A máquina está desligada");
            return;
        }

        if (this.pet == null) {
            System.out.println("Nenhum pet na máquina");
            return;
        }

        if (!this.clean) {
            System.out.println("A máquina precisa ser limpa");
            return;
        }

        if (pet.isClean()) {
            System.out.println("O pet já está limpo");
            return;
        }

        if (this.water < 10) {
            System.out.println("Água insuficiente");
            return;
        }

        if (this.shampoo < 2) {
            System.out.println("Shampoo insuficiente");
            return;
        }

        System.out.println("Iniciando banho...\n");

        for (int i = 0; i <= 10; i++) {

            int percent = i * 10;

            String bar = "█".repeat(i);

            String empty = "░".repeat(10 - i);

            System.out.print("\r🛁 [" + bar + empty + "] " + percent + "%");

            Thread.sleep(1000);
        }

        System.out.println("\n✨ Banho concluído!");

        this.water -= 10;
        this.shampoo -= 2;

        pet.clean();

        this.clean = false;

        System.out.println("O pet " + pet.getName() + " está limpo");
    }

    public void addWater() {

        if (water >= 30) {
            System.out.println("Água no máximo");
            return;
        }

        water = Math.min(water + 2, 30);
    }

    public void addShampoo() {

        if (shampoo >= 10) {
            System.out.println("Shampoo no máximo");
            return;
        }

        shampoo = Math.min(shampoo + 2, 10);
    }

    public boolean hasPet() {
        return pet != null;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public void setPet(Pet pet) {

        if (pet == null) {
            System.out.println("Pet inválido");
            return;
        }

        if (!this.clean) {
            System.out.println("A máquina está suja");
            return;
        }

        if (hasPet()) {
            System.out.println("Já existe um pet na máquina");
            return;
        }

        this.pet = pet;
    }

    public void takePet() {

        if (this.pet == null) {
            System.out.println("Não há pet na máquina");
            return;
        }

        System.out.println("O pet " + this.pet.getName() + " saiu da máquina");

        this.pet = null;

        this.clean = false;
    }

    public void wash() {

        if (this.clean) {
            System.out.println("A máquina já está limpa");
            return;
        }

        this.clean = true;

        System.out.println("A máquina foi limpa");
    }
}