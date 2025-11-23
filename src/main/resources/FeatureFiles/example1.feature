Feature: Facebook SignIn
Scenario:login
Given  Launching Browser 
When Entering First Name "<Username>"
And Last Name "<Lastname>"
And Other details
Then Click on SignIn Button

Examples:
  | Username | Lastname |
  | abc      | xyz      |
  | pqr      | abc1     |

