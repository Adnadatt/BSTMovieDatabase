/*
 * Author: Amanda Chen
 * Email: amchen5@wisc.edu
 * Course: CS300, Fall 2025
 * Assignment: 12 Program: Movie Database
 * Citations:
 * - CS 300 Style Guide
 */

import java.util.Iterator;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * This class models a database of movies, storing movies ordered by the ratings you give to them
 */
public class MovieDatabase implements Iterable<Movie> {
  /** The root node of the binary tree */
  private BSTNode<Movie> root;

  /** The current number of nodes that have been added to the tree */
  private int size;

  /**
   * Creates an empty MovieDatabase
   */
  public MovieDatabase() {
    this.size = 0;
    this.root = null;
  }

  /**
  * An accessor method for the size variable. If everything has been implemented properly, this
  * should produce the same results as count() below, but in O(1) time instead of O(N).
  * @return the number of nodes expected to be present in this BST
  */
  public int size() {
    return this.size;
  }

  /**
  * Returns the root node of the binary tree, for testing purposes. You can use this reference to
  * manually build a tree structure without using the add method: save this value in a variable in
  * your tester method and use setLeft/setRight to add nodes manually.
  *
  * @return a reference to the root node of the binary tree
  */
  protected BSTNode<Movie> getRoot() {
    return this.root;
  }

  /**
  * PROVIDED:
  * Returns an iterator over the movies in the database.
  * @return an iterator over the movies in the database
  */
  public Iterator<Movie> iterator() {
    return new MovieIterator(this);
  }

  // //////////////////// COUNT //////////////////////

  /**
  * PROVIDED:
  * Returns the number of movies currently present in the BST.
  * @return the number of movies in the database
  */
  public int count() {
    return countHelper(root);
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED RECURSIVELY.
  *
  * Returns the size of the subtree rooted at the given node.
  * @param node the root of this subtree
  * @return the number of movies in this subtree
  */
  protected static int countHelper(BSTNode<Movie> node) {
    if (node == null) {
      return 0;
    }
    
    return 1 + countHelper(node.getLeft()) + countHelper(node.getRight());
  }

  // //////////////////// GET MIN ////////////////////

  /**
  * PROVIDED:
  * Finds the movie with the lowest rating in the database. If the tree is empty, returns null.
  * @return the Movie with the lowest rating, or null if the tree is empty.
  */
  public Movie getMinRating() {
    if (root == null) {
      return null;
    }
    
    return getMinRatingHelper(root);
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Returns the Movie with the smallest rating in the current subtree.
  * @param node the root node of the tree to search; must not be null
  * @return the Movie with the smallest rating in the current subtree
  */
  protected static Movie getMinRatingHelper(BSTNode<Movie> node) {
    if (node.getLeft() == null) {
      return node.getData();
    }
    return getMinRatingHelper(node.getLeft());
  }

  // //////////////////// GET MAX ////////////////////

  /**
  * PROVIDED:
  * Finds the movie with the highest rating in the database. If the tree is empty, returns null.
  * @return the Movie with the highest rating, or null if the tree is empty.
  */
  public Movie getMaxRating() {
    if (root == null) {
      return null;
    }
    
    return getMaxRatingHelper(root);
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Returns the Movie with the largest rating in the current subtree.
  * @param node the root node of the tree to search; must not be null
  * @return the Movie with the largest rating in the current subtree
  */
  protected static Movie getMaxRatingHelper(BSTNode<Movie> node) {
    if (node.getRight() == null) {
      return node.getData();
    }
    return getMaxRatingHelper(node.getRight());
  }

  // //////////////////// LOOKUP: TITLE ////////////////////

  /**
  * PROVIDED:
  * Returns a Movie reference with the given title. You may assume that there is AT MOST ONE Movie
  * with the title in the tree.
  * @param title the title of the movie to find
  * @return a reference to the Movie with the given title, or null if no Movie with this title is
  * present in the tree
  */
  public Movie lookup(String title) {
    if (root == null) {
      return null;
    }
    
    return lookupHelper(root, title);
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Exhaustively searches the tree for a Movie with the given title. Note that the tree
  * is ordered primarily by SCORE and binary search cannot be used for this lookup!
  * @param node the root of this subtree
  * @param title the title of the movie to find
  * @return a reference to the Movie with the given title, or null if no Movie with this title is
  * present in the subtree
  */
  protected static Movie lookupHelper(BSTNode<Movie> node, String title) {
    if (node == null) {
      return null;
    }
    
    Movie data = node.getData();
    if (node.getData().getTitle().equals(title)) {
      return data;
    }

    Movie foundLeft = lookupHelper(node.getLeft(), title);
    if (foundLeft != null) {
      return foundLeft;
    }

    return lookupHelper(node.getRight(), title);
  }

  // //////////////////// ADD ////////////////////

  /**
  * PROVIDED:
  * Adds a new Movie to this MovieDatabase.
  *
  * If the root is null, creates a new node with the given Movie and sets it as the root. Otherwise,
  * calls the addMovieHelper() method to recursively add the Movie to the tree. If the Movie is
  * already in the tree, they will NOT be added again (return false).
  * @param movie the movie to add to the tree
  * @return true if the Movie was successfully added, false otherwise
  */
  public boolean addMovie(Movie movie) {
    if (root == null) {
      root = new BSTNode<Movie>(movie);
      size++;
      return true;
    }
    boolean result = addMovieHelper(root, movie);
    if (result) {
      size++;
    }
    return result;
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Adds a new movie to the tree rooted at the given node. If the movie is already in the
  * tree, they will NOT be added again.
  *
  * @param node the root node of the tree to add the movie to
  * @param movie the movie to add to the tree
  * @return true if the movie was successfully added, false otherwise
  */
  protected static boolean addMovieHelper(BSTNode<Movie> node, Movie movie) {
    if (node == null || movie ==  null) {
      return false;
    }
    
    int cmpTo = movie.compareTo(node.getData());

    if (cmpTo == 0) { // duplicate
      return false;
    }

    // compare movie ratings to determine left/right placement
    if (cmpTo < 0) {
      // go left
      if (node.getLeft() == null) {
        node.setLeft(new BSTNode<Movie>(movie));
        return true;
      }
      return addMovieHelper(node.getLeft(), movie);
    } else {
      // go right
      if (node.getRight() == null) {
        node.setRight(new BSTNode<Movie>(movie));
        return true;
      }
      return addMovieHelper(node.getRight(), movie);
    }
  }

  // //////////////////// NEXT ////////////////////

  /**
     * PROVIDED:
     * Finds the successor of the given movie in the BST.
     *
     * The successor is defined as the "smallest" Movie in the database that is
     * "larger" than the provided movie, based on the Movie.compareTo() method.
     * If the tree is empty or if no successor movie exists, returns null.
     *
     * @param movie the movie whose successor value we are searching for
     * @return the successor movie, or null if the tree is empty or if no successor movie exists
     */
  public Movie next(Movie movie) {
    if (root == null) {
      return null;
    }
    return nextHelper(root, movie);
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Recursive helper to find the successor of a movie within a given subtree.
  *
  * It searches for the movie with the "smallest" value (defined by rating, then title)
  * that is still strictly larger than the given movie, limiting the
  * search to the subtree rooted at the given node. Returns null if no such movie
  * exists in the subtree.
  *
  * @param node the root of the relevant subtree
  * @param movie the movie whose successor we are searching for
  * @return the next larger movie in the database, or null if no such movie exists
  * in the subtree
  */
  protected static Movie nextHelper(BSTNode<Movie> node, Movie movie) {
    // null case
    if (node == null || node.getData() == null) {
      return null;
    }

    int cmpTo = movie.compareTo(node.getData());
    if (cmpTo < 0) {
      Movie left = nextHelper(node.getLeft(), movie);
      return (left != null) ? left : node.getData();
    } else {
      return nextHelper(node.getRight(), movie);
    }
  }

  // //////////////////// REMOVE ////////////////////

  /**
  * PROVIDED:
  * Removes the given Movie from this MovieDatabase.
  *
  * This method handles the case where the tree is empty, and otherwise uses the helper method to
  * recursively remove nodes from the tree.
  * @param movie the movie to remove from the tree
  * @return true if the movie was successfully removed, false otherwise
  */
  public boolean removeMovie(Movie movie) {
    // remove from an empty tree
    if (root == null) {
      return false;
    }
    
    try {
      root = removeMovieHelper(root, movie);
      size--;
      return true;
    } catch (NoSuchElementException e) {
      // the movie was not found in this tree
      return false;
    }
  }

  /**
  * THIS METHOD MUST BE IMPLEMENTED _RECURSIVELY_
  *
  * Removes a movie from the BST rooted at the given node and returns the new root of the subtree
  * (which may or may not be the same as the old root). When you have a choice of replacements for
  * a removed node, this method should use the NEXT movie - as there is a helper method to find
  * that value.
  * @param node the current root node of the subtree
  * @param movie the movie to remove from the tree
  * @return the root node of this subtree after the movie has been removed (may be the same as the
  * old root of this subtree)
  * @throws NoSuchElementException if the movie is not found in the tree
  */
  protected static BSTNode<Movie> removeMovieHelper(BSTNode<Movie> node, Movie movie) {
    if (node == null) {
      throw new NoSuchElementException("movie not found in tree");
    }
    int cmpTo = movie.compareTo(node.getData());

    if (cmpTo < 0) {
      node.setLeft(removeMovieHelper(node.getLeft(), movie));
    } else if (cmpTo > 0) {
      node.setRight(removeMovieHelper(node.getRight(), movie));
    } else {
      if (node.getLeft() == null && node.getRight() == null) {
        // case 1: movie is a leaf node
        return null;
      } else if (node.getLeft() == null) {
        // case 2: only right child
        return node.getRight();
      } else if (node.getRight() == null) {
        // case 2: only left child
        return node.getLeft();
      } else {
        // case 3: node has two children
        Movie successor = nextHelper(node, node.getData());
        node.setRight(removeMovieHelper(node.getRight(), successor));
        return new BSTNode<Movie>(successor, node.getLeft(), node.getRight());
      }
    }
    return node;
  }

  // //////////////////// FILTER BY GENRE ////////////////////

  /**
  * Returns a list of all Movies in the database that match the given genre. You must 
  * use MovieIterator to traverse the BST and filter movies based on their genre.
  * @param genre the genre to filter by
  * @return a list of all Movies in the database that match the given genre
  */
  public ArrayList<Movie> filterByGenre(String genre) {
    ArrayList<Movie> matches = new ArrayList<>();
    for (Movie movie : this) {
      if (movie.getGenre().equals(genre)) {
        matches.add(movie);
      }
    }
    return matches;
  }

  // //////////////////// STRINGS (PROVIDED) ////////////////////

  /**
  * PROVIDED:
  * Creates a tree-formatted version of the current state of the database
  * @return a tree-formatted string representation of this database
  */
  public String prettyPrint() {
    return prettyPrintHelper("", root, false);
  }

  /**
  * PROVIDED:
  * Recursive helper method for the prettyPrint() method
  */
  private String prettyPrintHelper(String prefix, BSTNode<Movie> node, boolean isLeft) {
    if (node == null) {
      return "";
    }
    String str = prefix + (isLeft ? "├──" : "└──") + node.getData().toString() + "\n";
    str += prettyPrintHelper(prefix + (isLeft ? "│   " : "    "), node.getLeft(), true);
    str += prettyPrintHelper(prefix + (isLeft ? "│   " : "    "), node.getRight(), false);
    return str;
  }
}
