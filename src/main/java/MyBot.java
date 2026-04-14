import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramWebhookBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.webapp.WebAppInfo;

import java.util.List;

@Component
public class MyBot extends TelegramWebhookBot {

    @Value("${BOT_TOKEN}")
    private String token;

    @Value("${BOT_USERNAME}")
    private String username;

    @Override
    public SendMessage onWebhookUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {

            String text = update.getMessage().getText();
            String chatId = update.getMessage().getChatId().toString();

            if ("/start".equals(text)) {

                InlineKeyboardButton btn = new InlineKeyboardButton();
                btn.setText("🚀 Открыть WebApp");
                btn.setWebApp(new WebAppInfo("https://foxe.life"));

                InlineKeyboardMarkup kb = new InlineKeyboardMarkup();
                kb.setKeyboard(List.of(List.of(btn)));

                return SendMessage.builder()
                        .chatId(chatId)
                        .text("Добро пожаловать! Нажми кнопку 👇")
                        .replyMarkup(kb)
                        .build();
            }
        }

        return null;
    }

    @Override
    public String getBotUsername() { return username; }

    @Override
    public String getBotToken() { return token; }

    @Override
    public String getBotPath() { return "/bot"; }
}
