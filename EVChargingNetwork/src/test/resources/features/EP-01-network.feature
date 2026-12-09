Feature: EP-01 - Network and Site Management

  @US-01
  Scenario Outline: Create a charging site with a valid name and address
    Given the charging network has no charging sites
    When the owner creates a charging site named "<name>" at "<address>"
    Then the charging network contains a site named "<name>" at "<address>"

    Examples:
      | name                 | address                            |
      | Handelskai Charging  | Handelskai 100, Vienna             |
      | Prater Charging      | Praterstraße 25, Vienna            |
      | Leopoldstadt Hub     | Taborstraße 40, Vienna             |
      | Landstraße Charging  | Landstraßer Hauptstraße 80, Vienna |
      | Favoriten Hub        | Favoritenstraße 110, Vienna        |
      | Meidling Charging    | Meidlinger Hauptstraße 45, Vienna  |
      | Ottakring Hub        | Thaliastraße 60, Vienna             |
      | Döbling Charging     | Döblinger Hauptstraße 30, Vienna    |
      | Floridsdorf Hub      | Brünner Straße 50, Vienna           |
      | Donaustadt Charging  | Wagramer Straße 75, Vienna          |

  @US-01
  Scenario: Reject a charging site with an empty address
    Given the charging network has no charging sites
    When the owner creates a charging site named "Test Charging Site" at ""
    Then the site creation is rejected because the address is required
    And the charging network still has no charging sites

  @US-01
  Scenario: Register ten charging sites in the same network
    Given the charging network has no charging sites
    When the owner creates these charging sites
      | Handelskai Charging  | Handelskai 100, Vienna             |
      | Prater Charging      | Praterstraße 25, Vienna            |
      | Leopoldstadt Hub     | Taborstraße 40, Vienna             |
      | Landstraße Charging  | Landstraßer Hauptstraße 80, Vienna |
      | Favoriten Hub        | Favoritenstraße 110, Vienna        |
      | Meidling Charging    | Meidlinger Hauptstraße 45, Vienna  |
      | Ottakring Hub        | Thaliastraße 60, Vienna             |
      | Döbling Charging     | Döblinger Hauptstraße 30, Vienna    |
      | Floridsdorf Hub      | Brünner Straße 50, Vienna           |
      | Donaustadt Charging  | Wagramer Straße 75, Vienna          |
    Then the charging network contains 10 charging sites

  @US-02
  Scenario Outline: Add AC and DC charge points to an existing charging site
    Given the charging site "<name>" exists at "<address>"
    When the owner adds <ac> "AC" and <dc> "DC" charge points to "<name>"
    Then "<name>" has exactly <total> charge points
    And "<name>" has <ac> "AC" and <dc> "DC" charge point

    Examples:
      | name                 | address                            | ac | dc | total |
      | Handelskai Charging  | Handelskai 100, Vienna             | 1  | 1  | 2     |
      | Prater Charging      | Praterstraße 25, Vienna            | 2  | 1  | 3     |
      | Leopoldstadt Hub     | Taborstraße 40, Vienna             | 2  | 2  | 4     |
      | Landstraße Charging  | Landstraßer Hauptstraße 80, Vienna | 3  | 2  | 5     |
      | Favoriten Hub        | Favoritenstraße 110, Vienna        | 1  | 1  | 2     |
      | Meidling Charging    | Meidlinger Hauptstraße 45, Vienna  | 1  | 2  | 3     |
      | Ottakring Hub        | Thaliastraße 60, Vienna             | 3  | 1  | 4     |
      | Döbling Charging     | Döblinger Hauptstraße 30, Vienna    | 2  | 3  | 5     |
      | Floridsdorf Hub      | Brünner Straße 50, Vienna           | 1  | 1  | 2     |
      | Donaustadt Charging  | Wagramer Straße 75, Vienna          | 2  | 1  | 3     |

  @US-02
  Scenario: Reject adding a charge point to a site that does not exist
    Given the charging network has no charging sites
    When the owner adds an "AC" charge point to "Unknown Site"
    Then the charge point is rejected because the charging site does not exist
    And the charging network still has no charging sites

  @US-03
  Scenario: Mark an available charge point as out of order
    Given the site "Handelskai Charging" has one available charge point
    When the owner sets charge point 1 at "Handelskai Charging" to "OUT_OF_ORDER"
    Then charge point 1 at "Handelskai Charging" has state "OUT_OF_ORDER"

  @US-03
  Scenario: Reject a state change for a charge point that does not exist
    Given the site "Handelskai Charging" has one available charge point
    When the owner sets charge point 2 at "Handelskai Charging" to "OCCUPIED"
    Then the state change is rejected because the charge point does not exist
    And charge point 1 at "Handelskai Charging" remains "AVAILABLE"