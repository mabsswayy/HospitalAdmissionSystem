/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospital;

import java.util.*;

/**
 * Controller core handling bed allocations via 2D multi-dimensional arrays.
 */
public class HospitalSystem {
    private final Map<String, Patient> registry = new HashMap<>();
    private final int ROWS = 4;
    private final int COLS = 5;
    private final String[][] bedMatrix = new String[ROWS][COLS];

    public HospitalSystem() {
        resetBedMatrix();
    }

    private void resetBedMatrix() {
        int labelId = 1;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                bedMatrix[r][c] = String.format("B%02d", labelId++);
            }
        }
    }

    public boolean registerPatient(Patient target) {
        if (registry.containsKey(target.getPatientId())) {
            return false;
        }
        registry.put(target.getPatientId(), target);
        return true;
    }

    public Patient searchPatient(String patientId) {
        return registry.get(patientId);
    }

    public boolean updatePatient(String id, String fn, String ln, int age, String gen, String cond) {
        Patient target = registry.get(id);
        if (target == null) return false;
        target.setFirstName(fn);
        target.setLastName(ln);
        target.setAge(age);
        target.setGender(gen);
        target.setMedicalCondition(cond);
        return true;
    }

    public boolean deletePatient(String id) {
        if (!registry.containsKey(id)) return false;
        releaseBed(id);
        registry.remove(id);
        return true;
    }

    public boolean allocateBed(String patientId, String targetBedCode) {
        Patient target = registry.get(patientId);
        if (target == null || target.getCategory() != PatientCategory.INPATIENT) {
            return false;
        }
        
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (bedMatrix[r][c].equalsIgnoreCase(targetBedCode)) {
                    Inpatient detailedPatient = new Inpatient(target.getPatientId(), target.getFirstName(), 
                        target.getLastName(), target.getAge(), target.getGender(), target.getMedicalCondition(), 
                        "Ward A", targetBedCode.toUpperCase());
                    
                    registry.put(patientId, detailedPatient);
                    bedMatrix[r][c] = "[" + patientId + "]";
                    return true;
                }
            }
        }
        return false;
    }

    public boolean releaseBed(String patientId) {
        boolean matchFound = false;
        String cellToken = "[" + patientId + "]";
        int baseCounter = 1;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (bedMatrix[r][c].equals(cellToken)) {
                    bedMatrix[r][c] = String.format("B%02d", baseCounter);
                    matchFound = true;
                }
                baseCounter++;
            }
        }

        if (matchFound) {
            Patient target = registry.get(patientId);
            if (target instanceof Inpatient) {
                Patient standardOutpatient = new Patient(target.getPatientId(), target.getFirstName(), 
                    target.getLastName(), target.getAge(), target.getGender(), target.getMedicalCondition(), 
                    PatientCategory.OUTPATIENT);
                registry.put(patientId, standardOutpatient);
            }
        }
        return matchFound;
    }

    public void displayWardLayout() {
        System.out.println("\n--- 🏥 CURRENT WARD MAP LAYOUT ---");
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.printf("%-12s", bedMatrix[r][c]);
            }
            System.out.println();
        }
    }

    public void displaySpecificBeds(boolean showOccupied) {
        System.out.println(showOccupied ? "\n--- OCCUPIED BEDS ---" : "\n--- AVAILABLE BEDS ---");
        boolean elementsExist = false;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                boolean isOccupied = bedMatrix[r][c].startsWith("[");
                if (showOccupied == isOccupied) {
                    System.out.print(bedMatrix[r][c] + " ");
                    elementsExist = true;
                }
            }
        }
        if (!elementsExist) System.out.print("[None]");
        System.out.println();
    }

    public int getRegisteredCount() { return registry.size(); }

    public int getOccupiedCount() {
        int total = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (bedMatrix[r][c].startsWith("[")) total++;
            }
        }
        return total;
    }

    public double getOccupancyRate() {
        return ((double) getOccupiedCount() / (ROWS * COLS)) * 100.0;
    }

    public void displaySortedRecords(int sortOption) {
        List<Patient> collection = new ArrayList<>(registry.values());
        if (sortOption == 1) {
            collection.sort(Comparator.comparing(Patient::getLastName));
        } else {
            collection.sort(Comparator.comparing(Patient::getPatientId));
        }
        for (Patient p : collection) {
            p.displayDetails();
        }
    }
}
