package com.getsphericon;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.getsphericon.generated.ApiClient;
import com.getsphericon.generated.models.ApiVersion;
import com.getsphericon.generated.models.UpdateContactInput;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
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
        var change = new UpdateContactInput();
        change.setFirstName(null);

        Sphericon.connect("token", URI.create("https://crm.example.com/api"), chain -> {
            Request request = chain.request();
            var body = new Buffer();
            request.body().writeTo(body);
            sent.addAll(List.of(request.method() + " " + request.url(), request.header("Authorization"),
                    request.header("Sphericon-Version"), body.readUtf8()));
            return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(200).message("OK")
                    .body(ResponseBody.create("{}", MediaType.get("application/json"))).build();
        }).contacts().byContactId("101").patch(change);

        String latest = ApiVersion.values()[ApiVersion.values().length - 1].getValue();
        assertEquals(List.of("PATCH https://crm.example.com/api/contacts/101", "Bearer token", latest, "{\"firstName\":null}"), sent);
    }

    private static String called(ApiClient client) throws Exception {
        return client.me().toGetRequestInformation().getUri().toString();
    }
}
