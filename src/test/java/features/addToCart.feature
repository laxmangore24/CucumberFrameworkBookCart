Feature: Bookcart Applivation

  Background: 
    Given Go to Bookcart application

  Scenario Outline: Add to cart
    Given Go to Bookcart application
    And login in the application with "<username>" and "<password>"
    And search for a "<book>"
    When add the book to the cart
    Then cart icon should get updated

    Examples: 
      | username | password | book    |
      | ortoni   | pass1234 | Roomies |
