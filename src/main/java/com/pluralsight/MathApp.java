package com.pluralsight;

import java.nio.file.ClosedWatchServiceException;

public class MathApp {
    public static void main(String[] args) {
        double bobSalary = 57000.32;
        double garySalary = 63000.21;
        double highestSalary;
        highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary here is "+highestSalary);

        double carPrice = 22749.99;
        double truckPrice = 52899.99;
        double smallestVehiclePrice;
        smallestVehiclePrice = Math.min(carPrice, truckPrice);
        System.out.println("The lowest vehicle price is "+ smallestVehiclePrice);

        double radiusCircle = 7.25;
        double area = Math.PI * Math.pow(radiusCircle, 2);
        System.out.println("The area of the circle given the radius is "+area);

        double squareRootTestNumber = 5.0;
        double squareRootTestAnswer = Math.sqrt(squareRootTestNumber);
        System.out.println("The square root of "+squareRootTestNumber+" is "+squareRootTestAnswer);

        double pointX1 = 5.0;
        double pointY1 = 10.0;
        double pointX2 = 85.0;
        double pointY2 = 50.0;
        double changeInX = pointX2 - pointX1;
        double changeInY = pointY2 - pointY2;
        double distance = Math.hypot(changeInX, changeInY);

        double absoluteValueTestNumber = -3.8;
        double absoluteValueTestAnswer = Math.abs(absoluteValueTestNumber);

        double firstNumber = 0.0;
        double secondNumber = 1.0;
        //int randomNumberBetweenFirstAndSecond = Math.random(firstNumber, secondNumber);

    }
}
