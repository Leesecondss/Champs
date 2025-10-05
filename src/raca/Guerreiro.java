package raca;
import item.Item;
import equipamento.Espada;
import champ.Personagem;

public class Guerreiro {
    public static void main(String[] args) {
        Personagem guerreiro = new Personagem("Jonathan","Guerreiro",20,15);
        Item espada = new Item("Espada",50,20);
        guerreiro.exibirPersonagem();

        System.out.println("\n=== ITEM EQUIPADO ===");
        System.out.println("Nome: " + espada.getNome());
        System.out.println("Ataque: " + espada.getAtaqueItem() + " || DEF: " + espada.getDefesaItem());
        System.out.println("========================");
        int AtkTotal = espada.getAtaqueItem() + guerreiro.getAtk();
        int DefTotal = espada.getDefesaItem() + guerreiro.getDef();
        System.out.println("\n=== STATUS TOTAL ===");
        System.out.println("Ataque: " + AtkTotal + " || DEF: " + DefTotal);
        System.out.println("========================");
    }
}
