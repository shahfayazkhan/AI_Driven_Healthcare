package com.healthcare.triage.controller;

import com.healthcare.triage.dto.TelegramConfigDto;
import com.healthcare.triage.service.TelegramNotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/telegram")
@Tag(name = "Telegram Reminders", description = "Telegram Bot API Integration & Message Test Endpoints")
public class TelegramController {

    private static final Logger log = LoggerFactory.getLogger(TelegramController.class);

    private final TelegramNotificationService telegramNotificationService;

    public TelegramController(TelegramNotificationService telegramNotificationService) {
        this.telegramNotificationService = telegramNotificationService;
    }

    @PostMapping("/test")
    @Operation(summary = "Test Telegram Bot Notification", description = "Dispatches a custom test message to a specified Telegram Chat ID using Telegram Bot API.")
    public ResponseEntity<Map<String, Object>> testTelegramMessage(@RequestBody TelegramConfigDto dto) {
        String message = dto.getCustomMessage() != null ? dto.getCustomMessage() : 
                "🔔 *Healthcare Triage Notification Test*\n\nYour Telegram integration for medical appointment reminders is operational.";
        
        boolean success = telegramNotificationService.sendCustomReminder(dto.getChatId(), message);
        return ResponseEntity.ok(Map.of(
                "success", success,
                "chatId", dto.getChatId() != null ? dto.getChatId() : "default",
                "message", success ? "Notification dispatched to Telegram API successfully!" : "Failed to dispatch message (check bot token & chat ID)"
        ));
    }
}
