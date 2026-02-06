package com.ping.abis.client.auth.oauth2;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.oO00O.C7259OooO;
import oOOO0O0O.oO0O0OOO.HISPj7KHQ7;
import oOOO0O0O.oO0O0OOO.Wja3o2vx62;
import oOOO0O0O.oO0Oo0Oo.C7908HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

public final class StoredCredential implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredCredential";
    private static final long serialVersionUID = 1;
    private String accessToken;
    private Long expirationTimeMilliseconds;
    private final Lock lock = new ReentrantLock();
    private String refreshToken;

    public StoredCredential() {
    }

    public static HISPj7KHQ7 getDefaultDataStore(Wja3o2vx62 wja3o2vx62) throws IOException {
        wja3o2vx62.HISPj7KHQ7();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoredCredential)) {
            return false;
        }
        StoredCredential storedCredential = (StoredCredential) obj;
        return C8258OooOO0.OooOOOo(getAccessToken(), storedCredential.getAccessToken()) && C8258OooOO0.OooOOOo(getRefreshToken(), storedCredential.getRefreshToken()) && C8258OooOO0.OooOOOo(getExpirationTimeMilliseconds(), storedCredential.getExpirationTimeMilliseconds());
    }

    public String getAccessToken() {
        this.lock.lock();
        try {
            return this.accessToken;
        } finally {
            this.lock.unlock();
        }
    }

    public Long getExpirationTimeMilliseconds() {
        this.lock.lock();
        try {
            return this.expirationTimeMilliseconds;
        } finally {
            this.lock.unlock();
        }
    }

    public String getRefreshToken() {
        this.lock.lock();
        try {
            return this.refreshToken;
        } finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getAccessToken(), getRefreshToken(), getExpirationTimeMilliseconds()});
    }

    public StoredCredential setAccessToken(String str) {
        this.lock.lock();
        try {
            this.accessToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setExpirationTimeMilliseconds(Long l) {
        this.lock.lock();
        try {
            this.expirationTimeMilliseconds = l;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setRefreshToken(String str) {
        this.lock.lock();
        try {
            this.refreshToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        C7259OooO oooO = new C7259OooO(StoredCredential.class.getClass().getSimpleName());
        oooO.HISPj7KHQ7(getAccessToken(), SDKConstants.PARAM_ACCESS_TOKEN);
        oooO.HISPj7KHQ7(getRefreshToken(), "refreshToken");
        oooO.HISPj7KHQ7(getExpirationTimeMilliseconds(), "expirationTimeMilliseconds");
        return oooO.toString();
    }

    public StoredCredential(C7908HISPj7KHQ7 hISPj7KHQ7) {
        throw null;
    }
}
