package com.example.arraytask.reader;

import com.example.arraytask.exception.ArrayException;
import java.util.List;

public interface ArrayFileReader {
    List<String> readLines (String path) throws ArrayException;
}
