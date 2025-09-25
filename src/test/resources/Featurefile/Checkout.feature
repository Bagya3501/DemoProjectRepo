Feature: place order for the product
@Checkout
Scenario Outline: Check the short name is matched in both homepage and offer page
Given user is in Greekart page
When user search for the product with the keyword <Name> in the home page and extract the actual name 
And the user add "2" quantity to the cart 
Then the user proceed to checkout and validate <Name> items in the chekout page
And verify user has ability to add promocode and place the order

Examples: 
| Name |
| Tom |
| car |