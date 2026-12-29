Feature: Manage Charging Points
  As an owner, I want to configure and maintain charging points so that the charging infrastructure and its
  operating information are accurate.



  Background:
    Given a new ElectricChargingStationNetwork
    And the following sites exist:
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


  Scenario: Add a charging point to a site
    When the owner adds the charging point "S01-CP01" with the charging mode "AC" to the site "S01"
    Then the site "S01" has 1 charging point
    And the charging point "S01-CP01" has the status "AVAILABLE"


  Scenario: Set the charging mode of a charging point
    And a charging point "S01-CP01" with the charging mode "AC" exists at the site "S01"
    When the owner sets the charging mode of the charging point "S01-CP01" to "DC"
    Then the charging point "S01-CP01" has the charging mode "DC"


  Scenario Outline: Set the status of a charging point
    And a charging point "S01-CP01" with the charging mode "AC" exists at the site "S01"
    When the owner sets the status of the charging point "S01-CP01" to "<status>"
    Then the charging point "S01-CP01" has the status "<status>"

    Examples: Operating statuses
      | status       |
      | OCCUPIED     |
      | OUT_OF_ORDER |


  Scenario: Add charging points to ten sites
    When the owner adds the following charging points:
      | site | id    | mode |
      | S01  | S01-CP01 | AC   |
      | S01  | S01-CP02 | DC   |
      | S01  | S01-CP03 | AC   |
      | S02  | S02-CP01 | AC   |
      | S02  | S02-CP02 | DC   |
      | S03  | S03-CP01 | AC   |
      | S03  | S03-CP02 | DC   |
      | S03  | S03-CP03 | AC   |
      | S03  | S03-CP04 | DC   |
      | S04  | S04-CP01 | AC   |
      | S04  | S04-CP02 | DC   |
      | S04  | S04-CP03 | AC   |
      | S04  | S04-CP04 | DC   |
      | S04  | S04-CP05 | AC   |
      | S05  | S05-CP01 | AC   |
      | S05  | S05-CP02 | DC   |
      | S06  | S06-CP01 | AC   |
      | S06  | S06-CP02 | DC   |
      | S06  | S06-CP03 | AC   |
      | S07  | S07-CP01 | AC   |
      | S07  | S07-CP02 | DC   |
      | S07  | S07-CP03 | AC   |
      | S07  | S07-CP04 | DC   |
      | S08  | S08-CP01 | AC   |
      | S08  | S08-CP02 | DC   |
      | S09  | S09-CP01 | AC   |
      | S09  | S09-CP02 | DC   |
      | S09  | S09-CP03 | AC   |
      | S09  | S09-CP04 | DC   |
      | S09  | S09-CP05 | AC   |
      | S10  | S10-CP01 | AC   |
      | S10  | S10-CP02 | DC   |
      | S10  | S10-CP03 | AC   |
    Then the number of charging points is 33
    And every site has between 2 and 5 charging points
    And the site "S09" has the following charging points:
      | id       | mode |
      | S09-CP01 | AC   |
      | S09-CP02 | DC   |
      | S09-CP03 | AC   |
      | S09-CP04 | DC   |
      | S09-CP05 | AC   |

  Scenario: Update a charging point
    And a charging point "S01-CP01" with the charging mode "AC" exists at the site "S01"
    When the owner updates the charging point "S01-CP01" with the charging mode "DC" and the status "OUT_OF_ORDER"
    Then the charging point "S01-CP01" has the charging mode "DC"
    And the charging point "S01-CP01" has the status "OUT_OF_ORDER"


  Scenario: Delete a charging point
    And a charging point "S01-CP01" with the charging mode "AC" exists at the site "S01"
    When the owner deletes the charging point "S01-CP01"
    Then the site "S01" has 0 charging points
    And the number of charging points is 0