import java.util.List;
import java.util.Map;

public class Item {
    private String name;
    private Map<String, Module> adjecentRoom;
    private List<Item> items;

    public Item(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    @Override
    public String toString() {
        return name;
    }
}
