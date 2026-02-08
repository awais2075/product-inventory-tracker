# AI Collaboration Challenge - Bulk Operations Feature

## Feature Request
Add a product update feature that allows users to perform basic update actions (price updates, category changes, deletion) with appropriate confirmation responses and error handling.

## 1. AI Tool Selection

**Which AI tool would you choose and why?**

There are different AI Tools I am using daily (ChatGPT, CoPilot, Gemini, etc.) and I would prefer to use ChatGPT for this challenge.
Why ? Because I feel like it is more efficient in understanding the context and requirements. 
Also its important to understand that sometimes these AI tools distract us by giving us too much information and
we need to focus on the important parts of the problem.

## 2. Comprehensive Prompt

**Write your complete prompt including context about the codebase architecture and any constraints:**

Before the bulk operation feature, following are the details of this product application:
1. Product (ID, Name, Price, Category, Availability) -- Product.java (Entity), ProductDTO.java (DTO)
2. ProductRepository - ProductRepository.java
3. ProductService - ProductService.java (containing filter methods by price, category, and availability)

For the bulk operation following steps are required
1. Repository Methods to update price, category, and availability (use JPA)
2. Service Methods to update price, category, and availability
3. Controller Methods to update price, category, and availability

For Validations following validations are required
1. price should be in Double format and Positive
2. min value should not be greater than max value
3. for category update make sure that the category is not null or empty
4. also to avoid duplicate product (name and category) make sure that the it is not already present in the database (use JPA uniqueness constraints)
5. Availability should be either true or false
6. Store all the String data in lowercase to avoid case sensitivity and ease of comparison

For Controller Layer following validations are required
1. Use HTTP POST method to update price, category, and availability
2. Use @Valid annotation to validate the request body
3. Use @ResponseStatus annotation to set the response status code
4. Use @ExceptionHandler annotation to handle the exceptions
5. Use @ResponseBody annotation to return the response body
6. Use @RequestBody annotation to read the request body

For Error Handling following error messages are required (use appropriate HTTP status codes; unique error code for each error message)
1. Invalid Price Format
2. Invalid Price Range
3. Invalid Category
4. Product Already Exists

Note: Use Spring Boot ControllerAdvice annotation to handle all the exceptions

For Testing the Unit Tests should cover the following cases
1. All the validations should be covered
2. All the error messages should be covered
3. All the business logic should be covered
4. All the controller methods should be covered

Note: Controller Layer Test should mock the repository layer, similarly, Service Layer Test should mock the repository layer.

## 3. Collaboration Approach

**How would you iterate and collaborate with the AI tool to implement this feature?**

I would prefer to go with small steps like first to ask for Service Layer and Repository Layer. After that I would review
the code and would ask for refinement. Once the refinement is done, I would focus on Validation and Error Handling.

After that I would focus on the Controller Layer and Unit Tests.
Note: Self Review after each iteration is good to understand the progress and identify any gaps. Otherwise asking everything in
one go would be challenging to review.

