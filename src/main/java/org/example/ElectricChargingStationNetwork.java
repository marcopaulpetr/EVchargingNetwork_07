package org.example;

public class ElectricChargingStationNetwork {

    private ElectricChargingStationNetwork(){}
    //-------------------------
    // Electric Charging Station Network main
    //-------------------------

    public static void main(String[] args) {
        SiteManager sites = SiteManager.getInstance();
        ChargingPointManager chargingPoints = ChargingPointManager.getInstance();
        CustomerManager customers = CustomerManager.getInstance();

        System.out.println("==============================================================");
        System.out.println("  Welcome to the EV Charging Network");
        System.out.println("==============================================================");

        //-------------------------------- 1. Customers (5) ------------------------------------------------------
        printTitle("1. Register 5 customers");
        String[][] customerData = {
                {"C01", "Anna Gruber", "anna.gruber@mail.at"},
                {"C02", "Ben Hofer", "ben.hofer@mail.at"},
                {"C03", "Clara Wagner", "clara.wagner@mail.at"},
                {"C04", "David Maier", "david.maier@mail.at"},
                {"C05", "Eva Berger", "eva.berger@mail.at"}};
        for (String[] c : customerData)
            customers.createCustomer(new Customer(c[0])).setName(c[1]).setEmail(c[2]);
        System.out.println(customers);

        //-------------------------------- 2. Sites (10) ---------------------------------------------------------
        printTitle("2. Create 10 sites");
        String[][] siteData = {
                {"S01", "Vienna Central", "Mariahilfer Strasse 10, 1060 Wien"},
                {"S02", "Vienna North", "Floridsdorfer Hauptstrasse 25, 1210 Wien"},
                {"S03", "Vienna South", "Triester Strasse 80, 1100 Wien"},
                {"S04", "Vienna West", "Hietzinger Hauptstrasse 15, 1130 Wien"},
                {"S05", "Vienna East", "Wagramer Strasse 40, 1220 Wien"},
                {"S06", "Schwechat Airport", "Flughafenstrasse 3, 2320 Schwechat"},
                {"S07", "Klosterneuburg", "Rathausplatz 2, 3400 Klosterneuburg"},
                {"S08", "Baden", "Hauptplatz 1, 2500 Baden"},
                {"S09", "Tulln", "Hauptplatz 5, 3430 Tulln"},
                {"S10", "Wiener Neustadt", "Neunkirchner Strasse 20, 2700 Wiener Neustadt"}};
        for (String[] s : siteData)
            sites.createSite(new Site(s[0])).setName(s[1]).setAddress(s[2]);
        System.out.println(sites);

        //-------------------------------- 3. Charging points (2 to 5 per site) ----------------------------------
        printTitle("3. Add 2 to 5 charging points to every site (odd = AC, even = DC)");
        int[] pointsPerSite = {3, 2, 4, 5, 2, 3, 4, 2, 5, 3};
        for (int i = 0; i < siteData.length; i++) {
            Site site = sites.readSite(siteData[i][0]);
            for (int k = 1; k <= pointsPerSite[i]; k++) {
                ChargingPointMode mode = (k % 2 == 1) ? ChargingPointMode.AC : ChargingPointMode.DC;
                chargingPoints.createChargingPoint(new ChargingPoint(String.format("%s-CP%02d", site.getSiteId(), k)))
                        .setSite(site)
                        .setChargingPointMode(mode);
            }
        }
        printSitesWithChargingPoints(sites,chargingPoints);

        //-------------------------------- 4. Change the status of two charging points ---------------------------
        printTitle("4. Change the status of two charging points");
        chargingPoints.readChargingPoint("S01-CP02").setChargingPointStatus(ChargingPointStatus.OCCUPIED);
        chargingPoints.readChargingPoint("S04-CP05").setChargingPointStatus(ChargingPointStatus.OUT_OF_ORDER);
        System.out.println("S01-CP02 is now " + chargingPoints.readChargingPoint("S01-CP02").getChargingPointStatus());
        System.out.println("S04-CP05 is now " + chargingPoints.readChargingPoint("S04-CP05").getChargingPointStatus());

        //-------------------------------- 5. Add credit ---------------------------------------------------------
        printTitle("5. Add credit to two customer accounts");
        customers.readCustomer("C01").addCredit(50.0);
        customers.readCustomer("C02").addCredit(20.5);
        System.out.println(customers);

        //-------------------------------- 6. Update a site ------------------------------------------------------
        printTitle("6. Update the site S08 (new name)");
        sites.updateSite(new Site("S08").setName("Baden bei Wien").setAddress("Hauptplatz 1, 2500 Baden"));
        System.out.println(sites.readSite("S08"));

        //-------------------------------- 7. Delete a charging point --------------------------------------------
        printTitle("7. Delete the charging point S10-CP03");
        chargingPoints.deleteChargingPoint("S10-CP03");
        System.out.println(sites.readSite("S10"));
        for(ChargingPoint chargingPoint: chargingPoints.readChargingPoints("S10")){
            System.out.println(chargingPoint);
        }


        //-------------------------------- Final overview --------------------------------------------------------
        printTitle("Final overview of the network");
        printSitesWithChargingPoints(sites,chargingPoints);
        System.out.println();
        System.out.println(customers.readAll().size() + " customers, "
                + sites.readAll().size() + " sites, "
                + chargingPoints.readAll().size() + " charging points");
    }

    /** Prints every site followed by its charging points. */
    private static void printSitesWithChargingPoints(SiteManager sites,ChargingPointManager chargingPoints) {
        for (Site site : sites.readAll()) {
            System.out.println(site);
            for (ChargingPoint chargingPoint : chargingPoints.readChargingPoints(site.getSiteId()))
                System.out.println("    - " + chargingPoint);
        }
    }

    private static void printTitle(String title) {
        System.out.println();
        System.out.println("--------------------------------------------------------------");
        System.out.println(title);
        System.out.println("--------------------------------------------------------------");
    }
}



