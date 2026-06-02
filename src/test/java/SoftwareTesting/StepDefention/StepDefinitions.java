package SoftwareTesting.StepDefention;

import java.io.IOException;

import org.testng.Assert;

import SoftWareTestingPageObjects.CartPage;
import SoftWareTestingPageObjects.CheckOutPagechek;
import SoftWareTestingPageObjects.ConformationPage;
import SoftWareTestingPageObjects.LandingPage;
import SoftWareTestingPageObjects.productCatlogPage;
import SoftwareTest.Componts.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions extends BaseTest {

    // Background step
	
     public LandingPage landingPage;
     public productCatlogPage productCatlogPage;
     public CartPage CartPage;
     public CheckOutPagechek CheckOutPagechek;
     public ConformationPage ConformationPage;
    @Given("i landed on Ecomars page")
    public void i_landed_on_ecomars_page() throws IOException {
    	landingPage  = lunchApplication();
    }


    @Given("^login with username (.+) and password (.+)$")
    public void login_with_username_and_password(String username, String password) {
     
    	 productCatlogPage = landingPage.loginPage(username, password);
        
    }

    @When("^i add the product (.+) on cart$")
    public void i_add_the_product_on_cart(String product) throws InterruptedException {
    	
    	productCatlogPage.productsItems(product);
		productCatlogPage.addToCart(product);
    	
        }
    

    @When("^check product (.+)submited or not$")
    public void check_product_submited_or_not(String product) {
        CartPage = productCatlogPage.goToCart();
		boolean check = CartPage.chekItemsInCart(product);
		Assert.assertTrue(check);
	      CheckOutPagechek = CartPage.checkOutPage();
		CheckOutPagechek.sendInputs("India", "123654", "rahulshettyacademy");
        
    }

    @Then("check {string} message display on conform page")
    public void check_message_display_on_conform_page(String expectedMessage) throws InterruptedException {
         ConformationPage = CheckOutPagechek.palceOrder();
		String f = ConformationPage.testmessage();
		Thread.sleep(1000);
		Assert.assertTrue(f.equalsIgnoreCase(expectedMessage));
      
    }
}
