/*
  This class manages all the nodes and the BST (Binary Search Tree) structure.
*/
import java.util.ArrayList;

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
}
