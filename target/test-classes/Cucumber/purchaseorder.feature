""
@tag
Feature: purchise the order from e comares website
  I want to use this template for my feature file

 Background:
 Given i landed on Ecomars page 

  @tag1
  Scenario Outline: Positive Test of submitting the order
    Given login with username <username> and password <password>
    When i add the product <product> on cart
    And check product <product>submited or not 
    Then "Thankyou for the order." message is dispalyed on the conformation page  

    Examples: 
      | username            | password       |    product      |
      | naga1212@gmail.com  |   Naga@1212    | ADIDAS ORIGINAL |
     | naga121212@gmail.com |  Naga@1212     | IPHONE 13 PRO   |