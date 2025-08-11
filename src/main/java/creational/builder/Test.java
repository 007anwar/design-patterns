package creational.builder;

public class Test {
    public static void main(String[] args) {
        HttpClient getHttpClient = new HttpClient("GET", "http://google.com", null, null, null, null);
        HttpClient build = new HttpClient.
                HttpClientBuilder()
                .body("test")
                .method("post")
                .url("https://test.com")
                .build();
        System.out.println(build);


    }
}
