import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import com.example.arraytask.entity.IntArray;
import org.junit.jupiter.api.Test;

public class IntArrayTest {
    private static final int[] NUMBERS = {3, 1, 2};

    @Test
    void getNumbersReturnsCopy(){
        IntArray array = new IntArray(NUMBERS);
        array.getNumbers()[0] = 100;
        assertArrayEquals(NUMBERS, array.getNumbers());
    }
}
