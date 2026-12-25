package com.getsphericon;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.getsphericon.generated.ApiClient;
import com.getsphericon.generated.models.ApiVersion;
import com.getsphericon.generated.models.UpdateContactInput;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SphericonTest {
    @Test
    void aClientCallsTheProductionApiUnlessGivenAnAddress() throws Exception {
        assertEquals("https://api.sphericon.app/me", called(Sphericon.connect("token")));
        assertEquals("https://crm.example.com/api/me",
                called(Sphericon.connect("token", URI.create("https://crm.example.com/api/"))));
    }

    @Test
    void aRequestNamesTheTokenAndTheVersionAndClearsAFieldWithNull() throws Exception {
        List<String> sent = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        server.createContext("/", exchange -> {
            var headers = exchange.getRequestHeaders();
            sent.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            sent.add(headers.getFirst("Authorization"));
            sent.add(headers.getFirst("Sphericon-Version"));
            sent.add(new String(exchange.getRequestBody().readAllBytes()));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, 2);
            exchange.getResponseBody().write("{}".getBytes());
            exchange.close();
        });
        server.start();
        var change = new UpdateContactInput();
        change.setFirstName(null);

        try {
            Sphericon.connect("token", URI.create("http://localhost:" + server.getAddress().getPort() + "/api"))
                    .contacts().byContactId("101").patch(change);
        } finally {
            server.stop(0);
        }

        String latest = ApiVersion.values()[ApiVersion.values().length - 1].getValue();
        assertEquals(List.of("PATCH /api/contacts/101", "Bearer token", latest, "{\"firstName\":null}"), sent);
    }

    private static String called(ApiClient client) throws Exception {
        return client.me().toGetRequestInformation().getUri().toString();
    }
}
