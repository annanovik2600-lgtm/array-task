package com.example.arraytask.validator.impl;

import com.example.arraytask.validator.LineValidator;

public class LineValidatorImpl implements LineValidator {
    private static final String NUMBER = "-?\\d{1,9}";
    private static final String SEPARATOR = "(\\s*[,;]\\s*|\\s+[-\\u2013]\\s+|\\s+)";
    private static final String LINE = "\\s*" + NUMBER + "(" + SEPARATOR + NUMBER + ")*\\s*";

    @Override
    public boolean isValid(String line){
        if (line.isEmpty()){
            return false;
        }
        return line.isBlank() || line.matches(LINE);
    }
}
