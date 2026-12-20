package com.vandieselbot.bot;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TelegramBotPrivate{
    public String handle_reminder(String message, long chatID, int messageID){
        if(message.startsWith("/repeat")){
            String answer = "Твій запит зафіксовано!";
            String content;
            content = message.substring("/repeat".length()).trim();
            int firstSpace = content.indexOf(" ");
            String time_text = content.substring(0, firstSpace);
            String reminder_text = content.substring(firstSpace +1).trim();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            
            try{
                LocalTime reminder_time = LocalTime.parse(time_text, formatter);

                return "Нагадування прийнято: " + reminder_time + " --- " + reminder_text;
            } catch(Exception e){
                e.printStackTrace();
                return "Неправильний формат часу (Використовуй HH:mm)" + time_text;
            }
        } else {
            return "Something was wrong!";
        }
    }
}