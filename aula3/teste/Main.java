package teste;

public class Main{
    public static void main(String[] args){
        Cliente cliente1 = new Cliente();
        Filme filme1 = new Filme();

        cliente1.nome = "Alisson";
        cliente1.idade = 18;

        filme1.nome = "Vingadores";
        filme1.estoque = 1;
        
        cliente1.alugarFilme(filme1);
    } 
}