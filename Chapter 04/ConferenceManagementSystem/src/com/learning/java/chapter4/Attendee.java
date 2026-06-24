/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Set
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Attendee
 */
package com.learning.java.chapter4;

import java.util.Objects;

public class Attendee {
    private final String name;
    private final String email;

    public Attendee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Attendee other)) return false;
        return Objects.equals(email, other.email);  // Uniqueness based on email
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return name + " <" + email + ">";
    }
}
