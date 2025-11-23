Feature: Bigbasket Login
@validData
Scenario:login with validdata
Given  Launching Browser 
When Entering valid Mobile number 
And User click on continueButton 
Then OTP page should be displayed

@invalidData
Scenario:login with Invaliddata
Given  Launching Browser 
When Entering invalid Mobile number 
And User click on continueButton 
Then Error message should be displayed

