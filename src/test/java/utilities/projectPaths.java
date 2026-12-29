package utilities;

import java.nio.file.Paths;

public class projectPaths {
	
	// Base project directory (relative to where you run mvn test)
    public static final  String BASE_DIR = System.getProperty("user.dir");
    /*static {
    System.out.println("Base Directory: " + BASE_DIR);
    }*/
    
    // Config properties 
    public static final String CONFIG_PATH = Paths.get(BASE_DIR, "src", "test", "resources", "config.properties").toString();

    // Reports
    public static final String REPORTS_PATH = Paths.get(BASE_DIR, "reports").toString();
    
    // Logs
    public static final String LOGS_PATH = Paths.get(BASE_DIR, "logs").toString();

    // Models
    public static final String MODELS_PATH = Paths.get(BASE_DIR, "models","Flights").toString();
    
    // Screenshots
    public static final String SCREENSHOTS_PATH = Paths.get(BASE_DIR, "screenshots").toString();

}
