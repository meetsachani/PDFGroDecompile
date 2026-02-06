package oOOO0O0O.oO0OoOo0;

import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;
import oOOO0O0O.oO0oOOOo.C8287eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9558OooO;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9565OooO0oO;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoOo0.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C7973OyIbF7L6XB {
    private static final byte[] AES_SALT = {115, 65, 108, 84};
    private static final short DEFAULT_KEY_LENGTH = 40;
    public short HISPj7KHQ7 = DEFAULT_KEY_LENGTH;
    public byte[] Wja3o2vx62;
    private C7968HISPj7KHQ7 currentAccessPermission = null;
    private SecureRandom customSecureRandom;
    private boolean decryptMetadata;
    private final Set<C9574Wja3o2vx62> objects = Collections.newSetFromMap(new IdentityHashMap());
    private C7967DxDJysLV5r protectionPolicy;
    private final C7975SJowARcXwM rc4 = new C7975SJowARcXwM();
    private C9559OooO00o streamFilterName;
    private C9559OooO00o stringFilterName;
    private boolean useAES;

    public final void BsUTWEAMAI(byte[] bArr, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream) {
        this.rc4.HISPj7KHQ7(bArr);
        C7975SJowARcXwM sJowARcXwM = this.rc4;
        sJowARcXwM.getClass();
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = byteArrayInputStream.read(bArr2);
            if (read != -1) {
                for (int i = 0; i < read; i++) {
                    sJowARcXwM.Wja3o2vx62(bArr2[i], outputStream);
                }
            } else {
                return;
            }
        }
    }

    public final void DxDJysLV5r(long j, long j2, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream, boolean z) {
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        OutputStream outputStream2 = outputStream;
        boolean z2 = z;
        if (!this.useAES || this.Wja3o2vx62.length != 32) {
            byte[] bArr = this.Wja3o2vx62;
            int length = bArr.length;
            int i = length + 5;
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[length] = (byte) ((int) (j & 255));
            String str = "AES";
            bArr2[length + 1] = (byte) ((int) ((j >> 8) & 255));
            bArr2[length + 2] = (byte) ((int) ((j >> 16) & 255));
            bArr2[length + 3] = (byte) ((int) (j2 & 255));
            bArr2[length + 4] = (byte) ((int) ((j2 >> 8) & 255));
            MessageDigest OooOOO = OooO0O0.OooOOO();
            OooOOO.update(bArr2);
            if (this.useAES) {
                OooOOO.update(AES_SALT);
            }
            byte[] digest = OooOOO.digest();
            int min = Math.min(i, 16);
            byte[] bArr3 = new byte[min];
            System.arraycopy(digest, 0, bArr3, 0, min);
            if (this.useAES) {
                byte[] bArr4 = new byte[16];
                if (OyIbF7L6XB(z2, bArr4, byteArrayInputStream2, outputStream2)) {
                    try {
                        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        instance.init(z2 ? 2 : 1, new SecretKeySpec(bArr3, str), new IvParameterSpec(bArr4));
                        byte[] bArr5 = new byte[256];
                        while (true) {
                            int read = byteArrayInputStream2.read(bArr5);
                            if (read == -1) {
                                break;
                            }
                            byte[] update = instance.update(bArr5, 0, read);
                            if (update != null) {
                                outputStream2.write(update);
                            }
                        }
                        outputStream2.write(instance.doFinal());
                    } catch (GeneralSecurityException e) {
                        throw new IOException(e);
                    }
                }
            } else {
                BsUTWEAMAI(bArr3, byteArrayInputStream2, outputStream2);
            }
        } else {
            byte[] bArr6 = new byte[16];
            if (OyIbF7L6XB(z2, bArr6, byteArrayInputStream2, outputStream2)) {
                try {
                    byte[] bArr7 = this.Wja3o2vx62;
                    Cipher instance2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    instance2.init(z2 ? 2 : 1, new SecretKeySpec(bArr7, "AES"), new IvParameterSpec(bArr6));
                    CipherInputStream cipherInputStream = new CipherInputStream(byteArrayInputStream2, instance2);
                    try {
                        C4651Wja3o2vx62.OooOOOO(cipherInputStream, outputStream2);
                    } catch (IOException e2) {
                        IOException iOException = e2;
                        if (iOException.getCause() instanceof GeneralSecurityException) {
                            Log.d("PdfBox-Android", "A GeneralSecurityException occurred when decrypting some stream data", iOException);
                        } else {
                            throw iOException;
                        }
                    } catch (Throwable th) {
                        cipherInputStream.close();
                        throw th;
                    }
                    cipherInputStream.close();
                } catch (GeneralSecurityException e3) {
                    throw new IOException(e3);
                }
            }
        }
        outputStream.flush();
    }

    public final void HISPj7KHQ7(C9574Wja3o2vx62 wja3o2vx62, long j, long j2) {
        if (wja3o2vx62 instanceof C9558OooO) {
            if (!this.objects.contains(wja3o2vx62)) {
                this.objects.add(wja3o2vx62);
                C9558OooO oooO = (C9558OooO) wja3o2vx62;
                if (!C9559OooO00o.o000o0oo.equals(this.stringFilterName)) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(oooO.OooOOOo());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        DxDJysLV5r(j, j2, byteArrayInputStream, byteArrayOutputStream, true);
                        oooO.Oooo000(byteArrayOutputStream.toByteArray());
                    } catch (IOException e) {
                        Log.e("PdfBox-Android", "Failed to decrypt COSString of length " + oooO.OooOOOo().length + " in object " + j + ": " + e.getMessage());
                    }
                }
            }
        } else if (wja3o2vx62 instanceof C9566OooO0oo) {
            if (!this.objects.contains(wja3o2vx62)) {
                this.objects.add(wja3o2vx62);
                eyd3OXAZgV((C9566OooO0oo) wja3o2vx62, j, j2);
            }
        } else if (wja3o2vx62 instanceof C9556DxDJysLV5r) {
            Wja3o2vx62((C9556DxDJysLV5r) wja3o2vx62, j, j2);
        } else if (wja3o2vx62 instanceof C9557HISPj7KHQ7) {
            C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) wja3o2vx62;
            for (int i = 0; i < hISPj7KHQ7.size(); i++) {
                HISPj7KHQ7(hISPj7KHQ7.Oooo0o0(i), j, j2);
            }
        }
    }

    public abstract void OooO00o(C7978eyd3OXAZgV eyd3oxazgv, C9557HISPj7KHQ7 hISPj7KHQ7, SJowARcXwM sJowARcXwM);

    public final void OooO0O0(boolean z) {
        this.useAES = z;
    }

    public final void OooO0OO(C7968HISPj7KHQ7 hISPj7KHQ7) {
        this.currentAccessPermission = hISPj7KHQ7;
    }

    public final void OooO0Oo(boolean z) {
        this.decryptMetadata = z;
    }

    public final void OooO0o(C9559OooO00o oooO00o) {
        this.stringFilterName = oooO00o;
    }

    public final void OooO0o0(C9559OooO00o oooO00o) {
        this.streamFilterName = oooO00o;
    }

    public final boolean OyIbF7L6XB(boolean z, byte[] bArr, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream) {
        if (z) {
            int length = bArr.length;
            while (length > 0) {
                int read = byteArrayInputStream.read(bArr, bArr.length - length, length);
                if (read < 0) {
                    break;
                }
                length -= read;
            }
            int length2 = (int) ((long) (bArr.length - length));
            if (length2 == 0) {
                return false;
            }
            if (length2 == bArr.length) {
                return true;
            }
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(length2, "AES initialization vector not fully read: only ", " bytes read instead of ");
            OooOO0.append(bArr.length);
            throw new IOException(OooOO0.toString());
        }
        SecureRandom secureRandom = this.customSecureRandom;
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        secureRandom.nextBytes(bArr);
        outputStream.write(bArr);
        return true;
    }

    public final void R7N8DF4OVS(byte[] bArr, byte[] bArr2, ByteArrayOutputStream byteArrayOutputStream) {
        this.rc4.HISPj7KHQ7(bArr);
        C7975SJowARcXwM sJowARcXwM = this.rc4;
        sJowARcXwM.getClass();
        for (byte Wja3o2vx622 : bArr2) {
            sJowARcXwM.Wja3o2vx62(Wja3o2vx622, byteArrayOutputStream);
        }
    }

    public final boolean SJowARcXwM() {
        return this.decryptMetadata;
    }

    public final void Wja3o2vx62(C9556DxDJysLV5r dxDJysLV5r, long j, long j2) {
        if (dxDJysLV5r.o0Oo0oo(C9559OooO00o.o000O0O) == null) {
            C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(C9559OooO00o.o00OO0);
            boolean z = C9559OooO00o.o00O0o.equals(o000oOoO) || C9559OooO00o.o000Oo0o.equals(o000oOoO) || ((dxDJysLV5r.o000oOoO(C9559OooO00o.o000O0Oo) instanceof C9558OooO) && (dxDJysLV5r.o000oOoO(C9559OooO00o.o000) instanceof C9557HISPj7KHQ7));
            for (Map.Entry entry : dxDJysLV5r.o0000OO0.entrySet()) {
                if (!z || !C9559OooO00o.o000O0Oo.equals(entry.getKey())) {
                    C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) entry.getValue();
                    if ((wja3o2vx62 instanceof C9558OooO) || (wja3o2vx62 instanceof C9557HISPj7KHQ7) || (wja3o2vx62 instanceof C9556DxDJysLV5r)) {
                        HISPj7KHQ7(wja3o2vx62, j, j2);
                    }
                }
            }
        }
    }

    public final C7968HISPj7KHQ7 cWbN6pumKk() {
        return this.currentAccessPermission;
    }

    public final void eyd3OXAZgV(C9566OooO0oo oooO0oo, long j, long j2) {
        if (!C9559OooO00o.o000o0oo.equals(this.streamFilterName)) {
            C9559OooO00o Oooo0o0 = oooO0oo.Oooo0o0(C9559OooO00o.o00OO0);
            if ((this.decryptMetadata || !C9559OooO00o.o00O0000.equals(Oooo0o0)) && !C9559OooO00o.o00OO.equals(Oooo0o0)) {
                if (C9559OooO00o.o00O0000.equals(Oooo0o0)) {
                    C8287eyd3OXAZgV o0000o0 = oooO0oo.o0000o0();
                    int i = 10;
                    byte[] bArr = new byte[10];
                    while (i > 0) {
                        int read = o0000o0.read(bArr, 10 - i, i);
                        if (read < 0) {
                            break;
                        }
                        i -= read;
                    }
                    o0000o0.close();
                    if (Arrays.equals(bArr, "<?xpacket ".getBytes(C7421HISPj7KHQ7.DxDJysLV5r))) {
                        Log.w("PdfBox-Android", "Metadata is not encrypted, but was expected to be");
                        Log.w("PdfBox-Android", "Read PDF specification about EncryptMetadata (default value: true)");
                        return;
                    }
                }
                Wja3o2vx62(oooO0oo, j, j2);
                C8287eyd3OXAZgV o0000o02 = oooO0oo.o0000o0();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C4651Wja3o2vx62.OooOOOO(o0000o02, byteArrayOutputStream);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                C9565OooO0oO o0000o0O = oooO0oo.o0000o0O();
                try {
                    DxDJysLV5r(j, j2, byteArrayInputStream, o0000o0O, true);
                    o0000o0O.close();
                } catch (IOException e) {
                    Log.e("PdfBox-Android", e.getClass().getSimpleName() + " thrown when decrypting object " + j + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + j2 + " obj");
                    throw e;
                } catch (Throwable th) {
                    o0000o0O.close();
                    throw th;
                }
            }
        }
    }
}
