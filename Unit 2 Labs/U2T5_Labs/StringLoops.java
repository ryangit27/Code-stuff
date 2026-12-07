package U2T5_Labs;

public class StringLoops {
  public StringLoops() { }

  public int countCharacters(String character, String searchString) {
    int count = 0;
    for (int i = 0; i < searchString.length(); i++) {
        if (searchString.substring(i,i+1).toLowerCase().equals(character.toLowerCase())) {
            count++;
        }
    }
    return count;
  }

  public String reverseString(String origString) {
    String str = "";
    for (int i = origString.length(); i > 0; i --) {
        str+=origString.substring(i-1,i);
    }
    return str;
  }
}
