package com.vandieselbot;

import java.sql.Connection;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

import com.vandieselbot.bot.TelegramBot;
import com.vandieselbot.config.BotConfig;
import com.vandieselbot.database.DatabaseConnection;

public class Main {
    public static void main(String[] args) {

        try(Connection connection = DatabaseConnection.getConnect()){
            System.out.println("Everething is good and it works");
        }catch(Exception e){
            e.printStackTrace();
        }

        String token = BotConfig.BOT_TOKEN;
        TelegramBot bot = new TelegramBot(token);
        
        try(
        TelegramBotsLongPollingApplication bot_monitor = new TelegramBotsLongPollingApplication()
        ) {
            System.out.println(token == null);
            System.out.println(System.getenv("Token") == null);
            System.out.println(BotConfig.BOT_TOKEN == null);
        bot_monitor.registerBot(token, bot);
        Thread.currentThread().join();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
