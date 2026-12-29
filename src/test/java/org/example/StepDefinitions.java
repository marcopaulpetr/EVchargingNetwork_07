package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StepDefinitions {
    private final SiteManager sites = SiteManager.getInstance();
    private final ChargingPointManager chargingPoints = ChargingPointManager.getInstance();
    private final CustomerManager customers = CustomerManager.getInstance();

    //==================================================================================================
    // Given: set up the network
    //==================================================================================================
    @Given("a new ElectricChargingStationNetwork")
    public void aNewElectricChargingStationNetwork() {
        sites.clear();
        chargingPoints.clear();
        customers.clear();
    }

    @Given("a customer with the id {string} exists")
    public void aCustomerWithTheIdExists(String customerId) {
        customers.createCustomer(new Customer(customerId))
                .setName("Test Customer " + customerId).setEmail(customerId.toLowerCase() + "@mail.at");
    }

    @Given("a site with the id {string} exists")
    public void aSiteWithTheIdExists(String siteId) {
        createSite(siteId, "Test Site " + siteId, "Teststrasse 1, 1010 Wien");
    }


    @Given("the following sites exist:")
    public void theFollowingSitesExist(DataTable dataTable) {
        createSites(dataTable);
    }

    @Given("a charging point {string} with the charging mode {string} exists at the site {string}")
    public void aChargingPointExistsAtTheSite(String chargingPointId, String mode, String siteId) {
        addChargingPoint(siteId, chargingPointId, mode);
    }

    //==================================================================================================
    // Customer account (EP-01, EP-02)
    //==================================================================================================
    @When("a customer registers with the id {string}, the name {string} and the e-mail {string}")
    public void aCustomerRegisters(String customerId, String name, String email) {
        register(customerId, name, email);
    }

    @When("the following customers register:")
    public void theFollowingCustomersRegister(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps())
            register(row.get("id"), row.get("name"), row.get("email"));
    }

    @When("a customer updates the customer account {string} with the name {string} and the e-mail {string}")
    public void aCustomerUpdatesTheCustomerAccount(String customerId, String name, String email) {
        customers.updateCustomer(new Customer(customerId).setName(name).setEmail(email));
    }

    @When("a customer deletes the customer account {string}")
    public void aCustomerDeletesTheCustomerAccount(String customerId) {
        customers.deleteCustomer(customerId);
    }

    @When("a customer adds credit of {double} EUR to the customer account {string}")
    public void aCustomerAddsCredit(double amount, String customerId) {
        customers.readCustomer(customerId).addCredit(amount);
    }

    @Then("the customer {string} is registered")
    public void theCustomerIsRegistered(String customerId) {
        assertThat(customers.readCustomer(customerId)).isNotNull();
    }

    @Then("the name of the customer {string} is {string}")
    public void theNameOfTheCustomerIs(String customerId, String name) {
        assertThat(customers.readCustomer(customerId).getName()).isEqualTo(name);
    }

    @Then("the e-mail of the customer {string} is {string}")
    public void theEmailOfTheCustomerIs(String customerId, String email) {
        assertThat(customers.readCustomer(customerId).getEmail()).isEqualTo(email);
    }

    @Then("the credit of the customer {string} is {double} EUR")
    public void theCreditOfTheCustomerIs(String customerId, double credit) {
        assertThat(customers.readCustomer(customerId).getCredit()).isEqualTo(credit);
    }

    @Then("the number of customers is {int}")
    public void theNumberOfCustomersIs(int expected) {
        assertThat(customers.readAll()).hasSize(expected);
    }

    @Then("the customer list shows following output:")
    public void theCustomerListShowsFollowingOutput(String expectedOutput) {
        assertThat(customers.toString()).isEqualTo(expectedOutput);
    }

    //==================================================================================================
    // Sites (EP-06)
    //==================================================================================================
    @When("the owner creates a site with the id {string}, the name {string} and the address {string}")
    public void theOwnerCreatesASite(String siteId, String name, String address) {
        createSite(siteId, name, address);
    }

    @When("the owner creates the following sites:")
    public void theOwnerCreatesTheFollowingSites(DataTable dataTable) {
        createSites(dataTable);
    }

    @When("the owner updates the site {string} with the name {string} and the address {string}")
    public void theOwnerUpdatesTheSite(String siteId, String name, String address) {
        sites.updateSite(new Site(siteId).setName(name).setAddress(address));
    }

    @When("the owner deletes the site {string}")
    public void theOwnerDeletesTheSite(String siteId) {
        sites.deleteSite(siteId);
    }

    @Then("the site {string} is part of the sites")
    public void theSiteIsPartOfTheSites(String siteId) {
        assertThat(sites.readSite(siteId)).isNotNull();
    }

    @Then("the name of the site {string} is {string}")
    public void theNameOfTheSiteIs(String siteId, String name) {
        assertThat(sites.readSite(siteId).getName()).isEqualTo(name);
    }

    @Then("the address of the site {string} is {string}")
    public void theAddressOfTheSiteIs(String siteId, String address) {
        assertThat(sites.readSite(siteId).getAddress()).isEqualTo(address);
    }

    @Then("the number of sites is {int}")
    public void theNumberOfSitesIs(int expected) {
        assertThat(sites.readAll()).hasSize(expected);
    }

    @Then("the site list shows following output:")
    public void theSiteListShowsFollowingOutput(String expectedOutput) {
        assertThat(sites.toString()).isEqualTo(expectedOutput);
    }

    //==================================================================================================
    // Charging points (EP-07)
    //==================================================================================================
    @When("the owner adds the charging point {string} with the charging mode {string} to the site {string}")
    public void theOwnerAddsAChargingPoint(String chargingPointId, String mode, String siteId) {
        addChargingPoint(siteId, chargingPointId, mode);
    }

    @When("the owner adds the following charging points:")
    public void theOwnerAddsTheFollowingChargingPoints(DataTable dataTable) {
        addChargingPoints(dataTable);
    }

    @When("the owner sets the charging mode of the charging point {string} to {string}")
    public void theOwnerSetsTheChargingMode(String chargingPointId, String mode) {
        chargingPoints.readChargingPoint(chargingPointId).setChargingPointMode(ChargingPointMode.valueOf(mode));
    }

    @When("the owner sets the status of the charging point {string} to {string}")
    public void theOwnerSetsTheStatus(String chargingPointId, String status) {
        chargingPoints.readChargingPoint(chargingPointId).setChargingPointStatus(ChargingPointStatus.valueOf(status));
    }

    @When("the owner updates the charging point {string} with the charging mode {string} and the status {string}")
    public void theOwnerUpdatesTheChargingPoint(String chargingPointId, String mode, String status) {
        chargingPoints.updateChargingPoint(new ChargingPoint(chargingPointId)
                .setChargingPointMode(ChargingPointMode.valueOf(mode))
                .setChargingPointStatus(ChargingPointStatus.valueOf(status)));
    }

    @When("the owner deletes the charging point {string}")
    public void theOwnerDeletesTheChargingPoint(String chargingPointId) {
        chargingPoints.deleteChargingPoint(chargingPointId);
    }

    @Then("the site {string} has {int} charging point(s)")
    public void theSiteHasChargingPoints(String siteId, int expected) {
        assertThat(chargingPoints.readChargingPoints(siteId)).hasSize(expected);
    }

    @Then("the number of charging points is {int}")
    public void theNumberOfChargingPointsIs(int expected) {
        assertThat(chargingPoints.readAll()).hasSize(expected);
    }

    @Then("every site has between {int} and {int} charging points")
    public void everySiteHasBetweenChargingPoints(int min, int max) {
        for (Site site : sites.readAll())
            assertThat(chargingPoints.readChargingPoints(site.getSiteId()).size()).isBetween(min, max);
    }

    @Then("the site {string} has the following charging points:")
    public void theSiteHasTheFollowingChargingPoints(String siteId, DataTable dataTable) {
        List<Map<String, String>> expected = dataTable.asMaps();

        assertThat(chargingPoints.readChargingPoints(siteId))
                .extracting(ChargingPoint::getChargingPointId)
                .containsExactlyInAnyOrderElementsOf(expected.stream().map(row -> row.get("id")).toList());

        for (Map<String, String> row : expected)
            assertThat(chargingPoints.readChargingPoint(row.get("id")).getChargingPointMode())
                    .isEqualTo(ChargingPointMode.valueOf(row.get("mode")));
    }

    @Then("the charging point {string} has the charging mode {string}")
    public void theChargingPointHasTheChargingMode(String chargingPointId, String mode) {
        assertThat(chargingPoints.readChargingPoint(chargingPointId).getChargingPointMode())
                .isEqualTo(ChargingPointMode.valueOf(mode));
    }

    @Then("the charging point {string} has the status {string}")
    public void theChargingPointHasTheStatus(String chargingPointId, String status) {
        assertThat(chargingPoints.readChargingPoint(chargingPointId).getChargingPointStatus())
                .isEqualTo(ChargingPointStatus.valueOf(status));
    }


    //==================================================================================================
    // Helper methods
    //==================================================================================================

    private void register(String customerId, String name, String email) {
        customers.createCustomer(new Customer(customerId)).setName(name).setEmail(email);
    }

    private void createSite(String siteId, String name, String address) {
        sites.createSite(new Site(siteId)).setName(name).setAddress(address);
    }

    /** Table columns: id, name, address */
    private void createSites(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps())
            createSite(row.get("id"), row.get("name"), row.get("address"));
    }

    private ChargingPoint addChargingPoint(String siteId, String chargingPointId, String mode) {
        return chargingPoints.createChargingPoint(new ChargingPoint(chargingPointId))
                .setSite(sites.readSite(siteId))
                .setChargingPointMode(ChargingPointMode.valueOf(mode));
    }

    /** Table columns: site, id, mode and optionally status */
    private void addChargingPoints(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            ChargingPoint chargingPoint = addChargingPoint(row.get("site"), row.get("id"), row.get("mode"));
            if (row.containsKey("status"))
                chargingPoint.setChargingPointStatus(ChargingPointStatus.valueOf(row.get("status")));
        }
    }
}