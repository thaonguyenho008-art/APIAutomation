package common;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class Request {
	HttpResponse<String> httpResponse;

	public Request() {
		httpResponse= null;
	}
	
	public HttpResponse<String> sendGetRequest(String url) {
		HttpResponse<String> httpResponse = null;
		HttpRequest httpRequest = HttpRequest.newBuilder().header("Content-Type", "application/json").GET().uri(URI.create(url)).build();
		try {
			httpResponse = HttpClient.newHttpClient().send(httpRequest, HttpResponse.BodyHandlers.ofString());
			System.out.println("abc"+httpResponse.statusCode());
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("can't send request");
		} 
		return this.httpResponse;

	}
	
	public HttpResponse<String> sendPostRequest(String url, String requestBody) {
		HttpResponse <String> response = null;
		try {
			HttpRequest request = HttpRequest.newBuilder().header("Content-Type", "application/json")
					.POST(HttpRequest.BodyPublishers.ofString(requestBody)).uri(new URI(url)).build();

			response = HttpClient.newHttpClient().send(request, BodyHandlers.ofString());
		} catch (Exception e) {
			System.out.println("Request is invalid");
			e.printStackTrace();
		}
		return this.httpResponse;

	}

}
