/*
 * Author: Amanda Chen
 * Email: amchen5@wisc.edu
 * Course: CS300, Fall 2025
 * Assignment: 12 Program: Movie Database
 * Citations:
 * - CS 300 Style Guide
 */

/**
 * This class tests the methods in the MovieDatabase class
 */
public class MovieDatabaseTester {
  //////////////////////////////////////// COMPARE TO ////////////////////////////////////////

  public static boolean testMovieCompareTo() {
    boolean test1 = testCompareToDiffRating();
    boolean test2 = testCompareToSameRatingDiffTitle();
    boolean test3 = testCompareToEqual();
    if (!test1) {
      System.out.println("diffRating FAIL ");
    }
    if (!test2) {
      System.out.println("diffTitle FAIL ");
    }
    if (!test3) {
      System.out.println("equals FAIL ");
    }
    return test1 && test2 && test3;
  }
	
  private static boolean testCompareToDiffRating() {
    // TODO: compare movies with different scores and verify the results
    boolean allPass = true;
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.7f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.78f);

    allPass &= mov1.compareTo(mov2) < 0;
    allPass &= mov2.compareTo(mov1) > 0;
    return allPass;
  }
	
  private static boolean testCompareToSameRatingDiffTitle() {
    // TODO: compare movies with the same score but different titles and verify the results
    boolean allPass = true;
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.7f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.7f);

    allPass &= mov1.compareTo(mov2) > 0;
    allPass &= mov2.compareTo(mov1) < 0;
    return allPass;
  }
	
  private static boolean testCompareToEqual() {
    // TODO: compare movies with the same score and title and verify the results
    boolean allPass = true;
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.7f);
    Movie mov2 = new Movie("Zootopia", "Family", 0.7f);

    allPass &= mov1.compareTo(mov2) == 0;
    allPass &= mov2.compareTo(mov1) == 0;
    return allPass;
  }
	
  ////////////////////////////////////// LOOKUP: Title //////////////////////////////////////
	
  public static boolean testTitleLookup() {
    boolean test1 = testLookupRoot();
    boolean test2 = testLookupLeft();
    boolean test3 = testLookupRight();
    boolean test4 = testLookupNotPresent();
    if (!test1) {
      System.out.println("lookupRoot FAIL ");
    }
    if (!test2) {
      System.out.println("lookupLeft FAIL ");
    }
    if (!test3) {
      System.out.println("lookupRight FAIL ");
    }
    if (!test4) {
      System.out.println("lookupNotPresent FAIL");
    }
    return test1 && test2 && test3 && test4;
  }
	
  // HINT: for these testers, add one Movie at the root and then build the rest of the tree manually
  // using the reference returned by getRoot(), so that you are not relying on the correctness of
  // the addMovie() method.

  private static boolean testLookupRoot() {
    Movie mov1 = new Movie("Zootopia", "Comedy", 1f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov3 = new Movie("Up", "Adventure", 0.8f);
    
    BSTNode<Movie> left = new BSTNode(mov2);
    BSTNode<Movie> right = new BSTNode(mov1);
    BSTNode<Movie> root = new BSTNode(mov3, left, right);
    
    return MovieDatabase.lookupHelper(root, "Up").equals(mov3);
  }

  private static boolean testLookupLeft() {
    Movie mov1 = new Movie("Zootopia", "Comedy", 1f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.9f);
    Movie mov3 = new Movie("Up", "Adventure", 0.95f);
    Movie mov4 = new Movie("Parasite", "Drama", 0.85f);

    BSTNode<Movie> left = new BSTNode<>(mov4);
    left.setRight(new BSTNode<>(mov2));
    BSTNode<Movie> right = new BSTNode<>(mov1);
    BSTNode<Movie> root = new BSTNode<>(mov3, left, right);

    Movie result = MovieDatabase.lookupHelper(root, "Incantation");
    return result != null && result.equals(mov2);
  }

  private static boolean testLookupRight() {
    Movie mov1 = new Movie("Zootopia", "Comedy", 1f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.9f);
    Movie mov3 = new Movie("Up", "Adventure", 0.95f);
    Movie mov4 = new Movie("Parasite", "Drama", 0.85f);
    
    BSTNode<Movie> left = new BSTNode<>(mov4);
    left.setRight(new BSTNode<>(mov2));
    BSTNode<Movie> right = new BSTNode<>(mov1);
    BSTNode<Movie> root = new BSTNode<>(mov3, left, right);
    
    Movie result = MovieDatabase.lookupHelper(root, "Zootopia");
    return result != null && result.equals(mov1);
  }

  private static boolean testLookupNotPresent() {
    Movie mov1 = new Movie("Zootopia", "Comedy", 1f);
    Movie mov2 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov3 = new Movie("Up", "Adventure", 0.8f);

    BSTNode<Movie> left = new BSTNode(mov2);
    BSTNode<Movie> right = new BSTNode(mov1);
    BSTNode<Movie> root = new BSTNode(mov3, left, right);
    
    return MovieDatabase.lookupHelper(root, "Parasite") == null;
  }
	
  ///////////////////////////////////////// ADD /////////////////////////////////////////

  public static boolean testAdd() {
    boolean test1 = testAddMovieEmpty();
    boolean test2 = testAddMovie();
    boolean test3 = testAddMovieDuplicate();
    if (!test1) {
      System.out.println("addEmpty FAIL ");
    }
    if (!test2) {
      System.out.println("addMovie FAIL ");
    }
    if (!test3) {
      System.out.println("addDuplicate FAIL ");
    }
    return test1 && test2 && test3;
  }
	
  private static boolean testAddMovieEmpty() {
    boolean allPass = true;
    Movie mov1 = new Movie("Zootopia", "Comedy", 1f);
    MovieDatabase empty = new MovieDatabase();
    
    allPass &= empty.addMovie(mov1);
    allPass &= empty.size() == 1 && empty.count() == 1;
    allPass &= empty.getRoot().getData().equals(mov1);
    
    // TODO: verify that addMovie() correctly adds a movie to an empty BST
    return allPass;
  }

  private static boolean testAddMovie() {
    // TODO: verify that addMovie() correctly adds a movie to a non-empty BST
    // Each time you add a movie, make sure that:
    // (1) the method returns true
    // (2) the size and count have increased correctly
    // (3) the output of prettyPrint() is the tree that you expect (you may do this one visually)
    boolean allPass = true;
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.85f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov4 = new Movie("Up", "Adventure", 0.9f); 

    MovieDatabase movies = new MovieDatabase();

    allPass &= movies.addMovie(mov1);
    allPass &= movies.addMovie(mov2);
    allPass &= movies.addMovie(mov3);
    allPass &= movies.addMovie(mov4);

    BSTNode<Movie> root = movies.getRoot();
    allPass &= root != null && root.getData().equals(mov1);
    allPass &= root.getLeft() != null && root.getLeft().getData().equals(mov2);
    allPass &= root.getLeft().getLeft() != null && root.getLeft().getLeft().getData().equals(mov3);
    allPass &= root.getRight() != null && root.getRight().getData().equals(mov4);

    if (root.getLeft() != null) {
      allPass &= root.getLeft().getRight() == null;
    }
    if (root.getRight() != null) {
      allPass &= root.getRight().getLeft() == null;
      allPass &= root.getRight().getRight() == null;
    }

    System.out.println(movies.prettyPrint());

    allPass &= movies.size() == 4 && movies.count() == 4;

    return allPass;
  }
	
  private static boolean testAddMovieDuplicate() {
    // PROVIDED TESTER METHOD
    MovieDatabase database = new MovieDatabase();
    Movie movieA = new Movie("Movie A", "Crime", 9.0f);
    Movie movieB = new Movie("Movie B", "Crime", 8.0f);
    Movie movieC = new Movie("Movie C", "Crime", 9.2f);
    Movie duplicate = new Movie("Movie A", "Crime", 9.0f);
    
    // create a simple, 3-node BST
    database.addMovie(movieA);
    BSTNode<Movie> root = database.getRoot();
    BSTNode<Movie> left = new BSTNode<Movie>(movieB);
    BSTNode<Movie> right = new BSTNode<Movie>(movieC);
    root.setLeft(left);
    root.setRight(right);

    boolean allPass = true;
    int prevSize = database.size(); // won't be 3, but let's make sure it doesn't change
    
    // attempt to add a duplicate movie (separate object, same attributes)
    boolean ret = database.addMovie(duplicate);
    if (ret) {
      System.out.println("Adding a duplicate value returned true");
      allPass = false;
    }

    // verify that size did not change
    if (database.size() != prevSize) {
      System.out.println("Adding a duplicate value modified the size field");
      allPass = false;
    }
    
    // manually verify that all values are still where we expect them to be in the tree
    if (!movieA.equals(database.getRoot().getData()) || 
        !movieB.equals(database.getRoot().getLeft().getData()) || 
        !movieC.equals(database.getRoot().getRight().getData())) {
      System.out.println("Adding a duplicate value changed existing node values");
      allPass = false;
    }

    // use helper method (below) to ensure that the two leaf nodes are still leaves
    if (!isLeafNode(database.getRoot().getLeft()) ||
        !isLeafNode(database.getRoot().getRight())) {
      System.out.println("Found modification after attempting to add duplicate:\n" + 
          database.prettyPrint());
      allPass = false;
    }

    return allPass;
  }

  private static boolean isLeafNode(BSTNode<Movie> node) {
    return node.getLeft() == null && node.getRight() == null;
  }
	
  ///////////////////////////////////////// REMOVE /////////////////////////////////////////

  public static boolean testRemove() {
    boolean test1 = testRemoveMoviePresent();
    boolean test2 = testRemoveMovieNotPresent();
    if (!test1) {
      System.out.println("removePresent FAIL ");
    }
    if (!test2) {
      System.out.println("removeNotPresent FAIL ");
    }
    return test1 && test2;
  }
	
  private static boolean testRemoveMoviePresent() {
    // TODO: verify that removeMovie() correctly removes a movie that exists in the tree
    boolean allPass = true;
    MovieDatabase movies = new MovieDatabase();

    Movie mov1 = new Movie("Zootopia", "Comedy", 0.85f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov4 = new Movie("Up", "Adventure", 0.9f);
    movies.addMovie(mov1);
    movies.addMovie(mov2);
    movies.addMovie(mov3);
    movies.addMovie(mov4);

    allPass &= movies.removeMovie(mov2);

    allPass &= movies.lookup("Zootopia") != null;
    allPass &= movies.lookup("Incantation") != null;
    allPass &= movies.lookup("Up") != null;

    allPass &= movies.size() == 3;

    return allPass;
  }

  private static boolean testRemoveMovieNotPresent() {
    // TODO: verify that removeMovie() correctly leaves the data structure unchanged when the movie
    // to remove is not present in the tree
    boolean allPass = true;
    MovieDatabase movies = new MovieDatabase();
    
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.85f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov4 = new Movie("Up", "Adventure", 0.9f);
    movies.addMovie(mov1);
    movies.addMovie(mov2);
    movies.addMovie(mov3);
    movies.addMovie(mov4);

    allPass &= !movies.removeMovie(new Movie("Spirited Away", "Animation", 0.65f));
    allPass &= movies.lookup("Zootopia") != null;
    allPass &= movies.lookup("Maze Runner") != null;
    allPass &= movies.lookup("Incantation") != null;
    allPass &= movies.lookup("Up") != null;

    allPass &= movies.size() == 4;
    return allPass;
  }
	
  ////////////////////////////////////////// GET NEXT /////////////////////////////////////////

  public static boolean testGetNext() {
    boolean test1 = testGetNextHasRightChild();
    boolean test2 = testGetNextNoRightChild();
    boolean test3 = testGetNextLargestValueInTree();
    if (!test1) {
      System.out.println("afterRoot FAIL ");
    }
    if (!test2) {
      System.out.println("afterLeft FAIL ");
    }
    if (!test3) {
      System.out.println("afterRight FAIL ");
    }
    return test1 && test2 && test3;
  }
	
  private static boolean testGetNextHasRightChild() {
    // TODO: verify that next() returns the correct Movie when passed a movie which has a right
    // child in the current BST structure
    MovieDatabase movies = new MovieDatabase();

    Movie mov1 = new Movie("Zootopia", "Comedy", 0.65f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov4 = new Movie("Up", "Adventure", 0.8f);
    
    movies.addMovie(mov1);
    movies.addMovie(mov2);
    movies.addMovie(mov3);
    movies.addMovie(mov4);

    try {
      Movie successor = movies.next(mov1);
      return successor != null && successor.equals(mov3);
    } catch (Exception e) {
      return false;
    }
  }

  private static boolean testGetNextNoRightChild() {
    // TODO: verify that next() returns the correct Movie when passed a movie which has NO right
    // child in the current BST structure (but DOES have a successor value)
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.85f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);

    MovieDatabase movies = new MovieDatabase();
    movies.addMovie(mov1);
    movies.addMovie(mov2);
    movies.addMovie(mov3);

    try {
      Movie successor = movies.next(mov2);
      return successor != null && successor.equals(mov1);
    } catch (Exception e) {
      return false;
    }
  }

  private static boolean testGetNextLargestValueInTree() {
    // TODO: verify that next() returns the null when passed the largest value in the BST
    Movie mov1 = new Movie("Zootopia", "Comedy", 0.85f);
    Movie mov2 = new Movie("Maze Runner", "Science Fiction", 0.78f);
    Movie mov3 = new Movie("Incantation", "Horror", 0.7f);
    Movie mov4 = new Movie("Up", "Adventure", 0.8f);

    MovieDatabase movies = new MovieDatabase();
    movies.addMovie(mov1);
    movies.addMovie(mov2);
    movies.addMovie(mov3);
    movies.addMovie(mov4);

    try {
      Movie successor = movies.next(mov1);
      return successor == null;
    } catch (Exception e) {
      return false;
    }
  }

  ///////////////////////////////////////// MAIN /////////////////////////////////////////

  public static void main(String[] args) {
    System.out.println("Movie compareTo(): " + (testMovieCompareTo() ? "PASS" : "FAIL"));
    System.out.println("MovieDatabase lookup(): " + (testTitleLookup() ? "PASS" : "FAIL"));
    System.out.println("MovieDatabase add(): " + (testAdd() ? "PASS" : "FAIL"));
    System.out.println("MovieDatabase remove(): " + (testRemove() ? "PASS" : "FAIL"));
    System.out.println("MovieDatabase next(): " + (testGetNext() ? "PASS" : "FAIL"));
  }

}
