package com.dropbox.core.android;

import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;

public final class c extends SecureRandom {
    private static final byte[] a = e();

    public static class a extends Provider {
        public a() {
            super("LinuxPRNG", 1.0d, "A Linux-specific random number provider that uses /dev/urandom");
            put("SecureRandom.SHA1PRNG", b.class.getName());
            put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
        }
    }

    public static class b extends SecureRandomSpi {
        private static final File a = new File("/dev/urandom");

        /* renamed from: b  reason: collision with root package name */
        private static final Object f4059b = new Object();
        private static DataInputStream c;
        private static OutputStream d;
        private boolean e;

        private DataInputStream a() {
            DataInputStream dataInputStream;
            synchronized (f4059b) {
                if (c == null) {
                    try {
                        c = new DataInputStream(new FileInputStream(a));
                    } catch (IOException e2) {
                        throw new SecurityException("Failed to open " + a + " for reading", e2);
                    }
                }
                dataInputStream = c;
            }
            return dataInputStream;
        }

        private OutputStream b() throws IOException {
            OutputStream outputStream;
            synchronized (f4059b) {
                try {
                    if (d == null) {
                        d = new FileOutputStream(a);
                    }
                    outputStream = d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return outputStream;
        }

        public byte[] engineGenerateSeed(int i) {
            byte[] bArr = new byte[i];
            engineNextBytes(bArr);
            return bArr;
        }

        public void engineNextBytes(byte[] bArr) {
            DataInputStream a2;
            if (!this.e) {
                engineSetSeed(c.c());
            }
            try {
                synchronized (f4059b) {
                    a2 = a();
                }
                synchronized (a2) {
                    a2.readFully(bArr);
                }
            } catch (IOException e2) {
                throw new SecurityException("Failed to read from " + a, e2);
            }
        }

        public void engineSetSeed(byte[] bArr) {
            OutputStream b2;
            try {
                synchronized (f4059b) {
                    b2 = b();
                }
                b2.write(bArr);
                b2.flush();
            } catch (IOException unused) {
                try {
                    String simpleName = b.class.getSimpleName();
                    Log.w(simpleName, "Failed to mix seed into " + a);
                } catch (Throwable th) {
                    this.e = true;
                    throw th;
                }
            }
            this.e = true;
        }
    }

    private c() {
        super(new b(), new a());
    }

    public static SecureRandom a() {
        return new SecureRandom();
    }

    /* access modifiers changed from: private */
    public static byte[] c() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(System.currentTimeMillis());
            dataOutputStream.writeLong(System.nanoTime());
            dataOutputStream.writeInt(Process.myPid());
            dataOutputStream.writeInt(Process.myUid());
            dataOutputStream.write(a);
            dataOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new SecurityException("Failed to generate seed", e);
        }
    }

    private static String d() {
        try {
            return (String) Build.class.getField("SERIAL").get((Object) null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[] e() {
        StringBuilder sb = new StringBuilder();
        String str = Build.FINGERPRINT;
        if (str != null) {
            sb.append(str);
        }
        String d = d();
        if (d != null) {
            sb.append(d);
        }
        try {
            return sb.toString().getBytes(C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 encoding not supported");
        }
    }
}
