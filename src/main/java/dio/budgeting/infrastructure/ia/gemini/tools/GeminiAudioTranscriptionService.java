package dio.budgeting.infrastructure.ia.gemini.tools;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class GeminiAudioTranscriptionService
        implements AudioTranscriptionService {

    @Override
    public String transcribe(Resource audio) {

        // Gemini Audio API

        return transcription;
    }
}
