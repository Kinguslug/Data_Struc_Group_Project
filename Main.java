import java.util.Scanner;

public class Main {
  private static void bootText() throws InterruptedException {
    //Display the welcome message
    System.out.println("=================================================");
    System.out.println("Welcome to the Krusty Krab may I take your order?");
    System.out.println("=================================================");
    //Loop through the startup animation
    for (int i = 0; i < 12; i++) {
      //Determine how many dots to display
      int dotCount = (i % 3) + 1;
      //Create a string containing the dots
      String dots = ".".repeat(dotCount);
      //Overwrite the previous startup message
      System.out.print("\rStarting up" + dots + "   ");
      //Wait before updating the animation
      Thread.sleep(400);
    }
    //Display the completed startup message
    System.out.println("\rStartup complete");
    System.out.println("Type 'help' for available commands");
  }

  private static boolean takeInput(String input) {
    //Check to see if the input is empty or blank
    return !input.isBlank();
  }

  public static void topCommand(ProductBST tree, Scanner input) {
    //Ask the user how many products they would like to view
    System.out.println("Please enter how many products you would like to view.");
    System.out.print("Enter here: ");
    //Store the number of products requested
    int num = Integer.parseInt(input.nextLine().trim());
    //Retrieve and display the top rated products
    System.out.println(tree.getTopProducts(num));
  }

  public static void searchCommand(ProductBST tree, Scanner input) {
    //Ask the user for the name of the product they are looking for
    System.out.println("Please enter the name of the product you would like to search for.");
    System.out.print("Enter here: ");
    //Store the product name
    String name = input.nextLine().trim();
    //Search the tree for the product
    ProductNode result = tree.searchByName(name);
    //Display the product if it was found
    if (result != null) {
      System.out.println(result);
    }
    else {
      //Notify the user that the product could not be found
      System.out.println("No product named \"" + name + "\" was found.");
    }
  }

  public static void rangeCommand(ProductBST tree, Scanner input) {
    //Ask the user for the minimum rating
    System.out.println("Please enter the minimum rating.");
    System.out.print("Enter here: ");
    //Store the minimum rating
    double min = Double.parseDouble(input.nextLine().trim());
    //Ask the user for the maximum rating
    System.out.println("Please enter the maximum rating.");
    System.out.print("Enter here: ");
    //Store the maximum rating
    double max = Double.parseDouble(input.nextLine().trim());
    //Retrieve and display the products within the rating range
    System.out.println(tree.getProductsInRange(min, max));
  }

  public static void addProduct(ProductBST tree, Scanner input) {
    //Ask the user for the product name
    System.out.println("Please enter the name of the product you would like to add.");
    System.out.print("Enter here: ");
    //Store the product name
    String name = input.nextLine();
    //Ask the user for the product ID
    System.out.println("Please enter the product ID of the product you would like to add.");
    System.out.print("Enter here: ");
    //Store the product ID
    String id = input.nextLine();
    //Ask the user for the product rating
    System.out.println("Please enter the rating of the product you would like to add.");
    System.out.print("Enter here: ");
    //Store the product rating
    double rating = Double.parseDouble(input.nextLine().trim());
    //Create a new product node and insert it into the tree
    tree.insert(new ProductNode(rating, id, name));
  }

  private static boolean handleCommands(String command, ProductBST tree, Scanner input) {
    //Convert the command to lowercase and check for a matching case
    switch (command.toLowerCase()) {
      case "help":
        //Display all available commands
        System.out.println("Available commands:");
        System.out.println("help\nadd\nsearch\nrange\nhighest\ntop\nclear\nexit");
        return true;
      case "add":
        addProduct(tree, input);
        return true;
      case "search":
        //Call the method used to search for a product by name
        searchCommand(tree, input);
        return true;
      case "range":
        //Call the method used to display products within a rating range
        rangeCommand(tree, input);
        return true;
      case "highest":
        //Retrieve and display the highest rated product
        System.out.println("The highest rated product is the " + tree.getHighestRatedProduct() + ".");
        return true;
      case "top":
        //Call the method used to display the top rated products
        topCommand(tree, input);
        return true;
      case "clear":
        //Move the cursor to the top and clear the console
        System.out.print("\033[H\033[2J");
        //Flush the output buffer
        System.out.flush();
        return true;
      case "exit":
        //Display the shutdown message
        System.out.println("Goodbye everyone, I'll remember you all in therapy.");
        //Return false to stop the console loop
        return false;
      default:
        //Display that the user gave an invalid command
        System.out.println("Invalid command. Type 'help' for available commands.");
        return true;
    }
  }

  private static void start() {
    //Initialize the scanner
    Scanner input = new Scanner(System.in);
    //Initialize the tree
    ProductBST tree = new ProductBST();
    //Add products
    tree.insert(new ProductNode(50, "P1", "Laptop"));
    tree.insert(new ProductNode(30, "P2", "Mouse"));
    tree.insert(new ProductNode(70, "P3", "Keyboard"));
    tree.insert(new ProductNode(40, "P4", "Monitor"));
    tree.insert(new ProductNode(20, "P5", "Projector"));
    tree.insert(new ProductNode(80, "P6", "Headphones"));
    //Set running bool
    boolean running = true;
    //Keep the console running until running is set to false
    while (running) {
      //Prompt the user for input
      System.out.print("Awaiting input: ");
      //Store the user's input
      String str = input.nextLine().trim();
      //Check to see if the input is valid
      if (takeInput(str)) {
        //Handle the command and update the running bool
        running = handleCommands(str, tree, input);
      }
      else {
        //Notify the user that their input is invalid
        System.out.println("Invalid input");
      }
    }
    //Close the scanner once the console stops running
    input.close();
  }

  public static void main(String[] args) throws InterruptedException {
    //Start console
    bootText();
    start();
  }
}
