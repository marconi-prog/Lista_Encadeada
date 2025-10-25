package projeto;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        //criando o linkdlist
        LinkedList<Ninja> listDeNinjas = new LinkedList<Ninja>();
        listDeNinjas.add(new Ninja("Naruto Uzumaki", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Sasuke Uchiha", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Sakura Haruno", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Kakashi Hatake", 31, "Konoha"));
        listDeNinjas.add(new Ninja("Gaara", 17, "Areia"));
        listDeNinjas.add(new Ninja("Shikamaru Nara", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Temari", 18, "Areia"));


        //listar todos os ninjas
        System.out.println("lista de ninjas: " + listDeNinjas);


        //adc o ninja no inicio da lista
        listDeNinjas.addFirst(new Ninja("boruto", 19, "folha"));


        //remover no inicio
        listDeNinjas.removeFirst();


        //listar novamente
        System.out.println("lista de ninjas: " + listDeNinjas);


        //mostrar o ninja por indice
        Ninja segundo = listDeNinjas.get(2);
        System.out.println("segundo = " + segundo);
    }
}
