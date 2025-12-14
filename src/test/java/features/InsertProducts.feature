Feature: insert product using POST API

  Scenario Outline: validate post product api status code works correctly
    Given I hit the url of get products api endpoint
    When I pass the url of products in request
    And I pass the request body of product title <ProductTitle>
    Then I receive the response code in UPDATE as 200
    Examples:
      | ProductTitle  |
      | Shoes         |

  Scenario Outline: validate post product api response body works correctly
    Given I hit the url of get products api endpoint
    When I pass the url of products in request
    And I pass the request body of product title <ProductTitle>
    Then I receive the response body with id as <id>
    Examples:
      | ProductTitle  |id |
      | Shoes         |21 |