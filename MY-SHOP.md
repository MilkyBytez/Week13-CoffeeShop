# What is this program?
This program is a Coffee Shop simulation, with the name Hornet Coffee

# How to run:
Start from: src/main/java/coffeeshop/CoffeeShopApp.java
Click the green arrow next to main and pick Run.
Follow the prompt and choose 0 to close the shop.

# Seven Parts of this Program
MenuItem, what every item would have in common such as name and price 
Drink, extends from MenuItem because it has a special case of size that alters the price (Small, Medium, Large)
Food: extends from MenuItem because it has a special case if the food item is heated or not
Menu, a list of what can be ordered at this coffee shop
Order, keeps track of the items user wants and calculates the bill with added coupon
CoffeeShop, a record of all orders within coffee shop including tip
CoffeeShopApp, a game of sort to order from the Coffee Shop

# What was Hard and How did I Overcome it?
Since this project is so large, there is a lot of moving parts and back and forth checking. The main struggles I had
was with Drink/Food and Order since they took the most time. From Drink/Food was mainly the toString() since I wasn't 
sure if I should just inhert from MenuItem or rewrite it all. And from Order was the coupon and tipping system, those I
did end up Googling/Google AI Overview for them. 

