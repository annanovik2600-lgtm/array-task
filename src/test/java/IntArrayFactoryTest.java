
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.exception.ArrayException;
import com.example.arraytask.factory.ArrayFactory;
import com.example.arraytask.factory.impl.IntArrayFactory;
import org.junit.jupiter.api.Test;

public class IntArrayFactoryTest {

    @Test
    void createArrayKeepsNumbers() throws ArrayException{
        ArrayFactory factory = new IntArrayFactory();
        int[] numbers = {1, 2, 3};

        IntArray array = factory.createArray(numbers);
        assertArrayEquals(numbers, array.getNumbers());
    }

    @Test
    void createArrayRejectsNull(){
        ArrayFactory factory = new IntArrayFactory();
        boolean wasError = false;

        try {
            factory.createArray(null);
        } catch (ArrayException e) {
            wasError = true;
        }

        assertTrue(wasError);
    }
}
