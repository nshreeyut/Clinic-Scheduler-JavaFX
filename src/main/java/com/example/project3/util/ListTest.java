package com.example.project3.util;

import org.junit.Test;
import static org.junit.Assert.*;

import persons.Technician;
import persons.Provider;
import main.Profile;
import persons.Doctor;
import main.Specialty;

public class ListTest {

    @Test
    public void add() {
        List<Provider> providerList = new List<>();

        // Create necessary objects for Doctor
        Profile profileDoctor = new Profile("John", "Doe", new Date(1990, 4, 15));
        Location locationDoctor = Location.EDISON;
        Specialty specialty = Specialty.FAMILY;
        String npi = "1234567890";
        Doctor doctor = new Doctor(profileDoctor, locationDoctor, specialty, npi);

        // Create necessary objects for Technician
        Profile profileTechnician = new Profile("Jane", "Smith", new Date(1985, 8, 23));
        Location locationTechnician = Location.PISCATAWAY;
        int ratePerVisit = 75;
        Technician technician = new Technician(profileTechnician, locationTechnician, ratePerVisit);

        // Test adding a Doctor
        providerList.add(doctor);
        assertEquals(1, providerList.size());
        assertTrue(providerList.contains(doctor));

        // Test adding a Technician
        providerList.add(technician);
        assertEquals(2, providerList.size());
        assertTrue(providerList.contains(technician));
    }

    @Test
    public void remove() {
        List<Provider> providerList = new List<>();

        // Create necessary objects for Doctor
        Profile profileDoctor = new Profile("John", "Doe", new Date(1990, 4, 15)); // Date(year, month, day)
        Location locationDoctor = Location.EDISON;
        Specialty specialty = Specialty.FAMILY;
        String npi = "1234567890";
        Doctor doctor = new Doctor(profileDoctor, locationDoctor, specialty, npi);

        // Create necessary objects for Technician
        Profile profileTechnician = new Profile("Jane", "Smith", new Date(1985, 8, 23)); // Date(year, month, day)
        Location locationTechnician = Location.PISCATAWAY;
        int ratePerVisit = 75;
        Technician technician = new Technician(profileTechnician, locationTechnician, ratePerVisit);

        // Add elements to the list first
        providerList.add(doctor);
        providerList.add(technician);

        // Test removing a Doctor
        providerList.remove(doctor);
        assertEquals(1, providerList.size());
        assertFalse(providerList.contains(doctor));

        // Test removing a Technician
        providerList.remove(technician);
        assertEquals(0, providerList.size());
        assertFalse(providerList.contains(technician));
    }

    @Test
    public void addRemoveMultiple() {
        List<Provider> providerList = new List<>();

        // Create multiple objects
        Profile profile1 = new Profile("Alice", "Brown", new Date(92, 7, 12)); // Date(year, month, day)
        Profile profile2 = new Profile("Bob", "Green", new Date(80, 2, 25)); // Date(year, month, day)
        Doctor doctor1 = new Doctor(profile1, Location.CLARK, Specialty.ALLERGIST, "2345678901");
        Technician technician1 = new Technician(profile2, Location.BRIDGEWATER, 85);

        // Add multiple elements
        providerList.add(doctor1);
        providerList.add(technician1);
        assertEquals(2, providerList.size());

        // Remove one element and check
        providerList.remove(doctor1);
        assertEquals(1, providerList.size());
        assertFalse(providerList.contains(doctor1));
        assertTrue(providerList.contains(technician1));

        // Remove the other element and check
        providerList.remove(technician1);
        assertEquals(0, providerList.size());
        assertFalse(providerList.contains(technician1));
    }
}
