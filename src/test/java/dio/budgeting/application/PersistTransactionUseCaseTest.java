package dio.budgeting.application;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PersistTransactionUseCaseTest {

    private final TransactionRepository repository = mock(TransactionRepository.class);
    private final PersistTransactionUseCase useCase = new PersistTransactionUseCase(repository);

    @Test
    void shouldRejectZeroWithoutSaving() {
        var input = new PersistTransactionInput("Mercado", 0, Category.GROCERIES);

        var error = assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));

        assertEquals("O valor deve ser maior que zero", error.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void shouldRejectNegativeAmountWithoutSaving() {
        var input = new PersistTransactionInput("Mercado", -100, Category.GROCERIES);

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));

        verifyNoInteractions(repository);
    }

    @Test
    void shouldSavePositiveAmount() {
        var input = new PersistTransactionInput("Mercado", 100, Category.GROCERIES);
        when(repository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var output = useCase.execute(input);

        assertEquals("Mercado", output.description());
        verify(repository).save(argThat(transaction -> transaction.getAmount() == 100
                && transaction.getCategory() == Category.GROCERIES));
    }
}