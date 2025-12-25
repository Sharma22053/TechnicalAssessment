package org.technical.assessment.lab3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {

    @Test
    public void getName_ReturnsNameOfCustomer() {
        var c = new Customer("David");
        Assertions.assertEquals(c.getName(), "David");
    }

    @Test
    public void RegularMovie_ReturnsCorrectStatement() {
        var customer2 = new Customer("Sallie");
        var movie1 = new Movie("Gone with the Wind", Movie.REGULAR);
        var rental1 = new Rental(movie1, 3); // 3 day rental
        customer2.addRental(rental1);
        var expected = "Rental Record for Sallie\n" +
                "\tGone with the Wind\t3.50\n" +
                "Amount owed is 3.50\n" +
                "You earned 1 frequent renter points";
        var statement3 = customer2.statement();
        Assertions.assertEquals(expected, statement3);
    }

    @Test
    public void NewReleaseMovie_ReturnsCorrectStatement() {
        var customer2 = new Customer("Sallie");
        var movie1 = new Movie("Star Wars", Movie.NEW_RELEASE);
        var rental1 = new Rental(movie1, 3); // 3 day rental
        customer2.addRental(rental1);
        var expected = "Rental Record for Sallie\n" +
                "\tStar Wars\t9.00\n" +
                "Amount owed is 9.00\n" +
                "You earned 2 frequent renter points";
        var statement = customer2.statement();
        Assertions.assertEquals(expected, statement);
    }

    @Test
    public void ChildrensMovie_ReturnsCorrectStatement() {
        var customer2 = new Customer("Sallie");
        var movie1 = new Movie("Madagascar", Movie.CHILDRENS);
        var rental1 = new Rental(movie1, 3); // 3 day rental
        customer2.addRental(rental1);
        var expected = "Rental Record for Sallie\n" +
                "\tMadagascar\t1.50\n" +
                "Amount owed is 1.50\n" +
                "You earned 1 frequent renter points";
        var statement = customer2.statement();
        Assertions.assertEquals(expected, statement);
    }

    @Test
    public void ManyMovies_ReturnsCorrectStatement() {
        var customer1 = new Customer("David");
        var movie1 = new Movie("Madagascar", Movie.CHILDRENS);
        var rental1 = new Rental(movie1, 6); // 6 day rental
        var movie2 = new Movie("Star Wars", Movie.NEW_RELEASE);
        var rental2 = new Rental(movie2, 2); // 2 day rental
        var movie3 = new Movie("Gone with the Wind", Movie.REGULAR);
        var rental3 = new Rental(movie3, 8); // 8 day rental
        customer1.addRental(rental1);
        customer1.addRental(rental2);
        customer1.addRental(rental3);
        var expected = "Rental Record for David\n" +
                "\tMadagascar\t6.00\n" +
                "\tStar Wars\t6.00\n" +
                "\tGone with the Wind\t11.00\n" +
                "Amount owed is 23.00\n" +
                "You earned 4 frequent renter points";
        var statement = customer1.statement();
        Assertions.assertEquals(expected, statement);
    }

    @Test
    public void AdultMovie_ReturnsCorrectStatement(){
        var customer = new Customer("Chirag");
        var movie = new Movie("Lolita",Movie.ADULT);
        var rental = new Rental(movie, 2);
        customer.addRental(rental);
        var expected = "Rental Record for Chirag\n" +
                "\tLolita\t10.00\n"+
                "Amount owed is 10.00\n"+
                "You earned 1 frequent renter points";
        var statement = customer.statement();
        Assertions.assertEquals(expected,statement);
    }
}
