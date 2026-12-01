package y2020.day5;

import common.AdventSolution;

public class Day5 extends AdventSolution {
  @Override
  public Object part1Solution() {
    return getInput()
        .map(s -> s.replace('F', '0')
            .replace('B', '1')
            .replace('L', '0')
            .replace('R', '1')
        )
        .mapToInt(s -> Integer.parseInt(s, 2))
        .max()
        .getAsInt();
  }

  @Override
  public Object part2Solution() {
    var seatIds = getInput()
        .map(s -> s.replace('F', '0')
            .replace('B', '1')
            .replace('L', '0')
            .replace('R', '1')
        )
        .map(s -> Integer.parseInt(s, 2))
        .sorted()
        .toList();
    var seat = 0;
    for (var i = 1 ; i < seatIds.size() ; i++) {
      if (seatIds.get(i) - seatIds.get(i - 1) > 1) {
        seat = seatIds.get(i) - 1;
      }
    }
    return seat;
  }

  public static void main(String[] args) {
    new Day5().solve();
  }
}
