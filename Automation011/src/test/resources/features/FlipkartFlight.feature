
Feature: To verify all  flight booking

Scenario: Verify user can book one way flight via flipkart application

Given User click on Flight Bookings option
When User click and enter "Raipur" in from city
And User click on depart city
And User click and enter "Goa" in To city
And User click on arrival city
And User select the travel date
And User select 2 travellers as adult
And User click Done button
Then User click Search button

