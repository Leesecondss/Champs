package raca;
import champ.Personagem;
import equipamento.Cajado;
import item.Item;

public class Mago {
    public static void main(String[] args) {
        Personagem mago = new Personagem("Pedro","Mago",25,7);
        Item cajado = new Item("Cajado",50,10);
        mago.exibirPersonagem();

        System.out.println("\n=== ITEM EQUIPADO ===");
        System.out.println("Nome: " + cajado.getNome());
        System.out.println("Ataque: " + cajado.getAtaqueItem() + " || DEF: " + cajado.getDefesaItem());
        System.out.println("========================");
        int AtkTotal = mago.getAtk() + cajado.getAtaqueItem();
        int DefTotal = mago.getDef() + cajado.getDefesaItem();
        System.out.println("\n=== STATUS TOTAL ===");
        System.out.println("Ataque: " + AtkTotal + " || DEF: " + DefTotal);
        System.out.println("========================");
    }
}
