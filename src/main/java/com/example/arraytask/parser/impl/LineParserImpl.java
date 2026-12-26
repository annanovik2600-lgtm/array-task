package com.example.arraytask.parser.impl;

import com.example.arraytask.parser.LineParser;

public class LineParserImpl implements LineParser {
    private static final String SEPARATOR = "\\s*[,;]\\s*|\\s+[-\\u2013]\\s+|\\s+";

    @Override
    public int[] parseLine(String line){
        String trimmed = line.strip();
        if(trimmed.isEmpty()){
            return new int[0];
        }
        String[] parts = trimmed.split(SEPARATOR);
        int[] numbers = new int[parts.length];
        for(int i = 0; i < parts.length; i++){
            numbers[i] = Integer.parseInt(parts[i]);
        }
        return numbers;
    }
}
