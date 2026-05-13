import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("""
██████╗ ███████╗████████╗     ██████╗██╗     ███████╗ █████╗ ███╗   ██╗
██╔══██╗██╔════╝╚══██╔══╝    ██╔════╝██║     ██╔════╝██╔══██╗████╗  ██║
██████╔╝█████╗     ██║       ██║     ██║     █████╗  ███████║██╔██╗ ██║
██╔═══╝ ██╔══╝     ██║       ██║     ██║     ██╔══╝  ██╔══██║██║╚██╗██║
██║     ███████╗   ██║       ╚██████╗███████╗███████╗██║  ██║██║ ╚████║
╚═╝     ╚══════╝   ╚═╝        ╚═════╝╚══════╝╚══════╝╚═╝  ╚═╝╚═╝  ╚═══╝

                 ╔════════════════════════════╗
                 ║     PET CLEAN MACHINE      ║
                 ║    pet washing protocol™   ║
                 ╚════════════════════════════╝

                   🐶  +  🚿  +  🧼  +  🤖
""");

        loadingBar();

        Scanner scanner = new Scanner(System.in);

        PetCleanMachine machine = new PetCleanMachine();

        Pet pet = null;

        while (pet == null) {

            System.out.println("Digite o nome do pet:");

            String nome = scanner.nextLine();

            try {

                pet = new Pet(nome);

                System.out.println("✅ Pet cadastrado com sucesso!");
                System.out.println("🐶 Nome: " + pet.getName());

            } catch (IllegalArgumentException e) {

                System.out.println("❌ " + e.getMessage());
            }
        }

        machine.setPet(pet);

        int opcao;

        do {

            System.out.println("""
                    
╔══════════════════════════╗
║         MENU             ║
╠══════════════════════════╣
║ 1 - Dar banho no pet     ║
║ 2 - Abastecer água       ║
║ 3 - Abastecer shampoo    ║
║ 4 - Limpar máquina       ║
║ 5 - Ver status           ║
║ 6 - Sair                 ║
╚══════════════════════════╝
""");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    machine.takeShowerInPet();
                    break;

                case 2:
                    machine.addWater();
                    System.out.println("💧 Água atual: " + machine.getWater());
                    break;

                case 3:
                    machine.addShampoo();
                    System.out.println("🧴 Shampoo atual: " + machine.getShampoo());
                    break;

                case 4:
                    machine.wash();
                    break;

                case 5:
                    System.out.println("\n📊 STATUS DA MÁQUINA");
                    System.out.println("💧 Água: " + machine.getWater());
                    System.out.println("🧴 Shampoo: " + machine.getShampoo());
                    System.out.println("🐶 Pet limpo: " + pet.isClean());
                    break;

                case 6:
                    System.out.println("👋 Saindo...");
                    break;

                default:
                    System.out.println("❌ Opção inválida");
            }

        } while (opcao != 6);

        scanner.close();

        System.out.println("✨ Sistema encerrado");
    }

    public static void loadingBar() throws Exception {

        String[] catFrames = {
                "=^.^=",
                "=^o^=",
                "=^.^=",
                "=^.^=~"
        };

        System.out.println("Inicializando máquina...\n");

        for (int i = 0; i <= 100; i += 5) {

            int filled = i / 5;

            String bar = "█".repeat(filled);

            String empty = "░".repeat(20 - filled);

            String cat = catFrames[(i / 5) % catFrames.length];

            System.out.print(
                    "\r[" + bar + empty + "] "
                            + i + "%  "
                            + cat
            );

            Thread.sleep(120);
        }

        System.out.println("\n\n✨ Sistema pronto ✨\n");
    }
}