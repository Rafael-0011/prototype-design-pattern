public class Main {
    public static void main(String[] args) {
        System.out.println("=== PADRÃO PROTOTYPE ===\n");

        // Exemplo 1: Criar um protótipo de inimigo
        System.out.println("--- Criando Protótipo de Inimigo ---");
        Enemy goblinPrototype = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);
        System.out.println("Protótipo: " + goblinPrototype);

        System.out.println();

        // Exemplo 2: Clonar o protótipo para criar variações
        System.out.println("--- Clonando Protótipo para Criar Inimigos Únicos ---");
        Enemy goblin1 = (Enemy) goblinPrototype.clone();
        goblin1.setName("Goblin Guerreiro");
        goblin1.setStrength(12);
        goblin1.setWeapon("Machado");
        System.out.println("Inimigo 1: " + goblin1);

        Enemy goblin2 = (Enemy) goblinPrototype.clone();
        goblin2.setName("Goblin Mago");
        goblin2.setMana(50);
        goblin2.setStrength(5);
        goblin2.setWeapon("Cajado");
        System.out.println("Inimigo 2: " + goblin2);

        Enemy goblin3 = (Enemy) goblinPrototype.clone();
        goblin3.setName("Goblin Chefe");
        goblin3.setHealth(80);
        goblin3.setStrength(15);
        goblin3.setDefense(8);
        goblin3.setWeapon("Grande Espada");
        System.out.println("Inimigo 3: " + goblin3);

        System.out.println();

        // Exemplo 3: Criar protótipo de jogador
        System.out.println("--- Criando Protótipo de Jogador ---");
        Player playerTemplate = new Player("Herói", 100, 50, 15, 10, "Espada de Ferro", 1, 0);
        System.out.println("Template: " + playerTemplate);

        System.out.println();

        // Exemplo 4: Clonar protótipo de jogador para criar personagens
        System.out.println("--- Clonando Protótipo para Criar Jogadores ---");
        Player hero1 = (Player) playerTemplate.clone();
        hero1.setName("Arthur");
        hero1.setWeapon("Excalibur");
        System.out.println("Jogador 1: " + hero1);

        Player hero2 = (Player) playerTemplate.clone();
        hero2.setName("Merlin");
        hero2.setMana(200);
        hero2.setStrength(10);
        hero2.setWeapon("Cajado Mágico");
        System.out.println("Jogador 2: " + hero2);

        System.out.println();

        // Exemplo 5: Simulação de combate com clones
        System.out.println("--- Simulação de Combate com Clones ---");
        Player player = (Player) playerTemplate.clone();
        player.setName("Aventureiro");
        Enemy enemy = (Enemy) goblinPrototype.clone();
        enemy.setName("Inimigo Aleatório");

        System.out.println("Jogador: " + player);
        System.out.println("Inimigo: " + enemy);

        System.out.println("\nCombate:");
        player.takeDamage(enemy.getStrength());
        enemy.takeDamage(player.getStrength());
        player.gainExperience(enemy.getExperience());

        System.out.println("\nJogador após combate: " + player);
        System.out.println("Inimigo após combate: " + enemy);

        System.out.println();

        // Vantagens do padrão
        System.out.println("--- Vantagens do Padrão Prototype ---");
        System.out.println("✓ Rápido criar novos objetos (por clonagem)");
        System.out.println("✓ Evita criar do zero cada vez");
        System.out.println("✓ Perfeito para geradores de conteúdo (inimigos, itens)");
        System.out.println("✓ Reduz overhead de inicialização");
        System.out.println("✓ Fácil criar variações de um protótipo");
    }
}

