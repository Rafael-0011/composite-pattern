import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> contents;

    public Directory(String name) {
        this.name = name;
        this.contents = new ArrayList<>();
    }

    public void add(FileSystemComponent component) {
        contents.add(component);
    }

    public void remove(FileSystemComponent component) {
        contents.remove(component);
    }

    @Override
    public void display() {
        System.out.println("📁 Pasta: " + name);
        for (FileSystemComponent component : contents) {
            component.display();
        }
    }

    @Override
    public long getSize() {
        long totalSize = 0;
        for (FileSystemComponent component : contents) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
}

