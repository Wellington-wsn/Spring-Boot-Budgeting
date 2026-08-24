package dio.budgeting.infrastructure.ia.gemini.tools;

public interface SpeechService {

    byte[] synthesize(String text);
}
