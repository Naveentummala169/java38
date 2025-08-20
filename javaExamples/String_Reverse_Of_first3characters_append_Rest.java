package javaExamples;

public class String_Reverse_Of_first3characters_append_Rest {

	public static void main(String[] args) {
		
		      /*  String input = "Testing";

		        // Step 1: Extract the first 3 characters
		        String firstThree = input.substring(0, 3); // "Tes"

		        // Step 2: Reverse the first 3 characters
		        String reversedFirstThree = new StringBuilder(firstThree).reverse().toString(); // "seT"

		        // Step 3: Append the rest of the string (from index 3 onward)
		        String rest = input.substring(3); // "ting"

		        // Step 4: Combine them
		        String result = reversedFirstThree + rest;

		        // Output the result
		        System.out.println(result); // Output: seTting
		    */
		String input = "Testing";
		String firstThree = input.substring(0, 3);
		String reversedFirstThree =new StringBuilder(firstThree).reverse().toString();
		String rest = input.substring(3);
		String result = reversedFirstThree + rest;
		System.out.println(result);

	}

}
