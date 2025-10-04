public class Personagem {
    private String nome;
    private int atk;
    private int def;

    public Personagem(String nome, int atk, int def){
      this.nome=nome;
      this.atk=atk;
      this.def=def;
    }
    public void exibirPersonagem() {
    System.out.println("\n=== PERSONAGEM CRIADO ===");
    System.out.println("Tipo: " + nome);
    System.out.println("Ataque: " + atk +" || DEF: " + def );
    System.out.println("========================");
    }
    public String getNome() {
       return nome;
    }
    public void setNome(String nome) {
       this.nome = nome;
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
}




