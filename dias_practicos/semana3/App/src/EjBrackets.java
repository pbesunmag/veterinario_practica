/*
    Have the function RemoveBrackets(str) take the str parameter being passed,
    which will contain only the characters "(" and ")", and determine the minimum number of
    brackets that need to be removed to create a string of correctly matched brackets.
    For example: if str is "(()))" then your program should return the number 1.
        The answer could potentially be 0, and there will always be at least one set of matching brackets in the string.
        Examples
            Input: "(())()((("
            Output: 3
            Input: "(()("
            Output: 2
 */

public class EjBrackets {
    public static void main(String[] args) {
        System.out.println(RemoveBrackets("(()))")); // 1
        System.out.println(RemoveBrackets("(())()(((")); // 3
        System.out.println(RemoveBrackets("(()(")); // 2
        System.out.println(RemoveBrackets(")()(")); // 0
        System.out.println(RemoveBrackets("))((")); // 0
    }

    private static int RemoveBrackets(String str) {
        int nRemove = 0;

        // Recorro cada elemento de str
        for(char  c : str.toCharArray()) {
            // Para cada elemento
            if(c == '(') {
                // Si es "(" incremento nRemove;
                nRemove++;
            }else{
                // Si es ")" decremento nRemove
                nRemove--;
            }
        }
        // Devuelvo el valor absoluto de nRemove
        return Math.abs(nRemove);
    }
}
