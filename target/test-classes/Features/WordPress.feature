Feature: WordPress Automation

Scenario: Verify WordPress site
  Given user launches the webpage
  When user clicks on the Get WordPress button
  Then verify the title 
  And verify Get WordPress text 
  When user opens Photo directory
  And user searches for image "Crystal"
  Then the image should be displayed