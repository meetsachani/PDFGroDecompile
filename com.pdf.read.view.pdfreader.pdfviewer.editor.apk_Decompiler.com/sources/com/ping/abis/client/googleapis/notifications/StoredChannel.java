package com.ping.abis.client.googleapis.notifications;

import java.io.IOException;
import java.io.Serializable;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.oO00O.C7259OooO;
import oOOO0O0O.oO0O0OOO.HISPj7KHQ7;
import oOOO0O0O.oO0O0OOO.Wja3o2vx62;

public final class StoredChannel implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredChannel";
    private static final long serialVersionUID = 1;
    private String clientToken;
    private Long expiration;
    private final String id;
    private final Lock lock;
    private final UnparsedNotificationCallback notificationCallback;
    private String topicId;

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback) {
        this(unparsedNotificationCallback, UUID.randomUUID().toString());
    }

    public static HISPj7KHQ7 getDefaultDataStore(Wja3o2vx62 wja3o2vx62) throws IOException {
        wja3o2vx62.HISPj7KHQ7();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoredChannel)) {
            return false;
        }
        return getId().equals(((StoredChannel) obj).getId());
    }

    public String getClientToken() {
        this.lock.lock();
        try {
            return this.clientToken;
        } finally {
            this.lock.unlock();
        }
    }

    public Long getExpiration() {
        this.lock.lock();
        try {
            return this.expiration;
        } finally {
            this.lock.unlock();
        }
    }

    public String getId() {
        this.lock.lock();
        try {
            return this.id;
        } finally {
            this.lock.unlock();
        }
    }

    public UnparsedNotificationCallback getNotificationCallback() {
        this.lock.lock();
        try {
            return this.notificationCallback;
        } finally {
            this.lock.unlock();
        }
    }

    public String getTopicId() {
        this.lock.lock();
        try {
            return this.topicId;
        } finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public StoredChannel setClientToken(String str) {
        this.lock.lock();
        try {
            this.clientToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setExpiration(Long l) {
        this.lock.lock();
        try {
            this.expiration = l;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setTopicId(String str) {
        this.lock.lock();
        try {
            this.topicId = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredChannel store(HISPj7KHQ7 hISPj7KHQ7) throws IOException {
        this.lock.lock();
        try {
            getId();
            hISPj7KHQ7.HISPj7KHQ7();
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        C7259OooO oooO = new C7259OooO(StoredChannel.class.getClass().getSimpleName());
        oooO.HISPj7KHQ7(getNotificationCallback(), "notificationCallback");
        oooO.HISPj7KHQ7(getClientToken(), "clientToken");
        oooO.HISPj7KHQ7(getExpiration(), "expiration");
        oooO.HISPj7KHQ7(getId(), "id");
        oooO.HISPj7KHQ7(getTopicId(), "topicId");
        return oooO.toString();
    }

    public StoredChannel store(Wja3o2vx62 wja3o2vx62) throws IOException {
        getDefaultDataStore(wja3o2vx62);
        return store((HISPj7KHQ7) null);
    }

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback, String str) {
        this.lock = new ReentrantLock();
        unparsedNotificationCallback.getClass();
        this.notificationCallback = unparsedNotificationCallback;
        str.getClass();
        this.id = str;
    }
}
