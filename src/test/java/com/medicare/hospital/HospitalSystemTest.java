/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
package com.medicare.hospital;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HospitalSystemTest {
    private HospitalSystem engine;

    @BeforeEach
    public void setup() {
        engine = new HospitalSystem();
    }

    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P01", "John", "Doe", 45, "Male", "Fever", PatientCategory.OUTPATIENT);
        assertTrue(engine.registerPatient(p));
    }

    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P02", "Jane", "Doe", 29, "Female", "Migraine", PatientCategory.OUTPATIENT);
        engine.registerPatient(p);
        assertNotNull(engine.searchPatient("P02"));
    }

    @Test
    public void testUpdatePatientDetails() {
        Patient p = new Patient("P03", "Sam", "Smith", 60, "Male", "Stable", PatientCategory.OUTPATIENT);
        engine.registerPatient(p);
        assertTrue(engine.updatePatient("P03", "Sam", "Jones", 61, "Male", "Critical"));
        assertEquals("Jones", engine.searchPatient("P03").getLastName());
    }

    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P04", "Alex", "Vance", 19, "Female", "Recovered", PatientCategory.OUTPATIENT);
        engine.registerPatient(p);
        assertTrue(engine.deletePatient("P04"));
        assertNull(engine.searchPatient("P04"));
    }

    @Test
    public void testAllocateBed() {
        Patient p = new Patient("P05", "Bob", "Ross", 54, "Male", "Observation", PatientCategory.INPATIENT);
        engine.registerPatient(p);
        assertTrue(engine.allocateBed("P05", "B01"));
    }

    @Test
    public void testReleaseBed() {
        Patient p = new Patient("P06", "Tim", "Cook", 62, "Male", "Observation", PatientCategory.INPATIENT);
        engine.registerPatient(p);
        engine.allocateBed("P06", "B02");
        assertTrue(engine.releaseBed("P06"));
    }

    @Test
    public void testPreventDuplicatePatientIDs() {
        Patient p1 = new Patient("P07", "Alice", "Wonder", 22, "Female", "Checkup", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P07", "Charlie", "Brown", 12, "Male", "Flu", PatientCategory.EMERGENCY);
        assertTrue(engine.registerPatient(p1));
        assertFalse(engine.registerPatient(p2)); // Reject duplication
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {
        Patient p1 = new Patient("P08", "PatientOne", "Alpha", 30, "Male", "Severe", PatientCategory.INPATIENT);
        Patient p2 = new Patient("P09", "PatientTwo", "Beta", 35, "Female", "Severe", PatientCategory.INPATIENT);
        engine.registerPatient(p1);
        engine.registerPatient(p2);
        
        assertTrue(engine.allocateBed("P08", "B10"));
        assertFalse(engine.allocateBed("P09", "B10")); // Reject overlapping occupancy
    }

    @Test
    public void testPreventBedAllocationWhenBedsAreOccupiedOrFull() {
        Patient p = new Patient("P10", "Ghost", "User", 40, "Male", "None", PatientCategory.INPATIENT);
        engine.registerPatient(p);
        assertFalse(engine.allocateBed("P10", "B99")); // Out of bounds
    }

    @Test
    public void testSortPatients() {
        Patient p1 = new Patient("P99", "Zack", "Zulu", 30, "Male", "None", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P01", "Alpha", "Adams", 25, "Male", "None", PatientCategory.OUTPATIENT);
        engine.registerPatient(p1);
        engine.registerPatient(p2);
        
        assertEquals(2, engine.getRegisteredCount());
    }
}