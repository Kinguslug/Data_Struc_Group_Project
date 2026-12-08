/*
  This class manages all the nodes and the BST (Binary Search Tree) structure.
*/
import java.util.ArrayList;
import java.util.List;

public class ProductBST {

  //Variable that keeps track of the starting point of our tree.
  private ProductNode root;

  //Constructor
  public ProductBST() {

    //Sets root to null because it contains no products yet.
    root = null;
  }

  //Giving the BST the ability to accept a new product.
  public void insert(ProductNode product) {

    //If the root is empty set it to the first product.
    if (root == null) {
      root = product;
      return;
    }

    //Set a veriable we can use to traverse the tree without changing root.
    ProductNode current = root;

    //This variable tracks whether we've successfully placed the product into the tree.
    boolean inserted = false;

    //While loop to to keep the product moving until it finds its spot.
    while(!inserted){

      //Checks to see if the product rating is less then the current rating and if it is current move left on the tree.
      if (product.getRating() < current.getRating()) {

        //Checks to see if the left has any value if not the product gets put into that empty slot.
        if (current.left == null) {
          current.left = product;

          //Breaks the loop.
          inserted = true;

        // Move down and continue searching.
        }else {
          current = current.left;
        }

      //Checks to see if the product rating is greater then the current rating.
      }else if (product.getRating() > current.getRating()){

        //Checks to see if the right has any value if not the product get put into that slot.
        if (current.right == null) {
          current.right = product;

          //Breaks the loop.
          inserted = true;

        // Move down and continue searching.
        }else {
          current = current.right;
        }

      }else {
        return;
      }
    }
  }

  public String getHighestRatedProduct() {
    //Check to see if the tree is populated
    if (root == null) {
      return null;
    }
    //Start node reference at root
    ProductNode current = root;
    //Move to the rightmost node, which has the highest rating
    while (current.right != null) {
      current = current.right;
    }
    //Return the highest rated product's name
    return current.getProductName();
  }

  public ArrayList<String> getTopProducts(int num) {
    //Initialize a list of product names
    ArrayList<String> products = new ArrayList<>();
    //Recursively fill the list as needed
    reverseInOrder(root, num, products);
    //Return completed list
    return products;
  }

  private void reverseInOrder(ProductNode current, int num, ArrayList<String> products) {
    //Stop recursion if the node is empty or enough products are found
    if (current == null || products.size() >= num) {
      return;
    }
    //Recursively traverse the right subtree
    reverseInOrder(current.right, num, products);
    //Check if there are enough products
    if (products.size() >= num) {
      return;
    }
    //Add the current product's name
    products.add(current.getProductName());
    //Recursively traverse the left subtree
    reverseInOrder(current.left, num, products);
  }

  /* Person 2 - Product Searching and Filtering */

  // Searches for a product by its name
  public ProductNode searchByName(String name){
    // Begins searching from the root of the BST
    return searchByNameRecursive(root, name);
  }

  // Recursive helper method for searching by name
  private ProductNode searchByNameRecursive(ProductNode current, String name){
    // Base case: return null if the current node is empty
    if (current == null){
      return null;
    }
    // Checks if the current product matches the requested name
    // Ignores differences in uppercase and lowercase letters
    if (current.getProductName().equalsIgnoreCase(name)){
      return current;
    }

    // Recursively searches the left subtree
    ProductNode result = searchByNameRecursive(current.left, name);

    // Returns the product if found in the left subtree
    if (result != null){
      return result;
    }

    // Otherwise, recursively searches the right subtree
    // Return null if the product can't be found
    return searchByNameRecursive(current.right, name);
  }


  // Retrieves product names within a specific rating range
  public List<String> getProductsInRange(double min, double max){
    // Creates an empty list to store matching product names
    List<String> products = new ArrayList<>();

    // Begins searching from the root of the BST
    rangeRecursive(root, min, max, products);

    // Returns the list of matching product names
    return products;
  }

  // Recursive helper method for searching within a rating range
  private void rangeRecursive(ProductNode current, double min, double max,
                             List<String> products){
    // Base case: will stop if the current node is empty
    if (current == null){
      return;
    }

    // Searches the left subtree if it may contain valid ratings
    // Products on the left have lower ratings
    if (current.getRating() > min){
      rangeRecursive(current.left, min, max, products);
    }

    // Checks if the current rating is within the specified range
    // Both the minimum and maximum ratings are inclusive
    if (current.getRating() >= min && current.getRating() <= max){
      // Adds the matching product's name to the list
      products.add(current.getProductName());
    }

    // Searches the right subtree if it may contain valid ratings
    // Products on the right have higher ratings
    if (current.getRating() < max){
      rangeRecursive(current.right, min, max, products);
    }
    // In-order traversal will retrieve matching products from lowest to highest rating
  }
}
