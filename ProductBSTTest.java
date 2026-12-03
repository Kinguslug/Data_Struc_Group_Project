public class ProductBSTTest {
    public static void main(String[] args) {
        //Initialize the tree
        ProductBST tree = new ProductBST();
        //Add products
        tree.insert(new ProductNode(50, "P1", "Laptop"));
        tree.insert(new ProductNode(30, "P2", "Mouse"));
        tree.insert(new ProductNode(70, "P3", "Keyboard"));
        tree.insert(new ProductNode(40, "P4", "Monitor"));
        //Highest rated test
        System.out.println(tree.getHighestRatedProduct());
        //Test rating list
        System.out.println(tree.getTopProducts(1));
        System.out.println(tree.getTopProducts(2));
        System.out.println(tree.getTopProducts(3));
        System.out.println(tree.getTopProducts(4));
        //Test edge cases
        System.out.println(tree.getTopProducts(10));
        System.out.println(tree.getTopProducts(0));
        System.out.println(tree.getTopProducts(-1));
    }
}
