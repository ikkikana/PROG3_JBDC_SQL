package school.hei;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever dr = new DataRetriever();
        System.out.println("Toutes les catégories :");
        List<Category> categories = dr.getAllCategories();
        for (Category c : categories) {
            System.out.println(c.getId() + " - " + c.getName());
        }


        System.out.println("\nProduits page 1, size 10 :");
        List<Product> productsPage1Size10 = dr.getProductList(1, 10);
        for (Product p : productsPage1Size10) {
            System.out.println(p.getId() + " - " + p.getName());
        }

        System.out.println("\nProduits page 1, size 5 :");
        List<Product> productsPage1Size5 = dr.getProductList(1, 5);
        for (Product p : productsPage1Size5) {
            System.out.println(p.getId() + " - " + p.getName());
        }

        System.out.println("\nProduits page 1, size 3 :");
        List<Product> productsPage1Size3 = dr.getProductList(1, 3);
        for (Product p : productsPage1Size3) {
            System.out.println(p.getId() + " - " + p.getName());
        }

        System.out.println("\nProduits page 2, size 2 :");
        List<Product> productsPage2Size2 = dr.getProductList(2, 2);
        for (Product p : productsPage2Size2) {
            System.out.println(p.getId() + " - " + p.getName());
        }


        System.out.println("\n=== getProductsByCriteria (tests simples) ===");

        List<Product> test1 = dr.getProductsByCriteria("Dell", null, null, null);
        for (Product p : test1) System.out.println(p.getId() + " - " + p.getName());

        List<Product> test2 = dr.getProductsByCriteria(null, "info", null, null);
        for (Product p : test2) System.out.println(p.getId() + " - " + p.getName());


        List<Product> test3 = dr.getProductsByCriteria("iphone", "mobile", null, null);
        for (Product p : test3) System.out.println(p.getId() + " - " + p.getName());


        Instant min4 = LocalDate.parse("2024-02-01").atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant max4 = LocalDate.parse("2024-03-01").atStartOfDay(ZoneId.systemDefault()).toInstant();
        List<Product> test4 = dr.getProductsByCriteria(null, null, min4, max4);
        for (Product p : test4) System.out.println(p.getId() + " - " + p.getName());


        List<Product> test5 = dr.getProductsByCriteria("Samsung", "bureau", null, null);
        for (Product p : test5) System.out.println(p.getId() + " - " + p.getName());


        List<Product> test6 = dr.getProductsByCriteria("Sony", "informatique", null, null);
        for (Product p : test6) System.out.println(p.getId() + " - " + p.getName());

        Instant min7 = LocalDate.parse("2024-01-01").atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant max7 = LocalDate.parse("2024-12-01").atStartOfDay(ZoneId.systemDefault()).toInstant();
        List<Product> test7 = dr.getProductsByCriteria(null, "audio", min7, max7);
        for (Product p : test7) System.out.println(p.getId() + " - " + p.getName());


        List<Product> test8 = dr.getProductsByCriteria(null, null, null, null);
        for (Product p : test8) System.out.println(p.getId() + " - " + p.getName());


        System.out.println("\n=== getProductsByCriteria avec pagination ===");


        List<Product> page1Size10 = dr.getProductsByCriteria(null, null, null, null, 1, 10);
        for (Product p : page1Size10) System.out.println(p.getId() + " - " + p.getName());


        List<Product> page1Size5 = dr.getProductsByCriteria("Dell", null, null, null, 1, 5);
        for (Product p : page1Size5) System.out.println(p.getId() + " - " + p.getName());

        
        List<Product> page1Size10Filtered = dr.getProductsByCriteria(null, "informatique", null, null, 1, 10);
        for (Product p : page1Size10Filtered) System.out.println(p.getId() + " - " + p.getName());
    }
}
