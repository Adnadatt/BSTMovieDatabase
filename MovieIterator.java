/*
 * Author: Amanda Chen
 * Email: amchen5@wisc.edu
 * Course: CS300, Fall 2025
 * Assignment: 12 Program: Movie Database
 * Citations:
 * - CS 300 Style Guide
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class iterates through all the movies in a database, in increasing order of rating
 */
public class MovieIterator implements Iterator<Movie> {
  /** Movie database on which to iterate */
  private MovieDatabase movieDatabase;
  
  /** Next movie */
  private Movie nextMovie;

  /**
  * Constructs the iterator on the given database. Initializes nextMovie 
  * to the movie having the minimum rating.
  * @param movieDatabase MovieDatabase object on which to iterate
  */
  public MovieIterator(MovieDatabase movieDatabase) {
    this.movieDatabase = movieDatabase;
    this.nextMovie = movieDatabase.getMinRating();
  }
  
  /**
   * returns whether there is a next movie
   * @return true if there's a next movie, false if the next movie is null
   */
  public boolean hasNext() { 
    return nextMovie != null;
  }

  /**
   * returns the next movie
   * @return the next movie
   * @throws NoSuchElementException if there isn't a next element
   */
  public Movie next() { 
    if (!hasNext()) {
      throw new NoSuchElementException("no next element");
    }
    Movie current = nextMovie;
    nextMovie = movieDatabase.next(nextMovie);
    return current;
  }
}
