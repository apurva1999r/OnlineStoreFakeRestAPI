package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	
	Properties properties;
	private static final String Config_File_Path = ".\\src\\test\\resources\\config.properties";
	
	
	public ConfigReader() throws FileNotFoundException
	{
		
		properties = new Properties();
		FileInputStream fileinputstream = new FileInputStream(Config_File_Path);
		try {
			properties.load(fileinputstream);
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to Load config File");
		}
		
	}
	
	//To get String type data from config.properties file
	public String getProperty(String key)
	{
		return properties.getProperty(key);
		
	}
	
	
	//To get int type data from config.properties file
	public int getIntProperty(String key)
	{
		return Integer.parseInt(properties.getProperty(key));
		
	}
	
}
