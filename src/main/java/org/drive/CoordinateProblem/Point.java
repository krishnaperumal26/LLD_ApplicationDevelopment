package org.drive.CoordinateProblem

import java.util.*;


class Point {
    int x, y;
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public boolean equals(Object obj) {
        //check for same object reference
        if (this == obj) return true;
        //check for null and class type 
        if (obj == null || getClass() != obj.getClass()) return false;
        //cast to Point and compare coordinates
        Point point = (Point) obj;
        return x == point.x && y == point.y;
    }
    
    @Override
    //Generates a unique integer value for each unique point
    public int hashCode() {
        return Objects.hash(x, y);
    }
    
    @Override
    //override toString method to return string representation of point
    public String toString() {
        return "(" + x + " " + y + ")";
    }
}
