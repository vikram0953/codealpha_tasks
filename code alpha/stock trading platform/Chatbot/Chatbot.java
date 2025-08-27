import java.util.HashMap;
import java.util.Map;

public class ChatBot {

    private Map<String, String> faqResponses;

    public ChatBot() {
        faqResponses = new HashMap<>();
        // Add some sample FAQs
        faqResponses.put("hello", "Hello! How can I help you today?");
        faqResponses.put("how are you", "I'm a bot, but I'm doing great! Thanks for asking.");
        faqResponses.put("what is your name", "I'm your friendly Java chatbot.");
        faqResponses.put("booking", "You can book a hotel room by going to the booking section.");
        faqResponses.put("cancel reservation", "To cancel a reservation, please provide your booking ID.");
        faqResponses.put("payment", "Payments are securely processed through our system.");
        faqResponses.put("thank you", "You're welcome! Let me know if you have any other questions.");
    }

    public String getResponse(String input) {
        input = input.toLowerCase().trim();

        // Simple pattern matching to find a response
        for (String key : faqResponses.keySet()) {
            if (input.contains(key)) {
                return faqResponses.get(key);
            }
        }

        return "Sorry, I didn't understand that. Can you please rephrase?";
    }
}


