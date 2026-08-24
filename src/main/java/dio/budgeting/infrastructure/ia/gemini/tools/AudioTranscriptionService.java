package dio.budgeting.infrastructure.ia.gemini.tools;

import org.springframework.core.io.Resource;

public interface AudioTranscriptionService {
    String transcribe(Resource audio, String mimeType);

}
