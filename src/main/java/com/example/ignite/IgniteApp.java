package com.example.ignite;

import org.apache.ignite.client.IgniteClient;
import org.apache.ignite.sql.ResultSet;
import org.apache.ignite.sql.SqlRow;

import java.util.Random;

public class IgniteApp {

    public static void main(String[] args) {
        System.out.println("Ignite Thin Client'a baglaniliyor...");
        
        // 1. Thin Client baglantisi kurulacak
        try (IgniteClient client = IgniteClient.builder().addresses("127.0.0.1:10800").build()) {
            
            // 2. Tablo olustur
            client.sql().execute(null, 
                "CREATE TABLE IF NOT EXISTS Subscriber (" +
                "customerId VARCHAR PRIMARY KEY, " +
                "dataUsage DOUBLE, " +
                "smsUsage INT, " +
                "callUsage INT)");

            // 3. Tabloyu temizle
            client.sql().execute(null, "DELETE FROM Subscriber");

            // 4. 5 adet dummy abone ekle (INSERT)
            for (int i = 1; i <= 5; i++) {
                client.sql().execute(null, 
                    "INSERT INTO Subscriber (customerId, dataUsage, smsUsage, callUsage) VALUES (?, ?, ?, ?)",
                    "CUST-" + i, 0.0, 0, 0);
            }
            System.out.println("5 abone tabloya eklendi.");

            // 5. Rastgele kullanim degerleriyle guncelle (UPDATE)
            Random random = new Random();
            for (int i = 1; i <= 5; i++) {
                double newData = random.nextDouble() * 500;
                int newSms = random.nextInt(50);
                int newCall = random.nextInt(120);
                
                client.sql().execute(null, 
                    "UPDATE Subscriber SET dataUsage = dataUsage + ?, smsUsage = smsUsage + ?, callUsage = callUsage + ? WHERE customerId = ?",
                    newData, newSms, newCall, "CUST-" + i);
            }
            System.out.println("Kullanim degerleri SQL UPDATE ile guncellendi.");

            // 6. Son durumu cek ve konsola yazdir (SELECT)
            System.out.println("\n--- Final Subscriber Durumu ---");
            try (ResultSet<SqlRow> rs = client.sql().execute(null, "SELECT * FROM Subscriber")) {
                while (rs.hasNext()) {
                    SqlRow row = rs.next();
                    Subscriber s = new Subscriber(
                        row.stringValue("customerId"),
                        row.doubleValue("dataUsage"),
                        row.intValue("smsUsage"),
                        row.intValue("callUsage")
                    );
                    System.out.println(s);
                }
            }
            
            // 7. Istemci try-with-resources blogu bitiminde otomatik kapanacak.
        } catch (Exception e) {
            System.err.println("Ignite baglantisinda hata: " + e.getMessage());
        }
    }
}
