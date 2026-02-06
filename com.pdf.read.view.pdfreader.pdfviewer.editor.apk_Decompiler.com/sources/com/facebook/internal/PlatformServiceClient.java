package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class PlatformServiceClient implements ServiceConnection {
    @NotNull
    private final String applicationId;
    @NotNull
    private final Context context;
    @NotNull
    private final Handler handler;
    @Nullable
    private CompletedListener listener;
    @Nullable
    private final String nonce;
    private final int protocolVersion;
    private final int replyMessage;
    private final int requestMessage;
    private boolean running;
    @Nullable
    private Messenger sender;

    public interface CompletedListener {
        void completed(@Nullable Bundle bundle);
    }

    public PlatformServiceClient(@NotNull Context context2, int i, int i2, int i3, @NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(str, "applicationId");
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext != null ? applicationContext : context2;
        this.requestMessage = i;
        this.replyMessage = i2;
        this.applicationId = str;
        this.protocolVersion = i3;
        this.nonce = str2;
        this.handler = new Handler(this) {
            public final /* synthetic */ PlatformServiceClient HISPj7KHQ7;

            {
                this.HISPj7KHQ7 = r1;
            }

            public void handleMessage(@NotNull Message message) {
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    try {
                        C8255OooO0o0.OooOOO0(message, "message");
                        this.HISPj7KHQ7.Wja3o2vx62(message);
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, this);
                    }
                }
            }
        };
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        if (this.running) {
            this.running = false;
            CompletedListener completedListener = this.listener;
            if (completedListener != null) {
                completedListener.completed(bundle);
            }
        }
    }

    public final void Wja3o2vx62(Message message) {
        C8255OooO0o0.OooOOO0(message, "message");
        if (message.what == this.replyMessage) {
            Bundle data = message.getData();
            if (data.getString(NativeProtocol.STATUS_ERROR_TYPE) != null) {
                HISPj7KHQ7((Bundle) null);
            } else {
                HISPj7KHQ7(data);
            }
            try {
                this.context.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final void cancel() {
        this.running = false;
    }

    public abstract void eyd3OXAZgV(Bundle bundle);

    @Nullable
    public final String getNonce() {
        return this.nonce;
    }

    public void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        C8255OooO0o0.OooOOO0(iBinder, NotificationCompat.CATEGORY_SERVICE);
        this.sender = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString(NativeProtocol.EXTRA_APPLICATION_ID, this.applicationId);
        String str = this.nonce;
        if (str != null) {
            bundle.putString(NativeProtocol.EXTRA_NONCE, str);
        }
        eyd3OXAZgV(bundle);
        Message obtain = Message.obtain((Handler) null, this.requestMessage);
        obtain.arg1 = this.protocolVersion;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.handler);
        try {
            Messenger messenger = this.sender;
            if (messenger != null) {
                messenger.send(obtain);
            }
        } catch (RemoteException unused) {
            HISPj7KHQ7((Bundle) null);
        }
    }

    public void onServiceDisconnected(@NotNull ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        this.sender = null;
        try {
            this.context.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        HISPj7KHQ7((Bundle) null);
    }

    public final void setCompletedListener(@Nullable CompletedListener completedListener) {
        this.listener = completedListener;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0025, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean start() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.running     // Catch:{ all -> 0x0026 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            int r0 = r3.protocolVersion     // Catch:{ all -> 0x0026 }
            int r0 = com.facebook.internal.NativeProtocol.getLatestAvailableProtocolVersionForService(r0)     // Catch:{ all -> 0x0026 }
            r2 = -1
            if (r0 != r2) goto L_0x0013
            monitor-exit(r3)
            return r1
        L_0x0013:
            android.content.Context r0 = r3.context     // Catch:{ all -> 0x0026 }
            android.content.Intent r0 = com.facebook.internal.NativeProtocol.createPlatformServiceIntent(r0)     // Catch:{ all -> 0x0026 }
            if (r0 != 0) goto L_0x001c
            goto L_0x0024
        L_0x001c:
            r1 = 1
            r3.running = r1     // Catch:{ all -> 0x0026 }
            android.content.Context r2 = r3.context     // Catch:{ all -> 0x0026 }
            r2.bindService(r0, r3, r1)     // Catch:{ all -> 0x0026 }
        L_0x0024:
            monitor-exit(r3)
            return r1
        L_0x0026:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.PlatformServiceClient.start():boolean");
    }
}
