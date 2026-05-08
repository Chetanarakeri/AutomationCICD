


@tag
Feature: Placing the sucessful order 
  I want to use this template for my feature file
  
  Background:
  Given I landed on E-commerce page


  @tag
  Scenario Outline: Order placement 
    Given 	Login to applicaton with <username> and <password>
    When 	I will add <ProductName> to cart
    And  checkout <ProductName> and submit order
    Then "Thankyou for the order." message is displayed on confirmation page
    
    
    Examples:
      | username               | password    | ProductName  |
      | arakeric2@gmail.com    | Test@123    | ADIDAS ORIGINAL|
      