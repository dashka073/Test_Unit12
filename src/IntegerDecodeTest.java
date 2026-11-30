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
        assertEquals("Zero length string", e.getMessage());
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

    // 5. Префикс "0x"
    @Test
    void decodesHexWithLowerPrefix(){
        assertEquals(Integer.valueOf(31), Integer.decode("0x1F"));
    }

    // 6. Префикс "0X"
    @Test
    void decodesHexWithUpperPrefix(){
        assertEquals(Integer.valueOf(10), Integer.decode("0XA"));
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

    // 10. Восьмеричное число: ведущий ноль и дальше ещё цифры
    @Test
    void decodesOctal(){
        assertEquals(Integer.valueOf(8), Integer.decode("010"));
    }

    // 11. Знак в неправильном месте (после префикса)
    @Test
    void signInWrongPosition(){
        NumberFormatException e = assertThrows(NumberFormatException.class, () -> Integer.decode("0x-5"));
        assertEquals("Sign character in wrong position", e.getMessage());
    }

    // 12. Минимальное int: модуль не помещается в int, срабатывает catch
    @Test
    void decodesMinValue(){
        assertEquals(Integer.valueOf(Integer.MIN_VALUE), Integer.decode("-2147483648"));
    }
}