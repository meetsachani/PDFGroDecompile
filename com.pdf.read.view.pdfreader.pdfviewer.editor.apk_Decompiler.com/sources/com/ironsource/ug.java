package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface ug<T> {

    public static final class a implements ug<ISDemandOnlyInterstitialListener> {
        @NotNull
        private tg a = new tg();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, tg> f5275b = new HashMap();

        @NotNull
        /* renamed from: b */
        public ISDemandOnlyInterstitialListener a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            tg tgVar = this.f5275b.get(str);
            return tgVar != null ? tgVar : this.a;
        }

        public void a(@NotNull ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            C8255OooO0o0.OooOOO0(iSDemandOnlyInterstitialListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.a.a(iSDemandOnlyInterstitialListener);
            for (String str : this.f5275b.keySet()) {
                tg tgVar = this.f5275b.get(str);
                if (tgVar != null) {
                    tgVar.a(iSDemandOnlyInterstitialListener);
                }
            }
        }

        public void a(@NotNull String str, @NotNull ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            C8255OooO0o0.OooOOO0(iSDemandOnlyInterstitialListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (this.f5275b.containsKey(str)) {
                tg tgVar = this.f5275b.get(str);
                if (tgVar != null) {
                    tgVar.a(iSDemandOnlyInterstitialListener);
                    return;
                }
                return;
            }
            this.f5275b.put(str, new tg(iSDemandOnlyInterstitialListener));
        }
    }

    public static final class b implements ug<ISDemandOnlyRewardedVideoListener> {
        @NotNull
        private wg a = new wg();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, wg> f5276b = new HashMap();

        @NotNull
        /* renamed from: b */
        public ISDemandOnlyRewardedVideoListener a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            wg wgVar = this.f5276b.get(str);
            return wgVar != null ? wgVar : this.a;
        }

        public void a(@NotNull ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            C8255OooO0o0.OooOOO0(iSDemandOnlyRewardedVideoListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.a.a(iSDemandOnlyRewardedVideoListener);
            for (String str : this.f5276b.keySet()) {
                wg wgVar = this.f5276b.get(str);
                if (wgVar != null) {
                    wgVar.a(iSDemandOnlyRewardedVideoListener);
                }
            }
        }

        public void a(@NotNull String str, @NotNull ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            C8255OooO0o0.OooOOO0(iSDemandOnlyRewardedVideoListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (this.f5276b.containsKey(str)) {
                wg wgVar = this.f5276b.get(str);
                if (wgVar != null) {
                    wgVar.a(iSDemandOnlyRewardedVideoListener);
                    return;
                }
                return;
            }
            this.f5276b.put(str, new wg(iSDemandOnlyRewardedVideoListener));
        }
    }

    T a(@NotNull String str);

    void a(T t);

    void a(@NotNull String str, T t);
}
