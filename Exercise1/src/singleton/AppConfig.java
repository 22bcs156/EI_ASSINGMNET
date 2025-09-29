package singleton;
public class AppConfig {
    private static AppConfig instance = null;
    private String mode = "Development";
    private AppConfig() {}
    public static AppConfig getInstance() {
        if(instance==null) instance = new AppConfig();
        return instance;
    }
    public String getMode(){ return mode; }
    public void setMode(String m){ mode=m; }
}
