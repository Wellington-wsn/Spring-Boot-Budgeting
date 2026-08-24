package dio.budgeting.infrastructure.ia.gemini.tools;

import io.opencensus.resource.Resource;

public interface AudioTranscriptionService {
    String transcribe(Resource audio);

}
