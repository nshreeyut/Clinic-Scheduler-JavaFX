package com.example.project3.clinic;

import com.example.project3.util.Date;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProfileTest {

    @Test
    public void compareTo() {
        // Profiles for comparison
        Profile profile1 = new Profile("Alice", "Smith", new Date(1995, 5, 10));
        Profile profile2 = new Profile("Alice", "Smith", new Date(1995, 5, 10));
        Profile profile3 = new Profile("Bob", "Smith", new Date(1993, 6, 15));
        Profile profile4 = new Profile("Charlie", "Smith", new Date(1997, 4, 20));
        Profile profile5 = new Profile("Alice", "Johnson", new Date(1995, 5, 10));
        Profile profile6 = new Profile("Alice", "Smith", new Date(1994, 3, 1));
        Profile profile7 = new Profile("Alice", "Smith", new Date(1996, 7, 20));

        // Test cases where compareTo should return -1
        assertTrue(profile1.compareTo(profile4) < 0); // "Alice" comes before "Charlie"
        assertTrue(profile5.compareTo(profile4) < 0); // "Johnson" comes before "Smith"
        assertTrue(profile6.compareTo(profile1) < 0); // Same name, dob profile6 is earlier

        // Test cases where compareTo should return 1
        assertTrue(profile4.compareTo(profile1) > 0); // "Charlie" comes after "Alice"
        assertTrue(profile4.compareTo(profile5) > 0); // "Smith" comes after "Johnson"
        assertTrue(profile1.compareTo(profile6) > 0); // Same name, dob profile1 is later

        // Test case where compareTo should return 0
        assertEquals(0, profile1.compareTo(profile2)); // all attributes are the same
    }
}
