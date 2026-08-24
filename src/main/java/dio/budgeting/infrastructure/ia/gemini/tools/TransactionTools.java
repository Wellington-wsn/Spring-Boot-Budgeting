package dio.budgeting.infrastructure.ia.gemini.tools;

import dio.budgeting.application.PersistTransactionUseCase;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TransactionTools {

    private final PersistTransactionUseCase persistTransactionUseCase;

    public TransactionTools(
            PersistTransactionUseCase persistTransactionUseCase) {

        this.persistTransactionUseCase =
                persistTransactionUseCase;
    }

    @Tool(
            description = """
        Registra uma transação financeira.

        Use quando o usuário informar que realizou
        um gasto ou pagamento.
        """
    )
    public String registerTransaction(
            BigDecimal amount,
            String description,
            String category) {

        // converter category

        // criar PersistTransactionInput

        // executar Use Case

        // retornar resultado
    }
}
