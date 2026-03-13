package com.spantag.chatWebsocket.controller;

import com.spantag.chatWebsocket.dto.ChatMessageDTO;
import com.spantag.chatWebsocket.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatRestController {

    private final ChatService chatService;

    public ChatRestController(ChatService chatService) {
		super();
		this.chatService = chatService;
	}

	/** GET /api/rooms/{room}/history — last 50 messages, oldest-first */
    @GetMapping("/rooms/{room}/history")
    public ResponseEntity<List<ChatMessageDTO>> history(@PathVariable String room) {
        return ResponseEntity.ok(chatService.getHistory(room));
    }

    /** GET /api/rooms/{room}/history?after=<epochMs> — load-more pagination */
    @GetMapping(value = "/rooms/{room}/history", params = "after")
    public ResponseEntity<List<ChatMessageDTO>> historyAfter(
            @PathVariable String room, @RequestParam long after) {
        return ResponseEntity.ok(chatService.getHistoryAfter(room, Instant.ofEpochMilli(after)));
    }

    /** GET /api/health */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "nexus-chat"));
    }
}
