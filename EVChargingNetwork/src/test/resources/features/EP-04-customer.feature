Feature: EP-04 - Account and Prepaid Setup

  @US-21
  Scenario Outline: Register a customer with a new email address
    Given no customers are registered
    When "<name>" registers with email "<email>" and password "<password>"
    Then registration succeeds
    And the only registered customer is "<name>" with email "<email>"

    Examples:
      | name       | email              | password    |
      | Mara Demo  | mara@example.test  | DemoPass-21 |
      | Niko Demo  | niko@example.test  | DemoPass-22 |
      | Sara Demo  | sara@example.test  | DemoPass-23 |
      | Elias Demo | elias@example.test | DemoPass-24 |
      | Lina Demo  | lina@example.test  | DemoPass-25 |

  @US-21
  Scenario: Reject registration using an email address already registered
    Given a customer named "Mara Demo" is registered as "mara@example.test" with password "DemoPass-21"
    When "Other Demo" registers with email "mara@example.test" and password "OtherPass-21"
    Then registration is rejected with "Email is already registered"
    And the only registered customer is "Mara Demo" with email "mara@example.test"

  @US-21
  Scenario: Register five customers in the same system
    Given no customers are registered
    When these customers register
      | Mara Demo  | mara@example.test  | DemoPass-21 |
      | Niko Demo  | niko@example.test  | DemoPass-22 |
      | Sara Demo  | sara@example.test  | DemoPass-23 |
      | Elias Demo | elias@example.test | DemoPass-24 |
      | Lina Demo  | lina@example.test  | DemoPass-25 |
    Then 5 customers are registered

  @US-22
  Scenario: Grant access with the correct password
    Given a customer named "Mara Demo" is registered as "mara@example.test" with password "DemoPass-21"
    When the customer logs in with email "mara@example.test" and password "DemoPass-21"
    Then access to the customer account is granted

  @US-22
  Scenario: Deny access with an incorrect password
    Given a customer named "Mara Demo" is registered as "mara@example.test" with password "DemoPass-21"
    When the customer logs in with email "mara@example.test" and password "Incorrect"
    Then access to the customer account is denied