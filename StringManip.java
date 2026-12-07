public class StringManip
{
    // this class has no instance variables

    public StringManip() { }

    /* Takes a string str and returns a new string
     * with all spaces removed.
     */
    public String removeSpaces(String str) {
        String stri = str;
        String newstr = "";
        while (stri.indexOf(" ") != -1) {
            newstr+=stri.substring(0,stri.indexOf(" "));
            stri=newstr;
        }
        return newstr;
    }
     /* implementation not shown */ 


    /* Takes a string str and returns a new string
     * with the characters reversed, as described in part (a).
     */
    public String reverseString(String str) {
	   String x = "";
      for(int i = str.length()-1; i >= 0; i--){
      x+=str.substring(i,i+1);
      }
      return x;
    }
     /* to be implemented in part (a) */ 


    /* Determines whether str is a palindrome and prints a message
     * indicating the result, as described in part (b).
     * Precondition: str contains only lowercase letters and spaces.
     */
    public void palindromeChecker(String str)
    { /* to be implemented in part (b) */ }
} 
