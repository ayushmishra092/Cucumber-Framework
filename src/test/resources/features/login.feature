@ui @login
Feature: Login functionality
  As a user
  I want to log into the application
  So that I can access protected features

  Background:
    Given user is on login page

  @smoke @positive
  Scenario Outline: Valid login shows welcome banner
    When user enters username "<username>" and password "<password>"
    And clicks login
    Then user should see welcome banner

    Examples:
      | username  | password     |
      | testuser1 | Password@123 |
#      | testuser2 | Password@456 |

#  @regression @negative
#  Scenario Outline: Invalid login does not show welcome banner
#    When user enters username "<username>" and password "<password>"
#    And clicks login
#    Then user should not see welcome banner
#
#    Examples:
#      | username | password  |
#      | baduser  | badpass   |
#      | blank    |           |

#Feature: Login functionality

##  Background:
##    Given user is on login page
#
#  Scenario Outline: Login with different credentials
#    When user enters username "<username>" and password "<password>"
#    And clicks login
#    Then user should <visibility> welcome banner
#
#    Examples:
#      | username | password  | visibility              |
#      | admin    | admin123  | see                     |
#      | guest    | guest123  | not see                 |
#      | testuser | wrongpass | not see                 |
#      | manager  | manager@1 | see                     |