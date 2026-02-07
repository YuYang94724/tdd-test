package org.example.test.adapater.stomp;

import org.springframework.messaging.simp.stomp.StompSession;

public interface SessionStatusListener {
    void onDisconnected(StompSession session);
}
