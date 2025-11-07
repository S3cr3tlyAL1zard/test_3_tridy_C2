import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Modules & Connections
        Module start = new Module("Dock");
        Module hall = new Module("Hall");
        Module storage = new Module("Storage Room");
        Module cafeteria = new Module("Cafeteria");

        start.setLeft(hall);

        hall.setRight(start);
        hall.setLeft(storage);
        hall.setTop(cafeteria);

        storage.setRight(hall);

        cafeteria.setBottom(hall);

        //Player
        //Player one = new Player("Protagonist", start, );

        //Items
        Item key = new Item("Plasma Key");
        Item card = new Item("Tier 1 Clearance Card");
        Item tablet = new Item("Service Tablet");
        Item apple = new Item("Apple");

        //Actual Game
        System.out.println("Nacházíš se v: " + start);
        System.out.println("Můžeš jít do: " + start.getLeft());
        System.out.println("V místnosti se nachází: " + key);
        String input = sc.nextLine();

        if(input.equalsIgnoreCase("Hall")){
            System.out.println("Přešel jsi do: " + start.getLeft());
            System.out.println("Můžeš jít do: " + hall.getRight() + ", " + hall.getTop() + ", " + hall.getLeft());
            System.out.println("Nachází se zde: " + card);


        }
    }
}