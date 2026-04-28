package mdb;

import java.util.Scanner;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.FindIterable;

import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.*;
import static com.mongodb.client.model.Sorts.*;

import org.bson.Document;

public class MongoConnection {

    public static void main(String[] args) {

        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase database = mongoClient.getDatabase("productDB");
        MongoCollection<Document> collection = database.getCollection("products");

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- MongoDB Operations -----");
            System.out.println("1. Show All Products");
            System.out.println("2. Products with price > 500");
            System.out.println("3. Count Products");
            System.out.println("4. Sort by Price");
            System.out.println("5. Update Product Price");
            System.out.println("6. Maximum Price");
            System.out.println("7. Average Price");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("\nAll Products:");
                for (Document doc : collection.find()) {
                    System.out.println(doc.toJson());
                }
                break;

            case 2:
                System.out.println("\nProducts with price > 500:");
                for (Document doc : collection.find(gt("product_price", 500))) {
                    System.out.println(doc.toJson());
                }
                break;

            case 3:
                long count = collection.countDocuments();
                System.out.println("Total products: " + count);
                break;

            case 4:
                System.out.println("\nSorted by price:");
                FindIterable<Document> sorted = collection.find().sort(ascending("product_price"));
                for (Document doc : sorted) {
                    System.out.println(doc.toJson());
                }
                break;

            case 5:
                collection.updateOne(
                        eq("product_name", "Licensed Steel Car"),
                        set("product_price", 800)
                );
                System.out.println("Product price updated!");
                break;

            case 6:
                collection.aggregate(
                        java.util.Arrays.asList(
                                new Document("$group",
                                        new Document("_id", null)
                                                .append("maxPrice", new Document("$max", "$product_price")))
                        )
                ).forEach(doc -> System.out.println(doc.toJson()));
                break;

            case 7:
                collection.aggregate(
                        java.util.Arrays.asList(
                                new Document("$group",
                                        new Document("_id", null)
                                                .append("avgPrice", new Document("$avg", "$product_price")))
                        )
                ).forEach(doc -> System.out.println(doc.toJson()));
                break;

            }

        } while (choice != 0);

        sc.close();
        mongoClient.close();
    }
}