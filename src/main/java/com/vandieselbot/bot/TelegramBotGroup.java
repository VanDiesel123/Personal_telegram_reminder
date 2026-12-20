package com.vandieselbot.bot;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TelegramBotGroup {
    public String handle_reminder(String message, long chatID, int messageID, long userID) {
        if(message.startsWith("/repeat")){
            String content;
            content = message.substring("/repeat".length()).trim();
            int firstSpace = content.indexOf(" ");
            if (firstSpace == -1) {
            return "Використовуй формат /repeat HH:mm текст";
            }

            String time_text = content.substring(0, firstSpace);
            String reminder_text = content.substring(firstSpace +1).trim();
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            
            String userMention = "<a href=\"tg://user?id=" + userID + "\">Користувач</a>";

            try{
                LocalTime reminder_time = LocalTime.parse(time_text, formatter);
                String safeText = reminder_text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");

                return userMention + ", Нагадування прийнято: " + reminder_time + " --- " + safeText;
            } catch(Exception e){
                e.printStackTrace();
                return "Неправильний формат часу (Використовуй HH:mm)";
            }
        } else {
            return "Something was wrong!";
        }
    }
}
