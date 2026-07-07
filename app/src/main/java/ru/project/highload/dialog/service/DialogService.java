package ru.project.highload.dialog.service;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.project.highload.dialog.client.DialogClient;
import ru.project.highload.dialog.domain.Message;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class DialogService {

    private final DialogClient dialogClient;
    private final MeterRegistry meterRegistry;

    public List<Message> findDialog(UUID targetUser) {
        return dialogClient.findDialogMessages(targetUser);
    }

    public void sendMessage(UUID to, String text) {
        if (text == null || text.isBlank()) {
            meterRegistry.counter("app_dialog_empty_text", "type", "empty_text_validation").increment();
            throw new IllegalArgumentException("Message text cannot be empty");
        }
        dialogClient.sendMessage(to, text);
    }
}
