package com.example.arraytask;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.factory.ArrayFactory;
import com.example.arraytask.factory.impl.IntArrayFactory;
import com.example.arraytask.parser.LineParser;
import com.example.arraytask.parser.impl.LineParserImpl;
import com.example.arraytask.reader.ArrayFileReader;
import com.example.arraytask.reader.impl.ArrayFileReaderImpl;
import com.example.arraytask.service.ArrayCalculationService;
import com.example.arraytask.service.ArraySortService;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import com.example.arraytask.service.impl.BubbleSortServiceImpl;
import com.example.arraytask.service.impl.InsertionSortServiceImpl;
import com.example.arraytask.validator.LineValidator;
import com.example.arraytask.validator.impl.LineValidatorImpl;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Optional;

public class Main {
    private static final Logger logger = LogManager.getLogger();
    private static final String FILE_PATH = "data/arrays.txt";

    public static void main(String[] args) {
        ArrayFileReader reader = new ArrayFileReaderImpl();
        LineValidator validator = new LineValidatorImpl();
        LineParser parser = new LineParserImpl();
        ArrayFactory factory = new IntArrayFactory();
        ArrayCalculationService calculator = new ArrayCalculationServiceImpl();
        ArraySortService bubbleSort = new BubbleSortServiceImpl();
        ArraySortService insertionSort = new InsertionSortServiceImpl();

        try {
            List<String> lines = reader.readLines(FILE_PATH);
            for (String line : lines) {
                if (validator.isValid(line)) {
                    int[] numbers = parser.parseLine(line);
                    IntArray array = factory.createArray(numbers);
                    Optional<Integer> min = calculator.findMin(array);
                    Optional<Integer> max = calculator.findMax(array);
                    Optional<Integer> sum = calculator.findSum(array);
                    Optional<Double> average = calculator.findAverage(array);
                    IntArray bubbleSorted = bubbleSort.sort(array);
                    IntArray insertionSorted = insertionSort.sort(array);
                    logger.info("Created: {}", array);
                    logger.info("Min: {}, max: {}, sum: {}, average: {}", min, max, sum, average);
                    logger.info("Bubble sort: {}", bubbleSorted);
                    logger.info("Insertion sort: {}", insertionSorted);
                } else {
                    logger.warn("Invalid line: {}", line);
                }
            }
        } catch (ArrayException e) {
            logger.error("Program stopped", e);
        }
    }
}