package TESTPACKAGE;

import java.io.IOException;
import org.testng.annotations.Test;

import BASEPACKAGE.Baseclass;
import PAGEPACKAGE.Pageclass;

public class Testclass extends Baseclass {

    @Test
    public void testPageMethods() throws IOException, Throwable {

        Pageclass page = new Pageclass(driver);

        page.logoVerification();
        System.out.println("----------------------------------");
        page.titleverification();
        System.out.println("----------------------------------");
        page.Urlverification();
        System.out.println("----------------------------------");
        page.responseCode();
        System.out.println("----------------------------------");
        Thread.sleep(1000);
        page.action();
        System.out.println("----------------------------------");
        page.mouseOvering();
        
        
        

      
       
        
    }
}
