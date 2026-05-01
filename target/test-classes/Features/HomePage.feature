#mannai monia
Feature: Navigation to a submenu
Scenario: Access a page via a submenu
    Given the user is on the home page
    When the user hovers over "Catégories" 
    And the user hovers over the displayed "Gaming" et the user clicks on a submenu "Dell Gaming"
    Then the user is redirected to the submenu page "Dell Gaming"
  
  