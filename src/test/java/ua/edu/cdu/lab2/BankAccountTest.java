package ua.edu.cdu.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тести класу BankAccount")
class BankAccountTest {

    private static final double DELTA = 1e-9;

    private BankAccount account;

    @BeforeEach
    void setUp() {
        // Arrange: перед кожним тестом — новий рахунок зі 100 грн
        account = new BankAccount("Шевченко О.О.", 100.0);
    }

    // ---------- позитивні сценарії ----------

    @Test
    @DisplayName("Поповнення збільшує баланс на суму поповнення")
    void depositIncreasesBalance() {
        account.deposit(50.0);

        assertEquals(150.0, account.getBalance(), DELTA);
    }

    @Test
    @DisplayName("Зняття зменшує баланс на суму зняття")
    void withdrawDecreasesBalance() {
        account.withdraw(30.0);

        assertEquals(70.0, account.getBalance(), DELTA);
    }

    @Test
    @DisplayName("Кілька операцій поспіль: перевірка стану рахунку через assertAll")
    void severalOperationsKeepAccountConsistent() {
        account.deposit(25.5);
        account.withdraw(10.5);

        assertAll("стан рахунку",
                () -> assertEquals("Шевченко О.О.", account.getOwner()),
                () -> assertEquals(115.0, account.getBalance(), DELTA),
                () -> assertTrue(account.getBalance() > 0));
    }

    // ---------- межові випадки ----------

    @Test
    @DisplayName("Межовий випадок: зняття всієї суми обнуляє баланс")
    void withdrawWholeBalanceGivesZero() {
        account.withdraw(100.0);

        assertEquals(0.0, account.getBalance(), DELTA);
    }

    @Test
    @DisplayName("Межовий випадок: мінімальне поповнення на 0.01")
    void minimalDepositIsAccepted() {
        account.deposit(0.01);

        assertEquals(100.01, account.getBalance(), DELTA);
    }

    @Test
    @DisplayName("Межовий випадок: новий рахунок без початкової суми має нульовий баланс")
    void newAccountHasZeroBalance() {
        BankAccount empty = new BankAccount("Тестовий клієнт");

        assertEquals(0.0, empty.getBalance(), DELTA);
    }

    // ---------- винятки ----------

    @Test
    @DisplayName("Зняття суми, більшої за баланс, кидає InsufficientFundsException")
    void withdrawMoreThanBalanceThrows() {
        InsufficientFundsException e = assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(100.01));

        assertTrue(e.getMessage().contains("Недостатньо коштів"));
        assertEquals(100.0, account.getBalance(), DELTA, "Баланс не має змінитися");
    }

    @Test
    @DisplayName("Від'ємна сума поповнення кидає IllegalArgumentException")
    void negativeDepositThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50.0));
    }

    @Test
    @DisplayName("Нульова сума поповнення кидає IllegalArgumentException")
    void zeroDepositThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
    }

    @Test
    @DisplayName("Від'ємний початковий баланс кидає IllegalArgumentException")
    void negativeInitialBalanceThrows() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("Клієнт", -1.0));
    }
}
