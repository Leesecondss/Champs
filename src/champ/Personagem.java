package champ;
public class Personagem {
    private String nome;
    private int atk;
    private int def;
    protected String tipo;

    public Personagem(String nome,String tipo, int atk, int def){
        this.nome=nome;
        this.tipo=tipo;
        this.atk=atk;
        this.def=def;
    }
    public void exibirPersonagem() {
        System.out.println("\n=== PERSONAGEM CRIADO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Ataque: " + atk +" || DEF: " + def );
        System.out.println("========================");
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public  String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getAtk() {
        return atk;
    }
    public void setAtk(int atk) {
        this.atk = atk;
    }
    public int getDef() {
        return def;
    }
    public void setDef(int def) {
        this.def = def;
    }
    public static class Item {
        private String nome;
        private int atkAdicional;
        private int defAdicional;

        public Item(String nome, int atkAdicional, int defAdicional){
            this.nome=nome;
            this.atkAdicional=atkAdicional;
            this.defAdicional=defAdicional;
        }
        public void ExibirItem(){
            System.out.println("\n=== Champ.Personagem.Item Criado ===");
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
        public void equiparItem(Personagem champ) {
            champ.setAtk(champ.getAtk() + this.atkAdicional);
            champ.setDef(champ.getDef() + this.defAdicional);
            System.out.println(champ.getNome() + "equipou" + this.nome + "(+" + this.atkAdicional + "," + this.defAdicional + ")");
        }
    }
}
