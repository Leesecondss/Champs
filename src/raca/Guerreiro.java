package raca;
import item.Item;
import equipamento.Espada;
import champ.Personagem;

public class Guerreiro {
    public static void main(String[] args) {
        Personagem guerreiro = new Personagem("Jonathan","Guerreiro",20,15);
        guerreiro.exibirPersonagem();
        guerreiro.equiparItem();
        System.out.println("\n=== PERSONAGEM CRIADO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Ataque: " + atk + " || DEF: " + def);
        System.out.println("========================");
    }
}
