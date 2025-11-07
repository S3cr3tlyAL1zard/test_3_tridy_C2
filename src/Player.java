import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private Module currentRoom;
    private List<Item> inventory;


    public Player(String name, Module start){
        this.name = name;
        this.currentRoom = start;
        this.inventory = new ArrayList<>();

    }
    public Module getCurrentRoom() {
        return currentRoom;
    }
}
