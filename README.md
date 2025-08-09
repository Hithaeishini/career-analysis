# Career Analysis Spring Boot Project
A simple Spring Boot REST API that suggests suitable careers based on personality traits, skills, and interests.

## How to Run
1. Clone the repo
2. Run `mvn spring-boot:run`
3. Send a POST request to `/career/analyze` with JSON input.

## Example Request
```json
{
    "personalityTraits": ["analytical", "creative"],
    "skills": ["Java", "problem-solving"],
    "interests": ["technology", "design"]
}
```
