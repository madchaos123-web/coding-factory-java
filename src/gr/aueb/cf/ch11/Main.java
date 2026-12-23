package gr.aueb.cf.ch11;

import gr.aueb.cf.ch11.model.Product;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student(); //default constructor
        Student bob = new Student(); //default constructor
        Student charlie = new Student(3, "Charlie", "Brown"); //overloaded constructor

        Teacher carol = new Teacher();
        Teacher jack = new Teacher(1, "Jack", "Smith");

        Product product = new Product(1, "Laptop", 999.99);





    }
}
