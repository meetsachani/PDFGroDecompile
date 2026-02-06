package oOOO0O0O.o00O00oO;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.facebook.R7N8DF4OVS;
import com.facebook.gamingservices.Wja3o2vx62;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00oO.OooO00o  reason: case insensitive filesystem */
public final class C2014OooO00o {
    /* access modifiers changed from: private */
    public SJowARcXwM audioAttributes;
    private C2010BsUTWEAMAI audioCapabilities;
    private final C2059cWbN6pumKk audioDeviceCallback;
    /* access modifiers changed from: private */
    public final Context context;
    private final C2057SJowARcXwM externalSurroundSoundSettingObserver;
    private final Handler handler;
    private final BroadcastReceiver hdmiAudioPlugBroadcastReceiver;
    private final C2055OyIbF7L6XB listener;
    private boolean registered;
    /* access modifiers changed from: private */
    public C2015OooO0O0 routedDevice;

    public C2014OooO00o(Context context2, Wja3o2vx62 wja3o2vx62, SJowARcXwM sJowARcXwM, C2015OooO0O0 oooO0O0) {
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext;
        this.listener = wja3o2vx62;
        this.audioAttributes = sJowARcXwM;
        this.routedDevice = oooO0O0;
        int i = C1919OooOo0o.HISPj7KHQ7;
        Looper myLooper = Looper.myLooper();
        C2057SJowARcXwM sJowARcXwM2 = null;
        Handler handler2 = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper, (Handler.Callback) null);
        this.handler = handler2;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        this.audioDeviceCallback = i2 >= 23 ? new C2059cWbN6pumKk(this) : null;
        this.hdmiAudioPlugBroadcastReceiver = i2 >= 21 ? new R7N8DF4OVS(this, 6) : null;
        C2010BsUTWEAMAI bsUTWEAMAI = C2010BsUTWEAMAI.HISPj7KHQ7;
        String str = C1919OooOo0o.eyd3OXAZgV;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.externalSurroundSoundSettingObserver = uriFor != null ? new C2057SJowARcXwM(this, handler2, applicationContext.getContentResolver(), uriFor) : sJowARcXwM2;
    }

    public final void BsUTWEAMAI(C2010BsUTWEAMAI bsUTWEAMAI) {
        if (this.registered && !bsUTWEAMAI.equals(this.audioCapabilities)) {
            this.audioCapabilities = bsUTWEAMAI;
            ((C2048Oooo0oO) ((Wja3o2vx62) this.listener).o0000OO).OooOo00(bsUTWEAMAI);
        }
    }

    public final void OyIbF7L6XB() {
        C2059cWbN6pumKk cwbn6pumkk;
        if (this.registered) {
            this.audioCapabilities = null;
            if (C1919OooOo0o.HISPj7KHQ7 >= 23 && (cwbn6pumkk = this.audioDeviceCallback) != null) {
                C2056R7N8DF4OVS.Wja3o2vx62(this.context, cwbn6pumkk);
            }
            BroadcastReceiver broadcastReceiver = this.hdmiAudioPlugBroadcastReceiver;
            if (broadcastReceiver != null) {
                this.context.unregisterReceiver(broadcastReceiver);
            }
            C2057SJowARcXwM sJowARcXwM = this.externalSurroundSoundSettingObserver;
            if (sJowARcXwM != null) {
                sJowARcXwM.Wja3o2vx62();
            }
            this.registered = false;
        }
    }

    public final C2010BsUTWEAMAI R7N8DF4OVS() {
        C2059cWbN6pumKk cwbn6pumkk;
        if (this.registered) {
            C2010BsUTWEAMAI bsUTWEAMAI = this.audioCapabilities;
            bsUTWEAMAI.getClass();
            return bsUTWEAMAI;
        }
        this.registered = true;
        C2057SJowARcXwM sJowARcXwM = this.externalSurroundSoundSettingObserver;
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7();
        }
        if (C1919OooOo0o.HISPj7KHQ7 >= 23 && (cwbn6pumkk = this.audioDeviceCallback) != null) {
            C2056R7N8DF4OVS.HISPj7KHQ7(this.context, cwbn6pumkk, this.handler);
        }
        Intent intent = null;
        if (this.hdmiAudioPlugBroadcastReceiver != null) {
            intent = this.context.registerReceiver(this.hdmiAudioPlugBroadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), (String) null, this.handler);
        }
        C2010BsUTWEAMAI Wja3o2vx62 = C2010BsUTWEAMAI.Wja3o2vx62(this.context, intent, this.audioAttributes, this.routedDevice);
        this.audioCapabilities = Wja3o2vx62;
        return Wja3o2vx62;
    }

    public final void SJowARcXwM(AudioDeviceInfo audioDeviceInfo) {
        C2015OooO0O0 oooO0O0 = this.routedDevice;
        C2015OooO0O0 oooO0O02 = null;
        if (!C1919OooOo0o.HISPj7KHQ7(audioDeviceInfo, oooO0O0 == null ? null : oooO0O0.HISPj7KHQ7)) {
            if (audioDeviceInfo != null) {
                oooO0O02 = new C2015OooO0O0(audioDeviceInfo);
            }
            this.routedDevice = oooO0O02;
            BsUTWEAMAI(C2010BsUTWEAMAI.eyd3OXAZgV(this.context, this.audioAttributes, oooO0O02));
        }
    }

    public final void cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        this.audioAttributes = sJowARcXwM;
        BsUTWEAMAI(C2010BsUTWEAMAI.eyd3OXAZgV(this.context, sJowARcXwM, this.routedDevice));
    }
}
