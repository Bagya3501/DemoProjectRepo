Feature: To check the price for the product 
@checkingprdprice
Scenario Outline: Check the short name is matched in both homepage and offer page
Given user is in Greekart page
When user search for the product with the keyword <Name> in the home page and extract the actual name 
Then user search with the same key word <Name> in the offer page 
And check the product exist

Examples: 
| Name |
| Tom |
| pot|