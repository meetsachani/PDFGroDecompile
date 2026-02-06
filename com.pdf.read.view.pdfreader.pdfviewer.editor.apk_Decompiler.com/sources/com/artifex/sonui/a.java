package com.artifex.sonui;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.security.keystore.KeyGenParameterSpec;
import com.artifex.solib.ConfigOptions;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;

public class a {
    private static final byte[] a = {1, 2, 3, 4, 5, 6};

    /* renamed from: b  reason: collision with root package name */
    private static a f3767b = null;
    private KeyguardManager c;
    /* access modifiers changed from: private */
    public boolean d;
    private boolean e;
    private ConfigOptions f;
    private int g;

    private void b() {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            if (instance.isKeyEntry("authorisation_key")) {
                instance.deleteEntry("authorisation_key");
            }
            KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            instance2.init(new KeyGenParameterSpec.Builder("authorisation_key", 3).setBlockModes(new String[]{"CBC"}).setUserAuthenticationRequired(true).setUserAuthenticationValidityDurationSeconds(this.f.v()).setEncryptionPaddings(new String[]{"PKCS7Padding"}).build());
            this.g = this.f.v();
            instance2.generateKey();
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException unused) {
        }
    }

    public int a() {
        return 101;
    }

    private void b(Activity activity) {
        if (!this.e) {
            Intent createConfirmDeviceCredentialIntent = this.c.createConfirmDeviceCredentialIntent((CharSequence) null, (CharSequence) null);
            if (createConfirmDeviceCredentialIntent != null) {
                this.e = true;
                activity.startActivityForResult(createConfirmDeviceCredentialIntent, 101);
                return;
            }
            throw new RuntimeException("No Screen Lock");
        }
    }

    public boolean a(int i, int i2, Intent intent, Activity activity) {
        if (i != 101) {
            return false;
        }
        this.e = false;
        this.f.u();
        return true;
    }

    public boolean a(Activity activity) {
        this.f.u();
        return true;
    }
}
