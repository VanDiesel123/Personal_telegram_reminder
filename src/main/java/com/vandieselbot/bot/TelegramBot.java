package com.vandieselbot.bot;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.DefaultLongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class TelegramBot extends DefaultLongPollingUpdateConsumer {
    
        public final String token;
        private final TelegramClient telegramClient;

        public TelegramBot(String token){
            this.token = token;
            this.telegramClient = new OkHttpTelegramClient(token);
        }

    @Override
    public void consume(Update update){
        if(update.hasMessage()){
            Message message = update.getMessage();
            Long chatId = message.getChatId();
            if(message.hasText()){
                String text = message.getText();
                if(text.equals("/start")){
                    SendMessage answer = new SendMessage(chatId.toString(), "Wsp my friend!");
                    try{
                    telegramClient.execute(answer);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    System.out.println("Wsp my friend!");
                } else if (text.startsWith("/repeat")){

                    if (message.isUserMessage()){
                    TelegramBotPrivate telegramBotPrivate = new TelegramBotPrivate();
                    String reply = telegramBotPrivate.handle_reminder(text, chatId, message.getMessageId());
                    SendMessage answer = new SendMessage(chatId.toString(), reply);
                    try{
                    telegramClient.execute(answer);
                    }catch(Exception e){
                        e.printStackTrace();
                        }
                    }else if (message.isGroupMessage() || message.isSuperGroupMessage()){
                        TelegramBotGroup telegramBotGroup = new TelegramBotGroup();
                        String reply = telegramBotGroup.handle_reminder(text, chatId, message.getMessageId(), message.getFrom().getId());
                        SendMessage answer = new SendMessage(chatId.toString(), reply);
                        answer.setParseMode("HTML");
                        try{
                    telegramClient.execute(answer);
                    }catch(Exception e){
                        e.printStackTrace();
                        }
                    }
                }
            }
        }
    }
}