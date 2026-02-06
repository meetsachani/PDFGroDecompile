package com.facebook.internal;

import android.content.Intent;
import com.facebook.CallbackManager;
import com.facebook.FacebookSdk;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CallbackManagerImpl implements CallbackManager {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<Integer, Callback> staticCallbacks = new HashMap();
    @NotNull
    private final Map<Integer, Callback> callbacks = new HashMap();

    public interface Callback {
        boolean onActivityResult(int i, @Nullable Intent intent);
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final Callback access$getStaticCallback(Companion companion, int i) {
            Callback callback;
            synchronized (companion) {
                callback = (Callback) CallbackManagerImpl.staticCallbacks.get(Integer.valueOf(i));
            }
            return callback;
        }

        public static final boolean access$runStaticCallback(Companion companion, int i, int i2, Intent intent) {
            Callback callback;
            synchronized (companion) {
                callback = (Callback) CallbackManagerImpl.staticCallbacks.get(Integer.valueOf(i));
            }
            if (callback != null) {
                return callback.onActivityResult(i2, intent);
            }
            return false;
        }

        public final synchronized void registerStaticCallback(int i, @NotNull Callback callback) {
            C8255OooO0o0.OooOOO0(callback, "callback");
            if (!CallbackManagerImpl.staticCallbacks.containsKey(Integer.valueOf(i))) {
                CallbackManagerImpl.staticCallbacks.put(Integer.valueOf(i), callback);
            }
        }
    }

    public enum RequestCodeOffset {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8),
        GamingFriendFinder(9),
        GamingGroupIntegration(10),
        Referral(11),
        GamingContextCreate(12),
        GamingContextSwitch(13),
        GamingContextChoose(14),
        TournamentShareDialog(15),
        TournamentJoinDialog(16);
        
        private final int offset;

        private RequestCodeOffset(int i) {
            this.offset = i;
        }

        public final int toRequestCode() {
            return FacebookSdk.getCallbackRequestCodeOffset() + this.offset;
        }
    }

    public static final synchronized void registerStaticCallback(int i, @NotNull Callback callback) {
        synchronized (CallbackManagerImpl.class) {
            Companion.registerStaticCallback(i, callback);
        }
    }

    public boolean onActivityResult(int i, int i2, @Nullable Intent intent) {
        Callback callback = this.callbacks.get(Integer.valueOf(i));
        return callback != null ? callback.onActivityResult(i2, intent) : Companion.access$runStaticCallback(Companion, i, i2, intent);
    }

    public final void registerCallback(int i, @NotNull Callback callback) {
        C8255OooO0o0.OooOOO0(callback, "callback");
        this.callbacks.put(Integer.valueOf(i), callback);
    }

    public final void unregisterCallback(int i) {
        this.callbacks.remove(Integer.valueOf(i));
    }
}
