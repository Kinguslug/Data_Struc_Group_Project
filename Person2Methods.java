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

  // Recursively searchs the left subtree
  ProductNode result = searchByNameRecursive(current.left, name);

  // Returns the product if found in the left subtree
  if (result != null){
    return result;
  }

  // Otherwise, recursively searchs the right subtree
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

  // Searchs the left subtree if it may contain valid ratings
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

  // Searchs the right subtree if it may contain valid ratings
  // Products on the right have higher ratings
  if (current.getRating() < max){
    rangeRecursive(current.right, min, max, products);
  }
  // In-order traversal will retrieve matching products from lowest to highest rating
}
