package com.example.arraytask.reader.impl;

import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.reader.ArrayFileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ArrayFileReaderImpl implements ArrayFileReader{
    @Override
    public List<String> readLines(String path) throws ArrayException{
        Path file = Path.of(path);
        try{
            return Files.readAllLines(file);
        } catch (IOException e) {
            throw new ArrayException("Cannot read file: " + path, e);
        }
    }


}
