import java.net.URI;
import java.net.http.*;
import java.nio.charset.StandardCharsets;

public class AI {

    public static String Analyze(String stock) throws Exception {

        final String Key = "";//Insert your own GrockAPI Key Here.

        String prompt = Formatter.formatAI(stock);

        String escapedPrompt = prompt.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");

        String json = """
        {
          "model": "openai/gpt-oss-20b",
          "reasoning_effort": "low",
          "max_completion_tokens": 800,
          "messages": [
            {
              "role": "system",
              "content": "Be brief. Answer in the same format, no dialogue, just straight output to be displayed."
            },
            {
              "role": "user",
              "content": "%s"
            }
          ]
        }
        """.formatted(escapedPrompt);

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://api.groq.com/openai/v1/chat/completions")).header("Authorization", "Bearer " + Key).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8)).build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return extractContent(response.body());
    }

    private static String extractContent(String jsonBody) {

        String marker = "\"content\":\"";

        int start = jsonBody.indexOf(marker);

        if (start == -1) return jsonBody;

        start += marker.length();

        StringBuilder builder = new StringBuilder();

        boolean escaping = false;

        for (int i = start; i < jsonBody.length(); i++) {

            char c = jsonBody.charAt(i);

            if (escaping) {

                switch (c) {

                    case 'n' -> builder.append('\n');

                    case 'r' -> builder.append('\r');

                    case 't' -> builder.append('\t');

                    case '"' -> builder.append('"');

                    case '\\' -> builder.append('\\');

                    default -> builder.append(c);
                }

                escaping = false;

            } else if (c == '\\') {

                escaping = true;

            } else if (c == '"') {

                break;

            } else {

                builder.append(c);
            }
        }
        return builder.toString();
    }
}
