Feature: get all products from api

  Scenario: Verify the get api for products
    Given I hit the url of get products api endpoint
    When I pass the url of products in request
    Then I receive the response code as 200

  Scenario Outline: Verify rate of first product is correct
    Given I hit the url of get products api endpoint
    When I pass the url of products in request
    Then I verify that rate of the first product is <FirstProductRate>
    Examples:
      | FirstProductRate  |
      | 3.9               |