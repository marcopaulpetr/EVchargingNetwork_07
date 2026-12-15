Feature: Manage Sites
  As an owner, I want to manage charging sites so that I can maintain and expand my charging network.

  Background:
    Given a new ElectricChargingStationNetwork


  Scenario: Create a site
    When the owner creates a site with the id "S01", the name "Vienna Central" and the address "Mariahilfer Strasse 10, 1060 Wien"
    Then the site "S01" is part of the sites
    And the name of the site "S01" is "Vienna Central"
    And the address of the site "S01" is "Mariahilfer Strasse 10, 1060 Wien"
    And the site "S01" has 0 charging points


  Scenario: Create ten sites
    When the owner creates the following sites:
      | id  | name              | address                                       |
      | S01 | Vienna Central    | Mariahilfer Strasse 10, 1060 Wien             |
      | S02 | Vienna North      | Floridsdorfer Hauptstrasse 25, 1210 Wien      |
      | S03 | Vienna South      | Triester Strasse 80, 1100 Wien                |
      | S04 | Vienna West       | Hietzinger Hauptstrasse 15, 1130 Wien         |
      | S05 | Vienna East       | Wagramer Strasse 40, 1220 Wien                |
      | S06 | Schwechat Airport | Flughafenstrasse 3, 2320 Schwechat            |
      | S07 | Klosterneuburg    | Rathausplatz 2, 3400 Klosterneuburg           |
      | S08 | Baden             | Hauptplatz 1, 2500 Baden                      |
      | S09 | Tulln             | Hauptplatz 5, 3430 Tulln                      |
      | S10 | Wiener Neustadt   | Neunkirchner Strasse 20, 2700 Wiener Neustadt |
    Then the number of sites is 10
    And the site list shows following output:
      """
      Sites:
        S01: Vienna Central (Mariahilfer Strasse 10, 1060 Wien) - 0 charging points
        S02: Vienna North (Floridsdorfer Hauptstrasse 25, 1210 Wien) - 0 charging points
        S03: Vienna South (Triester Strasse 80, 1100 Wien) - 0 charging points
        S04: Vienna West (Hietzinger Hauptstrasse 15, 1130 Wien) - 0 charging points
        S05: Vienna East (Wagramer Strasse 40, 1220 Wien) - 0 charging points
        S06: Schwechat Airport (Flughafenstrasse 3, 2320 Schwechat) - 0 charging points
        S07: Klosterneuburg (Rathausplatz 2, 3400 Klosterneuburg) - 0 charging points
        S08: Baden (Hauptplatz 1, 2500 Baden) - 0 charging points
        S09: Tulln (Hauptplatz 5, 3430 Tulln) - 0 charging points
        S10: Wiener Neustadt (Neunkirchner Strasse 20, 2700 Wiener Neustadt) - 0 charging points
      """


  Scenario: Update a site
    Given a site with the id "S01" exists
    When the owner updates the site "S01" with the name "Vienna Center" and the address "Ringstrasse 1, 1010 Wien"
    Then the name of the site "S01" is "Vienna Center"
    And the address of the site "S01" is "Ringstrasse 1, 1010 Wien"


  Scenario: Delete a site
    Given a site with the id "S01" exists
    When the owner deletes the site "S01"
    Then the number of sites is 0