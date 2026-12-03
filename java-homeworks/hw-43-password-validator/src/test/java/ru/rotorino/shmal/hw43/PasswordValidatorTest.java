package ru.rotorino.shmal.hw43;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PasswordValidatorTest {
    private final PasswordValidator validator = new PasswordValidator();
    @Test void eightCharacters() { assertTrue(validator.isValid("Abcdef1g")); }
    @Test void longPassword() { assertTrue(validator.isValid("ABCdef123!@#")); }
    @Test void shortPassword() { assertFalse(validator.isValid("Abc123")); }
    @Test void noUppercase() { assertFalse(validator.isValid("abcdef12")); }
    @Test void noDigits() { assertFalse(validator.isValid("Abcdefgh")); }
    @Test void empty() { assertFalse(validator.isValid("")); }
    @Test void spaces() { assertFalse(validator.isValid("        ")); }
    @Test void nullPassword() { assertEquals("Password must not be null", assertThrows(IllegalArgumentException.class, () -> validator.isValid(null)).getMessage()); }
}
