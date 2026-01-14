package config;

import java.io.InputStream;
import java.util.Map;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigReader {
	
	public static RootConfig config;
	
	static {
		
		try {
		ObjectMapper mapper = new ObjectMapper ();
		InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream("envConfig.json");
		config =mapper.readValue(stream, RootConfig.class);
	}
		catch(Exception e)
		{
			System.out.println("Failed to read json");
			e.printStackTrace();
		}
		
	}
	
	public static EnviromentConfig getActiveEniroment() {
		
		String runtime = System.getProperty("env");
		
		String selectEnv = (runtime != null) ? runtime : config.getDefaultEnv();
		
		System.out.println("Select enviroment is : " + selectEnv);
		Map<String,EnviromentConfig> envs = config.getEnviroment();
		return envs.get(selectEnv);
		
	}
}