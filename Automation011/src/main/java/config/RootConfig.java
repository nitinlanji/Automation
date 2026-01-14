package config;

import java.util.Map;

public class RootConfig {
	
	private String defaultEnv;
	private Map<String,EnviromentConfig> enviroment;
	
	public String getDefaultEnv() {
		return defaultEnv;
	}
	
	public Map<String,EnviromentConfig> getEnviroment (){
		return enviroment;
	}
}
