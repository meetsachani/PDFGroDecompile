package com.google.firebase.inappmessaging.internal.injection.modules;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import io.grpc.stub.HISPj7KHQ7;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oooo.C5437BsUTWEAMAI;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o00oOO.C5569OooO0oO;
import oOOO0O0O.oO0.BsUTWEAMAI;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7557OooO0o;
import oOOO0O0O.oO00ooOo.C7559OooO0oO;
import oOOO0O0O.oO00ooOo.C7588Oooo0o;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooOo.o0ooOOo;

@Module
public class GrpcClientModule {
    private final FirebaseApp firebaseApp;

    public GrpcClientModule(FirebaseApp firebaseApp2) {
        this.firebaseApp = firebaseApp2;
    }

    public static String getSignature(@NonNull PackageManager packageManager, @NonNull String str) {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            if (!(packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0)) {
                Signature signature = signatureArr[0];
                if (signature != null) {
                    return signatureDigest(signature);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    private static String signatureDigest(Signature signature) {
        try {
            return C5437BsUTWEAMAI.HISPj7KHQ7().SJowARcXwM().BsUTWEAMAI(MessageDigest.getInstance("SHA1").digest(signature.toByteArray()));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    @Provides
    public o0OO00O providesApiKeyHeaders() {
        C7588Oooo0o oooo0o = o0OO00O.HISPj7KHQ7;
        int i = o0ooOOo.HISPj7KHQ7;
        o00oO0O o00oo0o = new o00oO0O("X-Goog-Api-Key", oooo0o);
        o00oO0O o00oo0o2 = new o00oO0O("X-Android-Package", oooo0o);
        o00oO0O o00oo0o3 = new o00oO0O("X-Android-Cert", oooo0o);
        ? obj = new Object();
        String packageName = this.firebaseApp.getApplicationContext().getPackageName();
        obj.cWbN6pumKk(o00oo0o, this.firebaseApp.getOptions().getApiKey());
        obj.cWbN6pumKk(o00oo0o2, packageName);
        String signature = getSignature(this.firebaseApp.getApplicationContext().getPackageManager(), packageName);
        if (signature != null) {
            obj.cWbN6pumKk(o00oo0o3, signature);
        }
        return obj;
    }

    @Provides
    @FirebaseAppScope
    public C5569OooO0oO providesInAppMessagingSdkServingStub(C7553OooO00o oooO00o, o0OO00O o0oo00o) {
        List<C7557OooO0o> asList = Arrays.asList(new C7557OooO0o[]{new BsUTWEAMAI(o0oo00o)});
        C5505OooOOO0.OoooO0O(oooO00o, "channel");
        for (C7557OooO0o oooO0oO : asList) {
            oooO00o = new C7559OooO0oO(oooO00o, oooO0oO);
        }
        return HISPj7KHQ7.DxDJysLV5r(new C4456OooO0O0(13), oooO00o);
    }
}
