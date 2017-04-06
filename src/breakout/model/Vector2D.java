package breakout.model;

import javafx.geometry.Point2D;

/**
 * A utlity class to define the concept of a vector in a standard Cartesian space (x , y)
 *
 */
public class Vector2D {
    /**
     * A constant to create a null vector
     */
    public static final Vector2D ZERO = new Vector2D(0, 0);
    
    private Point2D vector;
    
    /**
     * Constructor to instanciate a vector using x and y components
     * 
     * @param compX the x component
     * @param compY the y component
     */
    public Vector2D (final double compX , final double compY){
        this.vector = new Point2D(compX, compY);
    }
    
    /**
     * Constructor to instanciate a vector using speed and angle
     * 
     * @param speed the magnitude of the vector
     * @param angle the inclinatione between the vector and the x-axis
     */
    public Vector2D (final int speed , final double angle){
        this.vector = new Point2D(speed * Math.cos(Math.toRadians(-angle)), speed * Math.sin(Math.toRadians(-angle)));
    }
    
    /**
     * Set this vector with the given components
     * 
     * @param x the x component
     * @param y the y component
     */
    public void setVector(final double x, final double y) {
        this.vector = new Point2D(x, y);

    }
    
    /**
     * Getter for the magnitude
     * 
     * @return the magnitude of this vector
     */
    public double getMagnitude() {
        double x = this.vector.getX();
        double y = this.vector.getY();
        return Math.sqrt(Math.pow((x), 2) + Math.pow((y), 2));
    }
    
    /**
     * Getter for the x component
     * 
     * @return the x component of this vector
     */
    public double getX(){
        return this.vector.getX();
    }
    
    /**
     * Getter for the Y component
     * 
     * @return the y component of this vector
     */
    public double getY(){
        return this.vector.getY();
    }
    
    /**
     * Set the magnitude of this vector
     * 
     * @param m the new magnitude
     */
    
    public void setMagntude(final double m) {
        this.setVector(m * Math.cos(this.getAngle()), m * Math.sin(this.getAngle()));
    }

    /**
     * Set the angle of the this vector 
     * 
     * @param angle the new angle 
     */
    
    public void setAngle(final double angle){
        this.setVector(this.getMagnitude()* Math.cos(-angle), this.getMagnitude() * Math.sin(-angle));
    }
    
    /**
     * Getter for the angle
     * 
     * @return the angle of the velocity vector
     */
    public double getAngle() {
        return this.vector.getY() != 0 ? Math.atan(this.vector.getX() / this.vector.getY()) : 0;
    }
    

}
