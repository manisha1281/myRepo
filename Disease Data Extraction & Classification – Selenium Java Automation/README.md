**Project Overview**

This project automates the extraction of disease-related information from a website using Java and Selenium WebDriver.

The website maintains disease-related information in a hierarchical structure, where diseases are organized into different classification levels, categories and subcategories. The data can be used by Clinical Development & Trial Teams, Medical & Biotech Researches Collaborators, Pathology labs etc.

The automation navigates through website hierarchy, extracts the relevant information at each level, and stores the extracted data in separate files for easy access, analysis and further processing.

**Data Hierarchy**

The website organizes disease information in a hierarchical manner, allowing users to navigate from broader classifications to more specific disease details.
The automation follows the website's navigation flow and extracts information at each hierarchical level. The general structure of the extracted information is:

Disease Classifications – Broad-level classification of diseases.
Disease Categories – Categories grouped under their respective classifications.
Disease Subcategories – Further subdivisions within individual categories, wherever applicable.
Individual Diseases – Specific diseases listed under the corresponding classification and category.

**Automation Approach**

The extraction process is implemented using Java, Selenium WebDriver and TestNG.

The automation navigates through the website's disease classification structure one by one, programmatically using Java & Selenium Webdriver. Selenium automate the website navigation & its explicit & implicit Wait mechanism were used to identify the data elements. 
The code in the source files identifies and extracts disease classifications and their associated categories. It traverses the hierarchy to access subcategories and individual disease records. The automation code efficiently extracts the relevant information at each level, & stores the extracted information in separate output files based on the hierarchy. Maintains the association between parent and child hierarchy levels.


**Data Storage and Output Formats**
To maintain data organization and make the extracted information easier to access, separate files are generated for different hierarchical levels.
The extracted data is maintained in the Excel files, CSV & Text files.

**Project Objective**

The objective of this project is to automate the collection and organization of disease classification data from a hierarchical website structure, making the extracted information available in structured and reusable formats for further analysis and reference. Reduced manual effort involved in navigating and collecting large volumes of structured information.




