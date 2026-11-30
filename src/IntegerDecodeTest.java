import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class IntegerDecodeTest {
    // 1. Обычное десятичное число: нет знака, нет префикса
    @Test
    void decodesPlainDecimal(){
        assertEquals(Integer.valueOf(123), Integer.decode("123"));
    }

    // 2. Пустая строка
    @Test
    void emptyString(){
        NumberFormatException e = assertThrows(NumberFormatException.class, () -> Integer.decode(""));
        assertEquals("Строка нулевой длины", e.getMessage());
    }

    // 3. Знак минус
    @Test
    void decodesNegative(){
        assertEquals(Integer.valueOf(-42), Integer.decode("-42"));
    }

    // 4. Знак плюс
    @Test
    void decodesPlus(){
        assertEquals(Integer.valueOf(42), Integer.decode("+42"));
    }

    // 5. Префикс "Ox"
    @Test
    void decodesHexWithLowerPrefix(){
        assertEquals(Integer.valueOf(31), Integer.decode("Ox1F"));
    }

    // 6. Префикс "OX"
    @Test
    void decodesHexWithUpperPrefix(){
        assertEquals(Integer.valueOf(10), Integer.decode("OXA"));
    }

    // 7. Префикс "#"
    @Test
    void decodesHexWithHashPrefix(){
        assertEquals(Integer.valueOf(255), Integer.decode("#FF"));
    }

    // 8. Просто "0"
    @Test
    void decodesZero(){
        assertEquals(Integer.valueOf(0), Integer.decode("0"));
    }

    // 9. Неверные символы
    @Test
    void invalidChars(){
        assertThrows(NumberFormatException.class, () -> Integer.decode("abc"));
    }
}