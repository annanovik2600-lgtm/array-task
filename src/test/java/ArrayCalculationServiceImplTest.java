import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.arraytask.entity.IntArray;
import com.example.arraytask.service.ArrayCalculationService;
import java.util.Optional;

import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import org.junit.jupiter.api.Test;

public class ArrayCalculationServiceImplTest {

    @Test
    void findMinReturnsSmallestNumber() {
        ArrayCalculationService service = new ArrayCalculationServiceImpl();
        IntArray array = new IntArray(new int[] {1,2,3});

        Optional<Integer> actual = service.findMin(array);

        assertEquals(Optional.of(2), actual);
    }
}
