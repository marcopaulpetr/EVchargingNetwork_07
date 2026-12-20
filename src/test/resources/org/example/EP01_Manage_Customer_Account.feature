Feature: Manage Customer Account
  As a customer, I want to register and manage my customer account so that I can use the charging network
  with my personal information.

  Background:
    Given a new ElectricChargingStationNetwork


  Scenario: Register a customer account
    When a customer registers with the id "C01", the name "Anna Gruber" and the e-mail "anna.gruber@mail.at"
    Then the customer "C01" is registered
    And the name of the customer "C01" is "Anna Gruber"
    And the e-mail of the customer "C01" is "anna.gruber@mail.at"
    And the credit of the customer "C01" is 0.0 EUR


  Scenario: Register five customers
    When the following customers register:
      | id  | name         | email                |
      | C01 | Anna Gruber  | anna.gruber@mail.at  |
      | C02 | Ben Hofer    | ben.hofer@mail.at    |
      | C03 | Clara Wagner | clara.wagner@mail.at |
      | C04 | David Maier  | david.maier@mail.at  |
      | C05 | Eva Berger   | eva.berger@mail.at   |
    Then the number of customers is 5
    And the customer list shows following output:
      """
      Customers:
        C01: Anna Gruber, anna.gruber@mail.at, credit 0.00 EUR
        C02: Ben Hofer, ben.hofer@mail.at, credit 0.00 EUR
        C03: Clara Wagner, clara.wagner@mail.at, credit 0.00 EUR
        C04: David Maier, david.maier@mail.at, credit 0.00 EUR
        C05: Eva Berger, eva.berger@mail.at, credit 0.00 EUR
      """


  Scenario: Update a customer account
    Given a customer with the id "C01" exists
    When a customer updates the customer account "C01" with the name "Anna Huber" and the e-mail "anna.huber@mail.at"
    Then the name of the customer "C01" is "Anna Huber"
    And the e-mail of the customer "C01" is "anna.huber@mail.at"


  Scenario: Delete a customer account
    Given a customer with the id "C01" exists
    When a customer deletes the customer account "C01"
    Then the number of customers is 0
Feature: Manage Customer Account
  As a customer
  I want to register a customer account
  so that I can access the charging services

  Background:
    Given a new ElectricChargingStationNetwork


  Scenario: Register a customer account
    When a customer registers with the id "C01", the name "Anna Gruber" and the e-mail "anna.gruber@mail.at"
    Then the customer "C01" is registered
    And the name of the customer "C01" is "Anna Gruber"
    And the e-mail of the customer "C01" is "anna.gruber@mail.at"
    And the credit of the customer "C01" is 0.0 EUR


  Scenario: Register five customers
    When the following customers register:
      | id  | name         | email                |
      | C01 | Anna Gruber  | anna.gruber@mail.at  |
      | C02 | Ben Hofer    | ben.hofer@mail.at    |
      | C03 | Clara Wagner | clara.wagner@mail.at |
      | C04 | David Maier  | david.maier@mail.at  |
      | C05 | Eva Berger   | eva.berger@mail.at   |
    Then the number of customers is 5
    And the customer list shows following output:
      """
      Customers:
        C01: Anna Gruber, anna.gruber@mail.at, credit 0.00 EUR
        C02: Ben Hofer, ben.hofer@mail.at, credit 0.00 EUR
        C03: Clara Wagner, clara.wagner@mail.at, credit 0.00 EUR
        C04: David Maier, david.maier@mail.at, credit 0.00 EUR
        C05: Eva Berger, eva.berger@mail.at, credit 0.00 EUR
      """


  Scenario: Update a customer account
    Given a customer with the id "C01" exists
    When a customer updates the customer account "C01" with the name "Anna Huber" and the e-mail "anna.huber@mail.at"
    Then the name of the customer "C01" is "Anna Huber"
    And the e-mail of the customer "C01" is "anna.huber@mail.at"


  Scenario: Delete a customer account
    Given a customer with the id "C01" exists
    When a customer deletes the customer account "C01"
    Then the number of customers is 0
