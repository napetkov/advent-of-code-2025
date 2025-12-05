package com.aoc.day01;

import com.aoc.Puzzle;
import com.aoc.util.InputReader;

import java.util.List;

public class Day01 implements Puzzle {

    List<String> input = InputReader.readInput("day01");
    int newPosition = 50;
    int counter = 0;
    int startPosition = 0;

    @Override
    public String part1() {
        try {
            for (String command : input) {
                String direction = command.substring(0, 1);
                int rotations = Integer.parseInt(command.substring(1));

                newPosition = direction.equals("R") ?newPosition + rotations :newPosition - rotations;
                if (newPosition % 100 == 0) counter++;
            }
        } catch (Exception e) {
            throw new RuntimeException("Something get wrong", e);
        }


        return String.valueOf(counter);
    }

    @Override
    public String part2() {
        newPosition = 50;
        counter = 0;
        startPosition = 50;
        try {
            for (String command : input) {
                String direction = command.substring(0, 1);
                int rotations = Integer.parseInt(command.substring(1));

                int reminder = Math.abs(rotations % 100);
                int numberOfFullRotation = Math.abs(rotations / 100);

                newPosition = direction.equals("R") ? newPosition + reminder : newPosition - reminder;

                if (newPosition < 0) {
                    if (startPosition != 0) counter++;
                    newPosition = Math.abs(newPosition + 100);
                } else if (newPosition >= 100) {
                    counter++;
                    newPosition = newPosition - 100;
                } else if (newPosition == 0) {
                    counter++;
                }
                startPosition = newPosition;
                counter = counter + numberOfFullRotation;
            }
        } catch (Exception e) {
            throw new RuntimeException("Something get wrong", e);
        }
        return String.valueOf(counter);
    }
}
