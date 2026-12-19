package utils;

import java.util.Arrays;
import java.util.stream.Stream;

public class StringUtils {
  public static String[] lines(String s) {
    return s.split("\n");
  }

  public static Stream<String> streamLines(String s) {
    return Arrays.stream(lines(s));
  }

  public static Stream<Integer> streamIntegerLines(String s) {
    return streamLines(s)
            .map(Integer::valueOf);
  }

  public static Stream<Character> streamCharacters(String s) {
    return s.chars()
            .mapToObj(c -> (char) c);
  }
}
