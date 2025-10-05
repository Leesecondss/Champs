package raca;
import champ.Personagem;
import item.Item;
import equipamento.Cajado;
public class Bruxo {
    public static void main(String[] args) {
    Personagem bruxo = new Personagem("Luis","Bruxo",13,7);
    Item cajado = new Item ("Cajado",50,10);
        bruxo.exibirPersonagem();
        System.out.println("\n=== ITEM EQUIPADO ===");
        System.out.println("Nome: " + cajado.getNome());
        System.out.println("Ataque: " + cajado.getAtaqueItem() + " || DEF: " + cajado.getDefesaItem());
        System.out.println("========================");
        int AtkTotal = bruxo.getAtk() + cajado.getAtaqueItem();
        int DefTotal = bruxo.getDef() + cajado.getDefesaItem();
        System.out.println("\n=== STATUS TOTAL ===");
        System.out.println("Ataque: " + AtkTotal + " || DEF: " + DefTotal);
        System.out.println("========================");

    }
}
