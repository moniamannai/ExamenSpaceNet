#mannai monia
Feature: Purchase a product
Scenario: Add a product to the cart and proceed to checkout
    Given the product page is displayed
    When the user clicks on Add to cart
    And the user proceeds to checkout
    Then the product should appear in the cart "Aspirateur 2en1 Injecteur Extracteur Karcher SE5.100 1400W Jaune"