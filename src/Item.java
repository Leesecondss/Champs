public class Item {
    private String nome;
    private int atkAdicional;
    private int defAdicional;

    public Item(String nome, int atkAdicional, int defAdicional){
        this.nome=nome;
        this.atkAdicional=atkAdicional;
        this.defAdicional=defAdicional;
    }
    public void ExibirItem(){
        System.out.println("\n=== Item Criado ===");
        System.out.println("Nome: " + nome);
        System.out.println("Ataque: " + atkAdicional + " || Defesa: "+defAdicional);
        System.out.println("========================");
    }
    public String getNome(){
        return nome;
    }
    public int getAtk(){
        return atkAdicional;
    }
    public int getDef(){
        return defAdicional;
    }
}
