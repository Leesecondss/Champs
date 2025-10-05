package item;
import champ.Personagem;
import raca.Bruxo;
import raca.Guerreiro;
import equipamento.Cajado;
import equipamento.Espada;
public class Item {
    private String nome;
    private int ataqueItem;
    private int defesaItem;

    public Item(String nome, int ataqueItem, int defesaItem) {
        this.nome = nome;
        this.ataqueItem = ataqueItem;
        this.defesaItem = defesaItem;
    }

    public void ExibirItem() {
        System.out.println("\n=== items.Item Criado ===");
        System.out.println("Nome: " + nome);
        System.out.println("Ataque: " + ataqueItem + " || Defesa: " + defesaItem);
        System.out.println("========================");
    }
    public String getNome() {
        return this.nome;
        }
    public void setNome(String nome){
        this.nome= nome;
    }
    public int getAtaqueItem() {
        return this.ataqueItem;
    }

    public int getDefesaItem() {
        return this.defesaItem;
    }
    public void equiparItem(Personagem champ) {
        champ.setAtk(champ.getAtk() + ataqueItem);
        champ.setDef(champ.getDef() + defesaItem);
        System.out.println(champ.getNome() + "equipou" + nome + "(+" + ataqueItem + "," + defesaItem + ")");

    }

}
