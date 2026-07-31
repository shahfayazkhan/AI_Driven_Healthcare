package com.healthcare.triage.dto;

public class TelegramConfigDto {
    private Boolean enabled;
    private String botToken;
    private String chatId;
    private String customMessage;
    private Long appointmentId;

    public TelegramConfigDto() {}

    public TelegramConfigDto(Boolean enabled, String botToken, String chatId, String customMessage, Long appointmentId) {
        this.enabled = enabled;
        this.botToken = botToken;
        this.chatId = chatId;
        this.customMessage = customMessage;
        this.appointmentId = appointmentId;
    }

    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }

    public String getBotToken() { return botToken; }
    public void setBotToken(String botToken) { this.botToken = botToken; }

    public String getChatId() { return chatId; }
    public void setChatId(String chatId) { this.chatId = chatId; }

    public String getCustomMessage() { return customMessage; }
    public void setCustomMessage(String customMessage) { this.customMessage = customMessage; }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public static TelegramConfigDtoBuilder builder() { return new TelegramConfigDtoBuilder(); }

    public static class TelegramConfigDtoBuilder {
        private Boolean enabled;
        private String botToken;
        private String chatId;
        private String customMessage;
        private Long appointmentId;

        public TelegramConfigDtoBuilder enabled(Boolean enabled) { this.enabled = enabled; return this; }
        public TelegramConfigDtoBuilder botToken(String botToken) { this.botToken = botToken; return this; }
        public TelegramConfigDtoBuilder chatId(String chatId) { this.chatId = chatId; return this; }
        public TelegramConfigDtoBuilder customMessage(String customMessage) { this.customMessage = customMessage; return this; }
        public TelegramConfigDtoBuilder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }

        public TelegramConfigDto build() {
            return new TelegramConfigDto(enabled, botToken, chatId, customMessage, appointmentId);
        }
    }
}
