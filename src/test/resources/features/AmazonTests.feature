Feature: Amazon India E-Commerce End-to-End Test Flow

  @E2E @TC01 @TC02 @TC03 @TC04 @TC05
  Scenario Outline: Search, Add to Cart, and Proceed to Checkout verification
    Given I navigate to the Amazon India application
    When I search for a valid product "<Product>"
    Then I verify the search results are displayed
    When I select the first product from the results
    Then I verify the product detail page loads correctly
    When I add the product to the cart
    Then I verify the success confirmation is displayed
    And I verify the cart count updates correctly
    When I proceed to checkout by clicking Buy Now
    Then I am navigated to the secure login page

    Examples:
      | Product   |
      | Laptop    |
      | iPhone 15 |

  @Negative @TC06 @TC07
  Scenario: Invalid Search Operations
    Given I navigate to the Amazon India application
    When I search for an invalid product "xyzabc123 random"
    Then I verify the no results message is displayed
    
   @EdgeCase @TC14
  Scenario: Rapidly click Add to Cart multiple times
    Given I navigate to the Amazon India application
    When I search for a valid product "Headphones"
    And I select the first product from the results
    And I rapidly click the Add to Cart button 5 times
    Then I verify the cart count updates to reflect multiple additions accurately 