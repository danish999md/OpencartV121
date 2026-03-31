package testCases;

import java.util.Scanner;


import org.testng.annotations.Test;

import pageObjects.HomePage;

public class SerchTxt_use extends BaseClass {

	@Test(groups={"regression", "master"})
    public void SearchBar_tx() {
	
	logger.info("**** Starting Dynamic Search Bar Test ****");
    
    // 1. Create Scanner to read from Console
    Scanner sc = new Scanner(System.in);
    System.out.println("PLEASE ENTER PRODUCT NAME IN CONSOLE:");
    
    // 2. Capture the input
    String productName = sc.nextLine(); 
    logger.info("User entered product: " + productName);
    
    try {
        HomePage hp = new HomePage(driver);
        
        // 3. Use the captured name in your Page Object method
        logger.info("Entering product name into search bar...");
        hp.clickSearchBar(productName);
        
        logger.info("Clicking on search button...");
        hp.ClickSearchbtn();
        
        
    } catch (Exception e) {
        logger.error("Test Failed: " + e.getMessage());
    } finally {
    	sc.close();
        // It's good practice to close the scanner, but be careful 
        // closing System.in if you have multiple tests running.
    }
    
    logger.info("**** Search Bar Test Finished ****");
}
	
}
