package com.example.test3;

import java.util.List;

public class App {

    public static void main(String[] args) throws Exception {

        FedresursService service = new FedresursService();

        List<Company> companies =
                service.loadCompanies(1000, 45); // Москва

        ExcelWriter.write(
                companies,
                "C:/Users/sseit/Documents/Develop/14.08.2025/fedresurs.xlsx"
        );

        System.out.println("✅ Excel создан, записей: " + companies.size());
    }
}

