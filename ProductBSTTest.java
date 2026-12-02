public class ProductBSTTest {
    public static void main(String[] args) {

        ProductBST tree = new ProductBST();

        tree.insert(new ProductNode(50, "P1", "Laptop"));
        tree.insert(new ProductNode(30, "P2", "Mouse"));
        tree.insert(new ProductNode(70, "P3", "Keyboard"));
        tree.insert(new ProductNode(40, "P4", "Monitor"));
    }
}
