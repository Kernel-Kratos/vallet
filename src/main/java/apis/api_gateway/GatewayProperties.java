package apis.api_gateway;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.gateway")
public class GatewayProperties {
    private Map<String, String> routingMap = new HashMap<>();

    public void setRoutingMap(Map<String, String> routingMap) {
        this.routingMap = routingMap;
    }

    public Map<String,String> getHttpHeader() {
        return this.routingMap;
    } 
}


// @ConfigurationProperties is used on the class whose sole purpose is to read and write data from application.properties