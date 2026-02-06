package com.apm.insight.b;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

public final class j {
    private static MessageQueue a;

    /* renamed from: b  reason: collision with root package name */
    private static Field f3170b;
    private static Field c;

    public static MessageQueue a() {
        if (a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                a = Looper.myQueue();
            } else {
                a = mainLooper.getQueue();
            }
        }
        return a;
    }

    public static Message a(MessageQueue messageQueue) {
        Field field = f3170b;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
                f3170b = declaredField;
                declaredField.setAccessible(true);
                return (Message) f3170b.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return (Message) field.get(messageQueue);
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    private static Message a(Message message) {
        Field field = c;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
                c = declaredField;
                declaredField.setAccessible(true);
                return (Message) c.get(message);
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return (Message) field.get(message);
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    private static JSONObject a(Message message, long j) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            Object obj = message.obj;
            if (obj != null) {
                jSONObject.put("obj", obj);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:16|17|18|19|20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0035, code lost:
        return r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x002c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONArray a(long r7) {
        /*
            android.os.MessageQueue r0 = a()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            monitor-enter(r0)     // Catch:{ all -> 0x0038 }
            android.os.Message r2 = a((android.os.MessageQueue) r0)     // Catch:{ all -> 0x0015 }
            if (r2 != 0) goto L_0x0017
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return r1
        L_0x0015:
            r7 = move-exception
            goto L_0x0036
        L_0x0017:
            r3 = 0
            r4 = r3
        L_0x0019:
            if (r2 == 0) goto L_0x0034
            r5 = 100
            if (r3 >= r5) goto L_0x0034
            int r3 = r3 + 1
            int r4 = r4 + 1
            org.json.JSONObject r5 = a(r2, r7)     // Catch:{ all -> 0x0015 }
            java.lang.String r6 = "id"
            r5.put(r6, r4)     // Catch:{ JSONException -> 0x002c }
        L_0x002c:
            r1.put(r5)     // Catch:{ all -> 0x0015 }
            android.os.Message r2 = a((android.os.Message) r2)     // Catch:{ all -> 0x0015 }
            goto L_0x0019
        L_0x0034:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return r1
        L_0x0036:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            throw r7     // Catch:{ all -> 0x0038 }
        L_0x0038:
            r7 = move-exception
            com.apm.insight.c.a()
            java.lang.String r8 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.j.a(long):org.json.JSONArray");
    }
}
