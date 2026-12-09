# Scheduling-Optimizer
# Overview
The Scheduling Optimizer program is a Java application that creates an optimal weekly schedule of activities while maximizing total value. The optimizer considers weekly time limits, daily energy limits, and required minimum hours for certain activities. Scheduling Optimizer uses a dynamic programming algorithm with memoization to efficiently determine the best schedule.
# Features
-The optimization algorithm maximizes total activity value obtained in the week.\
-The algorithm also supports weekly hour constraints and daily energy constraints, as well as meeting minimum hour requirements for specified activities.\
-The algorithm uses memoization to avoid recomputing values for identical states.\
-After finding the best value, the algorithm reconstructs the optimal activity schedule.
# Project Structure
-Activity: represents an activity that can be scheduled.\
    -Name\
    -Value per hour\
    -Energy cost per hour\
    -Minimum hour requirement\
-State: represents a dynamic programming state\
    -Current day (represented by an integer from 0 to 6, with 0 representing Sunday and 6 representing Saturday)\
    -Remaining weekly hours\
    -Remaining daily energy\
    -Progress toward meeting activity requirements (stored as a list of integers representing the number of hours completed for each activity)
-ScheduleResult: stores the results of running the optimization algorithm on a given problem\
    -Total maximum value obtained
    -List of activities selected in optimal schedule\
-ScheduleOptimizer: solves a given problem to find the optimal value and the schedule that produces it\
    -Runs the optimization algorithm\
    -Utilizes memoization to store computed values\
    -Reconstructs the optimal schedule after the optimization algorithm has determined the optimal solution\
# Algorithm
-This algorithm follows a dynamic programming approach in which each recursive call represents one hour of scheduling.\ 
-The algorithm progresses through states, which store the relevant information about the state of the program up to that point, including the day, the number of hours remaining, the amount of energy remaining, and a record of the program's progress towards meeting minimum hour requirements for certain activities.\ 
-For each state, the algorithm checks the memoization table to see if its corresponding value has already been calculated, in order to avoid unnecessary and timely recomputations.\
-If the current state has not already been solved, the algorithm checks the base cases for any remaining value to be calculated. These base cases are reached when the program has reached the end of the week or when the number of weekly hours remaining runs out.\
   -For both of these base cases, the algorithm checks if all minimum hour requirements have been met. If not, a valid optimal schedule does not exist.\ 
-For all other states, the algorithm tries each possible activity at that state, generating future states based on the activity chosen.\
-The algorithm then recursively evaluates each of these future states and stores the best result in the memo table.\
-When the algorithm finishes, it will return a ScheduleResult with the most optimal value found.\
# Input Format
-The user is prompted to provide a weekly hour limit, daily energy limit, number of activities and a description of each of these activities (including name, value, energy required, and minimum hour requirement).
# Testing
-Tests include:\
    -End of week requirements are satisifed\
    -End of week requirements are not satisifed\
    -No hours remaining\
    -Out of energy\
    -Best activity selection\
    -Memoization correctness\
