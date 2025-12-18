package edu.mce.deepika.mobileshop.services;

import edu.mce.deepika.mobileshop.models.Mobile;
import edu.mce.deepika.mobileshop.repositories.MobileRepository;
import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepository repo;
    private Scanner scan;

    public MobileService() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
    }

    public void readMobiles() {
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n", "Id", "Brand", "Model", "Year", "Price");
        for (Mobile mobile : mobiles) {
            System.out.println(mobile);
        }
    }
    public void createMobile() {
        Mobile mobile = new Mobile();

        System.out.print("Enter Mobile Brand: ");
        mobile.setBrand(scan.nextLine());

        System.out.print("Enter Mobile Model: ");
        mobile.setModel(scan.nextLine());

        System.out.print("Enter Mobile Year Launched: ");
        mobile.setYear_Launched(scan.nextInt());
        scan.nextLine();

        System.out.print("Enter Mobile Price: ");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();

        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");
    }

    public void updateMobile(){
        Mobile mobile = new Mobile();
        System.out.println("enter mobile id to update:");mobile.setId(scan.nextLong()); scan.nextLine();
        System.out.println("enter brand value to update:");mobile.setBrand(scan.nextLine());
        System.out.println("enter model val to update:");mobile.setModel(scan.nextLine());
        System.out.println("enter year launched val:");mobile.setYear_Launched(scan.nextInt());scan.nextLine();
        System.out.println("enter updated price:");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.updateMobile(mobile);
        System.out.println("mobile updated sucessfully");

    }
    public void deleteMobile() {
        Long id;
        System.out.println("Enter Mobile Id to delete:");
        id = scan.nextLong();
        scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile deleted successfully");
    }
    public void readMobile() {

        Long id;
        System.out.println("Enter Mobile Id:");id = scan.nextLong();scan.nextLine();
        Mobile mobile = repo.readMobile(id);
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n", "Id", "Brand", "Model", "Year", "Price");
        System.out.println(mobile);
    }

}

