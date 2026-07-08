package apis.api_gateway;

import java.util.HashMap;
import java.util.Map;

public class ExtractedRequest {
    private String method;
    private String uri;
    private Map<String, String> headers = new HashMap<>() ; 

    public ExtractedRequest (String method, String uri, Map<String, String> headers) {
        this.method = method;
        this.uri = uri;
        this.headers = headers;
    }

}
