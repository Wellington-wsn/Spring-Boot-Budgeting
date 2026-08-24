package dio.budgeting.infrastructure.ia.gemini.tools;

import org.springframework.stereotype.Service;

@Service
public class GeminiSpeechService
        implements SpeechService {

    @Override
    public byte[] synthesize(String text) {

        // Gemini TTS

        return audio;
    }
}
