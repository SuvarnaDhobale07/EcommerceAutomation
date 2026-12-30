package com.ecommerce.pages.booking;

public class BookingPropertyPage extends BookingPage {

    /** The property name is part of the browser tab title. */
    public boolean isOpenFor(String propertyName) {
        return becomesTrue(d -> d.getCurrentUrl().contains("/hotel/") && d.getTitle().contains(propertyName));
    }
}
