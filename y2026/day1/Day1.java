package y2026.day1;

import common.AdventSolution;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 extends AdventSolution {
  @Override
  public Object part1Solution() {
    return getInput().map(Long::valueOf)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .entrySet()
        .stream()
        .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
        .limit(3)
        .map(Map.Entry::getKey)
        .reduce(1L, (a, b) -> a * b);
  }

  @Override
  public Object part2Solution() {
    return getInput().map(Long::valueOf)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .entrySet()
        .stream()
        .sorted(Map.Entry.comparingByValue())
        .limit(3)
        .map(Map.Entry::getKey)
        .reduce(1L, (a, b) -> a * b);
  }

  public static void main(String[] args) {
    new Day1().solve();
  }
}
