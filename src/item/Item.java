package item;
import champ.Personagem;
import raca.Bruxo;
import  raca.Guerreiro;
import equipamento.Cajado;
import equipamento.Espada;
public class Item {
    private String nome;
    private int atkAdicional;
    private int defAdicional;

    public Item(String nome, int atkAdicional, int defAdicional) {
        this.nome = nome;
        this.atkAdicional = atkAdicional;
        this.defAdicional = defAdicional;
    }

    public void ExibirItem() {
        System.out.println("\n=== items.Item Criado ===");
        System.out.println("Nome: " + this.nome);
        System.out.println("Ataque: " + this.atkAdicional + " || Defesa: " + this.defAdicional);
        System.out.println("========================");
    }
    public String getNome() {
        return this.nome;
    }
    public int getAtk() {
        return this.atkAdicional;
    }

    public int getDef() {
        return this.defAdicional;
    }
    public void equiparItem(Personagem champ) {
        champ.setAtk(champ.getAtk() + this.atkAdicional);
        champ.setDef(champ.getDef() + this.defAdicional);
        System.out.println(champ.getNome() + "equipou" + this.nome + "(+" + this.atkAdicional + "," + this.defAdicional + ")");

    }

}
