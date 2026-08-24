package dio.budgeting.infrastructure.ia.gemini.tools;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import com.google.genai.types.PrebuiltVoiceConfig;
import com.google.genai.types.SpeechConfig;
import com.google.genai.types.VoiceConfig;
import org.springframework.stereotype.Service;

@Service
public class GeminiSpeechService
        implements SpeechService {

    private final Client genAiClient;

    public GeminiSpeechService(Client genAiClient) {
        this.genAiClient = genAiClient;
    }

    @Override
    public byte[] synthesize(String text) {

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(
                    "O texto para síntese não pode ser vazio."
            );
        }

        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .responseModalities("AUDIO")
                        .speechConfig(
                                SpeechConfig.builder()
                                        .voiceConfig(
                                                VoiceConfig.builder()
                                                        .prebuiltVoiceConfig(
                                                                PrebuiltVoiceConfig
                                                                        .builder()
                                                                        .voiceName("Kore")
                                                                        .build()
                                                        )
                                                        .build()
                                        )
                                        .build()
                        )
                        .build();

        Content content =
                Content.fromParts(
                        Part.fromText(text)
                );

        GenerateContentResponse response =
                genAiClient.models.generateContent(
                        "gemini-3.1-flash-tts-preview",
                        content,
                        config
                );

        return response.parts()
                .stream()
                .filter(part -> part.inlineData().isPresent())
                .findFirst()
                .flatMap(part ->
                        part.inlineData().get().data()
                )
                .orElseThrow(() ->
                        new IllegalStateException(
                                "O Gemini não retornou áudio."
                        )
                );
    }
}