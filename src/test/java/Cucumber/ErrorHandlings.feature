


@tag
Feature: Handling erros validations 
  I want to use this template for my feature file
  
  Background:
  Given I landed on E-commerce page


  @tag
  Scenario Outline: Login Error Validations 
    Given 	I landed on E-commerce page
    When   	Login to applicaton with <username> and <password>
    Then "Incorrect email or password." message is displayed on Login page
    
    
    
        Examples:
      | username               | password    |
      | arakeric2@gmail.com    | Test@126    | 
    
    
   