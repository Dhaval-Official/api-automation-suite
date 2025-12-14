Feature: Delete product using DELETE API

  Scenario Outline: validate Delete product api status code works correctly
    Given I hit the url of delete products api endpoint
    When I pass the url of delete products in request with <productNumber>
    Then I receive the response code as 200
    Examples:
      | productNumber  |
      | 2              |

