package edu.mce.nandhini.mobileshop.services;

import edu.mce.nandhini.mobileshop.models.Mobile;
import edu.mce.nandhini.mobileshop.repositories.MobileRepository;
import edu.mce.nandhini.mobileshop.utils.BrandFilter;
import edu.mce.nandhini.mobileshop.utils.PriceFilter;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }

    public void showAllMobiles(){
        for(int index = 0; index < mobiles.size();index++){
            System.out.println(mobiles.get(index));
        }
    }
    public void filterMobilsByBrand(){
        String brand;
        System.out.println("Enter Brand to Filter:");
        brand = scan.nextLine();
        mobiles.removeIf(new BrandFilter(brand));
    }
    public void filterMobilesByPrice(){
        Double price;
        System.out.println("Enter Brand Name to Filter:");
        price = scan.nextDouble();
        mobiles.removeIf(new PriceFilter(price));
    }
}
