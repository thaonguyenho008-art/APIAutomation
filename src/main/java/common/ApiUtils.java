package common;

import java.net.http.HttpResponse;

public class ApiUtils {
	Request request = new Request();

	public HttpResponse<String> sendRequest(String url, String requestBody, String method) {
		HttpResponse<String> response = null;
		if (method.equals(HttpMethod.POST.toString())) {
			response = request.sendPostRequest(url, requestBody);
		} else if (method.equals(HttpMethod.GET.toString())) {
			response = request.sendGetRequest(url);
//		} else if (method.equals("PUT")) {
//			response= request.sendPutRequest(url, requestBody);
//		} else if (method.equals("DELETE")) {
//			response= request.sendDeleteRequest(url);
		}
		return response;
	}

}
