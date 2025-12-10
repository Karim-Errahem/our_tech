package com.backendourtech.backendourtech.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.Message;
import com.backendourtech.backendourtech.Repository.MessageRepository;

@RestController
@RequestMapping("/api/messages")

public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {
        return ResponseEntity.ok(messageRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> getMessageById(@PathVariable Long id) {
        return messageRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Message>> getMessagesByUserId(@PathVariable Integer userId) {
        return ResponseEntity.ok(messageRepository.findByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<Message> createMessage(@RequestBody Map<String, Object> body) {
        Long userId = null;

        // Extract user id from payload:
        // - if payload.user is an object with id
        // - or if payload contains "userId" / "user_id" / "user" as number/string
        Object userObj = body.get("user");
        if (userObj instanceof Map) {
            Object idObj = ((Map<?,?>) userObj).get("id");
            if (idObj instanceof Number) {
                userId = ((Number) idObj).longValue();
            } else if (idObj instanceof String) {
                try { userId = Long.parseLong((String) idObj); } catch (NumberFormatException ignored) {}
            }
        } else if (userObj instanceof Number) {
            userId = ((Number) userObj).longValue();
        } else if (userObj instanceof String) {
            try { userId = Long.parseLong((String) userObj); } catch (NumberFormatException ignored) {}
        } else {
            // fallback keys
            Object uid = body.get("userId");
            if (uid == null) uid = body.get("user_id");
            if (uid instanceof Number) userId = ((Number) uid).longValue();
            else if (uid instanceof String) {
                try { userId = Long.parseLong((String) uid); } catch (NumberFormatException ignored) {}
            }
        }

        Message m = new Message();
        m.setUserId(userId);
        m.setName((String) body.get("name"));
        m.setEmail((String) body.get("email"));
        m.setNumber((String) body.get("number"));
        m.setMessage((String) body.get("message"));

        Message saved = messageRepository.save(m);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        if (messageRepository.existsById(id)) {
            messageRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
