Feature: PHPTravels Automation

Scenario: Extract Featured Properties
Given User launches PHPTravels application
When User scroll to featured properties
And Display the locations


Scenario: Filter rooms by price low to high
  Given User launches PHPTravels application
  When User scroll to featured properties
  And User selects New York location
  And User selects hotel and completes nationality popup
  And User applies low to high price filter
  Then Extract room details and store in excel


Scenario: Google Sign In
Given User launches PHPTravels application
When User click sign in with google
Then Capture error message