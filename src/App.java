public class App {
    public static void main(String[] args) {
        String text1 = "Anita lava la tina";
        String text2 = "Holaa";

        System.out.println(text1 + " -> " + isPalindrome(text1));
        System.out.println(text2 + " -> " + isPalindrome(text2));
    }

    public static boolean isPalindrome(String text) {
        ArrayStack<Character> stack = new ArrayStack<>();
        String clean = text.replaceAll("[^a-zA-Z]", "").toLowerCase();

        for (int i = 0; i < clean.length(); i++) {
            stack.push(clean.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return clean.equals(reversed.toString());
    }
}
