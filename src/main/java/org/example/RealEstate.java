package org.example;

public class RealEstate implements PropertyInterface {
    protected String city;
    protected double price; // price per sqm
    protected int sqm;
    protected double numberOfRooms;
    protected Genre genre;

    public enum Genre {
        FAMILYHOUSE,
        CONDOMINIUM,
        FARM
    }

    // Constructor
    public RealEstate(String city, double price, int sqm, double numberOfRooms, Genre genre) {
        this.city = city;
        this.price = price;
        this.sqm = sqm;
        this.numberOfRooms = numberOfRooms;
        this.genre = genre;
    }

    @Override
    public void makeDiscount(int percent) {
        if (percent > 0 && percent <= 100) {
            this.price = this.price * (1 - percent / 100.0);
        }
    }

    @Override
    public int getTotalPrice() {
        double total = price * sqm;
        switch (city.toLowerCase()) {
            case "budapest":
                total *= 1.30;
                break;
            case "debrecen":
                total *= 1.20;
                break;
            case "nyíregyháza":
                total *= 1.15;
                break;
            default:
                break;
        }
        return (int) Math.round(total);
    }

    @Override
    public double averageSqmPerRoom() {
        if (numberOfRooms == 0) return 0;
        return (double) sqm / numberOfRooms;
    }

    @Override
    public String toString() {
        return "City: " + city +
                ", Price/sqm: " + price +
                ", sqm: " + sqm +
                ", Rooms: " + numberOfRooms +
                ", Genre: " + genre +
                ", Total Price: " + getTotalPrice() +
                ", Avg sqm/room: " + String.format("%.2f", averageSqmPerRoom());
    }
}