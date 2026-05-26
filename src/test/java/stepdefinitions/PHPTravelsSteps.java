package stepdefinitions;

import io.cucumber.java.en.*;
import pages.*;
import utils.ExcelUtil;

import java.util.List;

public class PHPTravelsSteps {

    private HomePage home;
    private PropertyDetailsPage property;
    private HotelListingPage hotelListing;
    private SignInPage signIn;

    private List<String[]> roomData;

    @Given("User launches PHPTravels application")
    public void launch() {
        // Application launch handled by Hooks (@Before)
    }

    @When("User scroll to featured properties")
    public void scroll() {
        home = new HomePage();
        home.scrollToFeatured();
    }

    @And("Display the locations")
    public void displayLocation() {
        property = new PropertyDetailsPage();
        property.printFeaturedLocations();
    }

    @When("User selects New York location")
    public void user_selects_new_york_location() {
        hotelListing = new HotelListingPage();
        hotelListing.selectNewYorkLocation();
    }

    @When("User selects hotel and completes nationality popup")
    public void select_hotel_and_nationality() {
        hotelListing.clickHotelAndHandleNationalityPopup();
    }

    @When("User applies low to high price filter")
    public void user_applies_low_to_high_price_filter() {
        roomData = hotelListing.applyLowToHighFilterAndGetRooms();
    }

    @Then("Extract room details and store in excel")
    public void extract_room_details_and_store_in_excel() {
        ExcelUtil.writeRoomData(roomData);
    }

    @When("User click sign in with google")
    public void googleLogin() {
        signIn = new SignInPage();
    }

    @Then("Capture error message")
    public void captureError() {
        String error = signIn.signInWithGoogle();
        System.out.println("Error: " + error);
    }
}
