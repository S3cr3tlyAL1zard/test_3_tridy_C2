import java.util.ArrayList;

public class Module{

    private String name;

    private Module top;
    private Module bottom;
    private Module left;
    private Module right;

    private ArrayList<Item> items = new ArrayList<>();

    public Module(String name) {
        this.name = name;
    }

    public Module getTop() {
        return top;
    }

    public void setTop(Module top) {
        this.top = top;
    }

    public Module getBottom() {
        return bottom;
    }

    public void setBottom(Module bottom) {
        this.bottom = bottom;
    }

    public Module getLeft() {
        return left;
    }

    public void setLeft(Module left) {
        this.left = left;
    }

    public Module getRight() {
        return right;
    }

    public void setRight(Module right) {
        this.right = right;
    }

    @Override
    public String toString() {
        return name;
    }
}
