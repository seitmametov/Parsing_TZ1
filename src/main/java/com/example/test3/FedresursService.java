package com.example.test3;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class FedresursService {

    private static final String URL =
            "https://bankrot.fedresurs.ru/backend/cmpbankrupts" +
                    "?isActiveLegalCase=null&regionId=%d&limit=%d&offset=%d";

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Company> loadCompanies(int max, int regionId) throws Exception {

        List<Company> result = new ArrayList<>();

        int limit = 100;
        int offset = 0;

        while (result.size() < max) {

            String url = String.format(URL, regionId, limit, offset);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/json")
                    .header("Referer", "https://bankrot.fedresurs.ru")
                    .header("User-Agent", "Mozilla/5.0")
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode root = mapper.readTree(response.body());
            JsonNode pageData = root.get("pageData");

            if (pageData == null || !pageData.isArray() || pageData.isEmpty()) {
                break;
            }

            for (JsonNode node : pageData) {
                if (result.size() >= max) break;

                Company c = new Company();
                c.inn = node.path("inn").asText("");
                c.name = node.path("name").asText("");
                c.ogrn = node.path("ogrn").asText("");
                c.address = node.path("address").asText("");
                c.region = node.path("region").asText("");
                c.category = node.path("category").asText("");
                c.status = node.path("status").asText("");

                JsonNode legalCase = node.path("lastLegalCase");
                if (!legalCase.isMissingNode()) {
                    c.caseNumber = legalCase.path("number").asText("");
                    c.arbitrManeger = legalCase.path("arbitrManagerFio").asText("");

                    JsonNode st = legalCase.path("status");
                    c.legalStatus = st.path("description").asText("");
                    c.legalStatusDate = st.path("date").asText("");
                }

                result.add(c);
            }

            offset += limit;
        }

        return result;
    }
}
