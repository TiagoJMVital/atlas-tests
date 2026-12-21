# Katalon BDD Testing
---
### Create a test case
1. Create a feature file
	- On Include/features/ right click on the directory 'New -> New feature file'
	- Choose a name (ex: Login.feature)
	- Write the test case with the format Given, When, Then
2. Create a groovy file
	- On Include/scripts/groovy/operations right click on the directory 'New -> Step definition'
	- Choose a name (ex: Login.feature)
	- Make sure that the box 'Generate samples...' is checked
	- Write the steps exactly like the feature file
3. Record Web to generate the test case
	- Click on record Web
	- Do the test 
	- Close the browser and give the test a name
	- Save the objects on the directory page-ATLAS
	- This will generate a test case. Click on the option 'script'
	- Copy the commands to the right space on the groovy file
	
### Requirements
1. App running (on the atlas directory 'docker compose up --build')