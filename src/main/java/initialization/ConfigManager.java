package initialization;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager 
{
	private static Properties properties;
	private static final String CONFIG_FILE = "src\\main\\resources\\config.properties";
	
	static {
		properties = new Properties();
		try {
			FileInputStream input = new FileInputStream(CONFIG_FILE);
			properties.load(input);
			input.close();
		} catch(Exception e)
		{
			throw new RuntimeException("Filed to read config properties file " + CONFIG_FILE, e);
		}
	}
//	public static void main(String[] args)
//	{
//		System.out.println(ConfigManager.getProperty("timeout"));
//	}
	public static String getProperty(String key)
	{
		return properties.getProperty(key);
	}
	public static String getBaseUrl(String baseUrl)
	{
		return properties.getProperty(baseUrl);
	}
	public static String getbrowser(String browser)
	{
		return properties.getProperty(browser);
	}
	public static String getTimeout(String timeout)
	{
		return properties.getProperty(timeout);
	}
	public static String geTimeUnit(String timeunit)
	{
		return properties.getProperty(timeunit);
	}
	public static String getImplicitwait(String implicitwait)
	{
		return properties.getProperty(implicitwait);
	}
	public static String getExplicitwait(String explicitwait)
	{
		return properties.getProperty(explicitwait);
	}
}
