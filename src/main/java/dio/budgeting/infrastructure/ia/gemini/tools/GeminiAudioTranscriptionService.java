package dio.budgeting.infrastructure.ia.gemini.tools;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class GeminiAudioTranscriptionService
        implements AudioTranscriptionService {

    private final Client genAiClient;

    public GeminiAudioTranscriptionService(Client genAiClient) {
        this.genAiClient = genAiClient;
    }

    @Override
    public String transcribe(
            Resource audio,
            String mimeType) {

        if (mimeType == null || mimeType.isBlank()) {
            throw new IllegalArgumentException(
                    "O tipo MIME do áudio não foi informado."
            );
        }

        try {
            byte[] audioBytes =
                    audio.getInputStream().readAllBytes();

            Content content = Content.fromParts(
                    Part.fromText(
                            """
                            Transcreva integralmente o áudio.
                            Retorne somente o texto transcrito,
                            sem explicações ou comentários.
                            """
                    ),
                    Part.fromBytes(
                            audioBytes,
                            mimeType
                    )
            );

            GenerateContentResponse response =
                    genAiClient.models.generateContent(
                            "gemini-2.5-flash",
                            content,
                            null
                    );

            String transcription = response.text();

            if (transcription == null ||
                    transcription.isBlank()) {

                throw new IllegalStateException(
                        "O Gemini não retornou uma transcrição."
                );
            }

            return transcription;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Não foi possível ler o arquivo de áudio.",
                    e
            );
        }
    }
}