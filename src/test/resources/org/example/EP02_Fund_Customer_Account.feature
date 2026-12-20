Feature: Fund Customer Account
  As a customer, I want to manage my prepaid credit so that I can pay for charging sessions and know how
  much credit I have available.

  Background:
    Given a new ElectricChargingStationNetwork
    And a customer with the id "C01" exists


  Scenario: Add credit to a customer account
    When a customer adds credit of 25.5 EUR to the customer account "C01"
    Then the credit of the customer "C01" is 25.5 EUR
Feature: Fund Customer Account
  As a customer
  I want to add credit to my prepaid account
  so that I can pay for charging sessions

  Background:
    Given a new ElectricChargingStationNetwork
    And a customer with the id "C01" exists


  Scenario: Add credit to a customer account
    When a customer adds credit of 25.5 EUR to the customer account "C01"
    Then the credit of the customer "C01" is 25.5 EUR