/**
 * GenAI Fundamentals & Prompt Engineering Demonstration
 * =======================================================
 * Techniques:
 *   1. Zero-Shot Prompting
 *   2. Few-Shot Prompting
 *   3. Chain-of-Thought (CoT) Prompting
 *   4. System Role Prompting
 */

public class GenAiPromptEngineeringDemo {

    public static void main(String[] args) {
        System.out.println("=== Gen AI Prompt Engineering Techniques Demonstration ===");

        // Technique 1: Zero-Shot Prompt
        String zeroShot = """
            System: You are an expert Java developer.
            User: Write a Java method to check if a string is a palindrome.
            """;
        System.out.println("\n--- [1] Zero-Shot Prompt ---\n" + zeroShot);

        // Technique 2: Few-Shot Prompting
        String fewShot = """
            System: Convert user requirements into SQL queries.
            Input: Find users registered in 2026.
            Output: SELECT * FROM users WHERE YEAR(created_at) = 2026;
            
            Input: Find top 5 highest salary employees in IT department.
            Output: SELECT * FROM employees WHERE dept = 'IT' ORDER BY salary DESC LIMIT 5;
            
            Input: Find total number of enrolled courses per student.
            Output: SELECT student_id, COUNT(course_id) FROM enrollments GROUP BY student_id;
            """;
        System.out.println("--- [2] Few-Shot Prompt ---\n" + fewShot);

        // Technique 3: Chain-of-Thought Prompting
        String cot = """
            System: Solve complex logic step-by-step.
            User: A microservice receives 100 requests/sec. 5% fail with 500 status. How many requests fail in 1 hour?
            Assistant:
            Step 1: Calculate total requests per hour = 100 requests/sec * 3600 sec/hr = 360,000 requests.
            Step 2: Calculate 5% failure rate = 360,000 * 0.05 = 18,000 failed requests.
            Final Answer: 18,000 requests fail in 1 hour.
            """;
        System.out.println("--- [3] Chain-of-Thought Prompt ---\n" + cot);

        System.out.println("=== Prompt Engineering Demo Complete ===");
    }
}
