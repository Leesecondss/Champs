public class ItemEquipado {
    private int atk;
    private int def;

    public ItemEquipado(String nome, int atk, int def){

        this.atk=atk;
        this.def=def;
    }
    public void aplicarItem(int atkadicional, int defadicional){
        this.atk+= atkadicional;
        this.def+= defadicional;
    }
    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }
    public void EquipadoItem() {
        System.out.println("===================================");
        System.out.println(" PERSONAGEM EQUIPADO ");
        System.out.println("Nome: " + getNome());
        System.out.println("ATK: " + atkAdicional + " || DEF: " + defAdicional);
        System.out.println("===================================");
    }
}

