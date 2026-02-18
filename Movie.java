/*
 * Author: Amanda Chen
 * Email: amchen5@wisc.edu
 * Course: CS300, Fall 2025
 * Assignment: 12 Program: Movie Database
 * Citations:
 * - CS 300 Style Guide
 */

/**
 * This class models a simple Movie object for storage in the database.
 */
public class Movie implements Comparable<Movie> {
  /** The title of the movie */
  private String title;
    
  /** The genre of the movie */
  private String genre;
    
  /** The rating of the movie */
  private float rating;

  /**
   * Creates a new Movie with the given data
   * @param title The title of the movie
   * @param genre The genre of the movie
   * @param rating The rating of the movie
   */
  public Movie(String title, String genre, float rating) {
    if (title == null || genre == null || rating < 0 || rating > 10) {
      throw new IllegalArgumentException("Invalid movie data");
    }
    this.title = title;
    this.genre = genre;
    this.rating = rating;
  }

  /**
   * Gets the title of the movie
   * @return The title of the movie
   */
  public String getTitle() {
    return title;
  }

  /**
   * Gets the genre of the movie
   * @return The genre of the movie
   */
  public String getGenre() {
    return genre;
  }
    
  /**
   * Gets the rating of the movie
   * @return The rating of the movie
   */
  public float getRating() {
    return rating;
  }

  /**
   * TODO: Implement this method
   * Compares this movie to another movie
   * - if the ratings are different, then the greater score is considered "larger"
   * - if titles are different, then the alphabetically greater title is considered "larger"
   * - otherwise, the movies are considered equal
   * @param other The other movie to compare to
   * @return negative, 0, or positive as this movie is less than, equal to, or greater than other
   */
  @Override
  public int compareTo(Movie other) {
    if (this.rating == other.getRating()) {
      if (this.title.equals(other.getTitle())) {
        return 0;
      }
      if (this.title.compareTo(other.getTitle()) > 0) {
        return 1;
      }
      return -1; 
    } else if (this.rating > other.getRating()) {
      return 1;
    }
    return -1;
  }

  /**
   * Checks if this movie is equal to another object
   * @param other The other object to compare to
   * @return True if other is a Movie with the same title, year, director, genre, and rating
   */
  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (other == null || getClass() != other.getClass()) {
      return false;
    }
    Movie movie = (Movie) other;
    return this.title.equals(movie.title) && 
        this.genre.equals(movie.genre) && 
        this.rating == movie.rating;
  }

  /**
   * Provides a String representation of this movie as  [title] ([genre]): [rating]
   * @return a String representation of this movie
   */
  @Override
  public String toString() {
    return this.title + " (" + this.genre + ") : " + Float.toString(this.rating);
  }
}
