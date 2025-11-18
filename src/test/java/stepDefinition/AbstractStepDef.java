package stepDefinition;
import Page.LoginPage;
import Util.PropertyLoader;
import org.openqa.selenium.WebDriver;

    public class AbstractStepDef {
        public static WebDriver driver;
        public LoginPage loginPage = new LoginPage(driver);
        public LoginPage loginFunctionality = new LoginPage(driver);
        // HomePage homePage = new HomePage(driver);
        // public AdminPage adminPage = new AdminPage(driver);
        // public AdminPage adminpage = new AutoItPage(driver);
        protected static String chromeDriver = PropertyLoader.loadProperty("chromeDriver");
        protected static String loginPageUrl = PropertyLoader.loadProperty("loginPageUrl");
        public static String excelSheet = PropertyLoader.loadProperty("excelSheet");
        public static String autoItUploadFileSite = PropertyLoader.loadProperty("autoItUploadFileSite");
        public static String restAssuredBaseURL = PropertyLoader.loadProperty("restAssuredBaseURL");
        // public Logger log = LogManager.getLogger();

    }

