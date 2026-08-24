/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospital;

import java.util.Scanner;

/**
 * Executable command-line controller interface matching interactive scenario rubrics.
 */
public class HospitalAdmissionSystem {
    public static void main(String[] args) {
        HospitalSystem system = new HospitalSystem();
        Scanner promptReader = new Scanner(System.in);

        while (true) {
            System.out.println("\n========================================");
            System.out.println("  MEDICARE AUTOMATED ADMISSION SYSTEM   ");
            System.out.println("========================================");
            System.out.println("1. Register New Patient Profile");
            System.out.println("2. Search Profile via unique ID");
            System.out.println("3. Update Extant Records");
            System.out.println("4. Delete Patient Profile");
            System.out.println("5. Allocate Empty Bed to Inpatient");
            System.out.println("6. Discharge Patient (Release Bed)");
            System.out.println("7. Display 4x5 Ward Blueprint Map");
            System.out.println("8. Generate Sorted Institutional Reports");
            System.out.println("9. Shutdown Program Terminal");
            System.out.print("Select operational node choice (1-9): ");

            try {
                int selection = Integer.parseInt(promptReader.nextLine());
                switch (selection) {
                    case 1 -> {
                        System.out.print("Assign ID: "); String id = promptReader.nextLine();
                        System.out.print("First Name: "); String fn = promptReader.nextLine();
                        System.out.print("Last Name: "); String ln = promptReader.nextLine();
                        System.out.print("Age: "); int age = Integer.parseInt(promptReader.nextLine());
                        System.out.print("Gender: "); String gn = promptReader.nextLine();
                        System.out.print("Medical Condition: "); String mc = promptReader.nextLine();
                        System.out.println("Category Level: 1=INPATIENT, 2=OUTPATIENT, 3=EMERGENCY");
                        int catSelection = Integer.parseInt(promptReader.nextLine());
                        PatientCategory cat = catSelection == 1 ? PatientCategory.INPATIENT :
                                              (catSelection == 2 ? PatientCategory.OUTPATIENT : PatientCategory.EMERGENCY);
                        
                        if (system.registerPatient(new Patient(id, fn, ln, age, gn, mc, cat))) {
                            System.out.println("✅ Patient entry recorded securely.");
                      
                        } else {
                            System.out.println("❌ Registration aborted: Duplicate Patient ID detected.");
                        }
                    }
                    case 2 -> {
                        System.out.print("Target ID query: ");
                        Patient match = system.searchPatient(promptReader.nextLine());
                        if (match != null) match.displayDetails();
                        else System.out.println("❌ Match tracking footprint not found.");
                    }
                    case 3 -> {
                        System.out.print("Target ID context: "); String uid = promptReader.nextLine();
                        System.out.print("Updated First Name: "); String ufn = promptReader.nextLine();
                        System.out.print("Updated Last Name: "); String uln = promptReader.nextLine();
                        System.out.print("Updated Age: "); int uage = Integer.parseInt(promptReader.nextLine());
                        System.out.print("Updated Gender: "); String ugen = promptReader.nextLine();
                        System.out.print("Updated Condition: "); String umc = promptReader.nextLine();
                        
                        if (system.updatePatient(uid, ufn, uln, uage, ugen, umc)) System.out.println("✅ Patient data refreshed.");
                        else System.out.println("❌ Operation failed: Target profile missing.");
                    }
                    case 4 -> {
                        System.out.print("Target ID context to drop: ");
                        if (system.deletePatient(promptReader.nextLine())) System.out.println("✅ Records permanently dropped.");
                        else System.out.println("❌ Operation failed: Record missing.");
                    }
                    case 5 -> {
                        System.out.print("Target Patient ID: "); String pid = promptReader.nextLine();
                        System.out.print("Target Bed Assignment Token (e.g., B01 to B20): "); String bid = promptReader.nextLine();
                        if (system.allocateBed(pid, bid)) System.out.println("✅ Allocation confirmed.");
                        else System.out.println("❌ Allocation denied: Patient must be an INPATIENT or bed is occupied.");
                    }
                    case 6 -> {
                        System.out.print("Target Patient ID to discharge: ");
                        if (system.releaseBed(promptReader.nextLine())) System.out.println("✅ Bed freed successfully.");
                        else System.out.println("❌ No matching active allocation context.");
                    }
                    case 7 -> system.displayWardLayout();
                    case 8 -> {
                        System.out.println("Report sorting parameters: 1=By Surname, 2=By ID");
                        int sortingParam = Integer.parseInt(promptReader.nextLine());
                        System.out.println("\n📈 --- PERFORMANCE & METRIC SUMMARY ---");
                        System.out.println("Total Patients Registered: " + system.getRegisteredCount());
                        System.out.println("Occupied Beds: " + system.getOccupiedCount() + " / 20");
                        System.out.printf("Ward Occupancy Metric: %.2f%%\n", system.getOccupancyRate());
                        system.displaySpecificBeds(false); // Available beds
                        system.displaySpecificBeds(true);  // Occupied beds
                        System.out.println("\n--- ORDERED PATIENT ROSTER ---");
                        system.displaySortedRecords(sortingParam);
                    }
                    case 9 -> {
                        System.out.println("Shutting down core engine system loop. Program terminated.");
                        return;
                    }
                    default -> System.out.println("❌ System processing constraint failure: Invalid Menu Entry.");
                }
            } catch (Exception ex) {
                System.out.println("❌ Processing breakdown: Non-standard token structure parsed.");
            }
        }
    }
}


