package LogicAndObjects.APIWorkers;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API_Getter {
    private final int statusCode;
    private final HttpHeaders headers;
    private final String body;

    public API_Getter(HttpResponse<String> response) {
        statusCode = response.statusCode();
        headers = response.headers();
        body = response.body();
    }

    public API_Getter() {
        statusCode = -1;
        headers = null;
        body = "ERROR";
    }

    public int getStatusCode() {
        return statusCode;
    }

    public HttpHeaders getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }

    public static API_Getter requestGET(String site, String targetAPI) {
        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(site + targetAPI))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return new API_Getter(response);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            client.shutdown();
        }
        return new API_Getter();
    }

    public String getStatusMessage() {
        switch (statusCode) {
            case 200:
                return statusCode + " OK";
            case 201:
                return statusCode + " OK. Created";
            case 400:
                return statusCode + " Bad request";
            case 401:
                return statusCode + " Unauthorized";
            case 404:
                return statusCode + " Not found";
            case 500:
                return statusCode + " Internal Server Error";
            case -1:
                return statusCode+ " Null Pointer Exception";
            default:
                return statusCode + " Unknown Exception";
        }
    }
}
