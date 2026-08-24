package dio.budgeting.infrastructure.ia.gemini.tools;

import dio.budgeting.application.PersistTransactionUseCase;
import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class TransactionTools {

    private final PersistTransactionUseCase persistTransactionUseCase;

    public TransactionTools(
            PersistTransactionUseCase persistTransactionUseCase) {

        this.persistTransactionUseCase =
                persistTransactionUseCase;
    }

    private Category convertCategory(String category) {

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                    "Categoria não informada"
            );
        }

        try {
            return Category.valueOf(
                    category.trim().toUpperCase()
            );
        } catch (IllegalArgumentException exception) {

            throw new IllegalArgumentException(
                    "Categoria inválida: " + category,
                    exception
            );
        }
    }

    @Tool(
            description = """
            Registra uma transação financeira.
            Use quando o usuário informar um gasto,
            pagamento ou despesa que deve ser registrada.
            O valor deve ser informado em centavos.
            Exemplo: R$ 40,00 = 4000 centavos.
            """
    )
    public String registerTransaction(

            @ToolParam(
                    description = "Descrição do gasto"
            )
            String description,

            @ToolParam(
                    description = "Valor do gasto em centavos. " +
                            "Exemplo: R$ 40,00 = 4000."
            )
            long amount,

            @ToolParam(
                    description = """
                    Categoria da transação.
                    Use somente uma destas categorias:
                    FOOD = alimentação, comida ou supermercado;
                    TRANSPORT = transporte, combustível ou passagem;
                    ENTERTAINMENT = lazer ou entretenimento;
                    HEALTH = saúde, medicamentos ou consultas;
                    OTHER = qualquer gasto que não se enquadre nas categorias anteriores.
                    """
            )
            String category) {

        Category convertedCategory =
                convertCategory(category);

        var input = new PersistTransactionInput(
                description,
                amount,
                convertedCategory
        );

        persistTransactionUseCase.execute(input);

        return "Transação registrada com sucesso.";
    }
}