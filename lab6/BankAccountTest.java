package lab6;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BankAccountTest {
    private BankAccount account = new BankAccount("105", 500);

    @Test
    void initialBalance() {
        assertEquals(0f, new BankAccount("106").getBalance());
        assertEquals(500f, account.getBalance());
    }

    @Test
    void negativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("107", -1));
    }

    @Test
    void depositAndWithdraw() {
        account.deposit(50.5f);
        assertEquals(550.5f, account.getBalance());
        account.withdraw(100);
        assertEquals(450.5f, account.getBalance());
    }

    @Test
    void withdrawAll() {
        account.withdraw(500);
        assertEquals(0f, account.getBalance());
    }

    @ParameterizedTest
    @ValueSource(floats = {0, -10, Float.NaN, Float.POSITIVE_INFINITY})
    void wrongAmount(float amount) {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(amount));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(amount));
        assertEquals(500f, account.getBalance());
    }

    @Test
    void notEnoughMoney() {
        Notifier sms = mock(Notifier.class);
        account.setNotifier(sms);
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(501));
        assertEquals("Insufficient funds", error.getMessage());
        assertEquals(500f, account.getBalance());
        verifyNoInteractions(sms);
    }

    @Test
    void notifications() {
        Notifier sms = mock(Notifier.class);
        account.setNotifier(sms);
        account.deposit(200);
        account.withdraw(50);
        verify(sms).send("105", 700);
        verify(sms).send("105", 650);
        verifyNoMoreInteractions(sms);
    }
}
