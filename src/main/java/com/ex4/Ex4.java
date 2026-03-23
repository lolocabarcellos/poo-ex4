/*Implemente a classe Cliente que possua os atributos nome,
saldo, e limite. Esta deve possuir tamb´em os m´etodos sacar(), 
depositar(), checarSaldo(), e obterNome(). Sabe-se que s´o ´e 
poss´ıvel sacar se o saldo+limite forem superiores `a quantia.
Os m´etodos sacar() e depositar() necessitam de parˆametros.
O m´etodo checarSaldo deve retornar o valor saldo+limite. O
m´etodo obterNome() deve retornar o nome do Cliente.
 */

package com.ex4;

public class Ex4 {

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Lorena", 1000, 500);
        System.out.println("Nome: " + cliente1.obterNome());
        System.out.println("Saldo + Limite: " + cliente1.checarSaldo());
        cliente1.sacar(1200);
        System.out.println("Saldo + Limite apos saque: " + cliente1.checarSaldo());
        cliente1.depositar(300);
        System.out.println("Saldo + Limite apos deposito: " + cliente1.checarSaldo());
    }
}
