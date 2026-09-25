# LICEO RIDE - Semi-Final Laboratory Exam Answers

Name: Angel Loise D. Colinares
Section: BSIT 2-2

## Question 1
Why is the list in RideManager typed ArrayList<Ride> and not ArrayList<Jeepney>?

Your answer: The list in RideManager is using ArrayList<Ride> because it lets us store all types of rides like Jeepney, Tricycle, 
and Taxi in one list using polymorphism. If we used ArrayList<Jeepney>, the list would only 
allow Jeepney objects and ignore the rest.

## Question 2
In showStudentDiscounts(), why must you check instance of before the cast?

Your answer:
In showStudentDiscounts, we check instance of first to make sure the ride actually has student discounts
before converting it. If we try to force-cast a ride that doesn't have it (like a Taxi), 
the program will crash with a ClassCastException.
