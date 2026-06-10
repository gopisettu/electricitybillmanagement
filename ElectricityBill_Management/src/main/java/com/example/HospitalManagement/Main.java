package com.example.HospitalManagement;

import java.util.List;
import java.util.Scanner;

import entity.ElectricityBill;
import service.ElectricityBillService;
import service.ElectricityBillServiceImpl;

public class Main {
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ElectricityBillService service = new ElectricityBillServiceImpl();

    while (true) {

        System.out.println("\nElectricity Bill Management System");
        System.out.println("1. Add Bill");
        System.out.println("2. Update Bill");
        System.out.println("3. Delete Bill");
        System.out.println("4. View All Bills");
        System.out.println("5. Search Bill by Consumer Name");
        System.out.println("6. Filter Bills by Connection Type");
        System.out.println("7. Exit");
        System.out.print("Enter the Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1:

            System.out.print("Enter Consumer Name: ");
            String consumerName = sc.nextLine();

            System.out.print("Enter Meter Number: ");
            String meterNumber = sc.nextLine();

            System.out.print("Enter Connection Type: ");
            String connectionType = sc.nextLine();

            System.out.print("Enter Bill Date: ");
            String billDate = sc.nextLine();

            System.out.print("Enter Units Consumed: ");
            int unitsConsumed = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            System.out.print("Enter Paid Status (true/false): ");
            boolean paid = sc.nextBoolean();
            sc.nextLine();

            ElectricityBill bill = new ElectricityBill(
                    consumerName,
                    meterNumber,
                    connectionType,
                    billDate,
                    unitsConsumed,
                    amount,
                    paid);

            System.out.println(service.addBill(bill));
            break;

        case 2:

            System.out.print("Enter Bill ID to Update: ");
            int updateId = sc.nextInt();
            sc.nextLine();

            ElectricityBill updateBill = service.getBillById(updateId);

            if (updateBill == null) {
                System.out.println("Bill not found!");
                break;
            }

            System.out.print("New Consumer Name: ");
            updateBill.setConsumerName(sc.nextLine());

            System.out.print("New Meter Number: ");
            updateBill.setMeterNumber(sc.nextLine());

            System.out.print("New Connection Type: ");
            updateBill.setConnectionType(sc.nextLine());

            System.out.print("New Bill Date: ");
            updateBill.setBillDate(sc.nextLine());

            System.out.print("New Units Consumed: ");
            updateBill.setUnitsConsumed(sc.nextInt());

            System.out.print("New Amount: ");
            updateBill.setAmount(sc.nextDouble());

            System.out.print("Paid (true/false): ");
            updateBill.setPaid(sc.nextBoolean());
            sc.nextLine();

            System.out.println(service.updateBill(updateBill));
            break;

        case 3:

            System.out.print("Enter Bill ID to Delete: ");
            int deleteId = sc.nextInt();
            sc.nextLine();

            System.out.println(service.deleteBill(deleteId));
            break;

        case 4:

            List<ElectricityBill> bills = service.getAllBills();

            if (bills.isEmpty()) {
                System.out.println("No Bills Found!");
            } else {

                for (ElectricityBill b : bills) {

                    System.out.println("ID: " + b.getBillid());
                    System.out.println("Consumer Name: " + b.getConsumerName());
                    System.out.println("Meter Number: " + b.getMeterNumber());
                    System.out.println("Connection Type: " + b.getConnectionType());
                    System.out.println("Bill Date: " + b.getBillDate());
                    System.out.println("Units Consumed: " + b.getUnitsConsumed());
                    System.out.println("Amount: " + b.getAmount());
                    System.out.println("Paid: " + b.getPaid());
                    System.out.println("--------------------------------");
                }
            }
            break;

        case 5:

            System.out.print("Enter Consumer Name to Search: ");
            String searchName = sc.nextLine();

            List<ElectricityBill> searchBills =
                    service.searchByConsumerName(searchName);

            if (searchBills.isEmpty()) {
                System.out.println("No bills found with consumer name: " + searchName);
            } else {

                for (ElectricityBill b : searchBills) {

                    System.out.println("ID: " + b.getBillid());
                    System.out.println("Consumer Name: " + b.getConsumerName());
                    System.out.println("Meter Number: " + b.getMeterNumber());
                    System.out.println("Connection Type: " + b.getConnectionType());
                    System.out.println("Bill Date: " + b.getBillDate());
                    System.out.println("Units Consumed: " + b.getUnitsConsumed());
                    System.out.println("Amount: " + b.getAmount());
                    System.out.println("Paid: " + b.getPaid());
                    System.out.println("--------------------------------");
                }
            }
            break;

        case 6:

            System.out.print("Enter Connection Type: ");
            String type = sc.nextLine();

            List<ElectricityBill> filteredBills =
                    service.filterByConnectionType(type);

            if (filteredBills.isEmpty()) {
                System.out.println("No bills found for connection type: " + type);
            } else {

                for (ElectricityBill b : filteredBills) {

                    System.out.println("ID: " + b.getBillid());
                    System.out.println("Consumer Name: " + b.getConsumerName());
                    System.out.println("Meter Number: " + b.getMeterNumber());
                    System.out.println("Connection Type: " + b.getConnectionType());
                    System.out.println("Bill Date: " + b.getBillDate());
                    System.out.println("Units Consumed: " + b.getUnitsConsumed());
                    System.out.println("Amount: " + b.getAmount());
                    System.out.println("Paid: " + b.getPaid());
                    System.out.println("--------------------------------");
                }
            }
            break;

        case 7:

            System.out.println("Exiting...");
            sc.close();
            System.exit(0);
            break;

        default:
            System.out.println("Invalid Choice!");
        }
    }
}

}
