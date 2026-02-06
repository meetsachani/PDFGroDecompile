package com.moloco.sdk.internal.http;

import com.moloco.sdk.internal.services.C6900OooO0oO;
import com.moloco.sdk.internal.services.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.HISPj7KHQ7;
import io.ktor.client.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7686OooOOo0;
import oOOO0O0O.oO0O00o0.C7690OooOo0o;
import oOOO0O0O.oO0O00o0.C7691OooOoO;
import oOOO0O0O.oO0O00o0.C7693OooOoOO;
import oOOO0O0O.oO0O00o0.eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$a extends Lambda implements Function1<Wja3o2vx62, Unit> {
    public final /* synthetic */ C6900OooO0oO a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOOO f6278b;

    public static final class a extends Lambda implements Function1<C7691OooOoO, Unit> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void a(@NotNull C7691OooOoO oooOoO) {
            C8255OooO0o0.OooOOO0(oooOoO, "$this$install");
            oooOoO.Wja3o2vx62((String) ((com.moloco.sdk.xenoss.sdkdevkit.android.core.Wja3o2vx62) HISPj7KHQ7.HISPj7KHQ7.getValue()).HISPj7KHQ7.getValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C7691OooOoO) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<eyd3OXAZgV, Unit> {
        public final /* synthetic */ C6900OooO0oO a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OooOOOO f6279b;

        public static final class a extends Lambda implements Function1<C7702OooO0oo, Unit> {
            public final /* synthetic */ C6900OooO0oO a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ OooOOOO f6280b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(C6900OooO0oO oooO0oO, OooOOOO oooOOOO) {
                super(1);
                this.a = oooO0oO;
                this.f6280b = oooOOOO;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:3:0x0096, code lost:
                if (r0 == null) goto L_0x0098;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void a(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0O0O.C7702OooO0oo r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "$this$headers"
                    oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "AppBundle/"
                    r0.<init>(r1)
                    com.moloco.sdk.internal.services.OooO0oO r1 = r4.a
                    java.lang.String r1 = r1.HISPj7KHQ7
                    r0.append(r1)
                    java.lang.String r1 = "; AppVersion/"
                    r0.append(r1)
                    com.moloco.sdk.internal.services.OooO0oO r1 = r4.a
                    java.lang.String r1 = r1.Wja3o2vx62
                    r0.append(r1)
                    java.lang.String r1 = "; AppKey/"
                    r0.append(r1)
                    com.moloco.sdk.publisher.Moloco r1 = com.moloco.sdk.publisher.Moloco.INSTANCE
                    java.lang.String r2 = r1.getAppKey$moloco_sdk_release()
                    r0.append(r2)
                    r2 = 59
                    r0.append(r2)
                    java.lang.String r0 = r0.toString()
                    java.lang.String r3 = "X-Moloco-App-Info"
                    r5.DxDJysLV5r(r3, r0)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r3 = "make/"
                    r0.<init>(r3)
                    com.moloco.sdk.internal.services.OooOOOO r3 = r4.f6280b
                    java.lang.String r3 = r3.HISPj7KHQ7
                    r0.append(r3)
                    java.lang.String r3 = "; model/"
                    r0.append(r3)
                    com.moloco.sdk.internal.services.OooOOOO r3 = r4.f6280b
                    java.lang.String r3 = r3.Wja3o2vx62
                    r0.append(r3)
                    java.lang.String r3 = "; hwv/"
                    r0.append(r3)
                    com.moloco.sdk.internal.services.OooOOOO r3 = r4.f6280b
                    java.lang.String r3 = r3.eyd3OXAZgV
                    r0.append(r3)
                    java.lang.String r3 = "; osv/"
                    r0.append(r3)
                    com.moloco.sdk.internal.services.OooOOOO r3 = r4.f6280b
                    java.lang.String r3 = r3.BsUTWEAMAI
                    r0.append(r3)
                    java.lang.String r3 = "; OS/Android;"
                    r0.append(r3)
                    java.lang.String r0 = r0.toString()
                    java.lang.String r3 = "X-Moloco-Device-Info"
                    r5.DxDJysLV5r(r3, r0)
                    com.moloco.sdk.publisher.MediationInfo r0 = r1.getMediationInfo$moloco_sdk_release()
                    if (r0 == 0) goto L_0x0098
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r3 = "Mediator/"
                    r1.<init>(r3)
                    java.lang.String r0 = r0.getName()
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = r1.toString()
                    if (r0 != 0) goto L_0x009a
                L_0x0098:
                    java.lang.String r0 = ""
                L_0x009a:
                    java.lang.String r1 = "SdkVersion/3.12.0; "
                    java.lang.String r0 = r1.concat(r0)
                    java.lang.String r1 = "X-Moloco-SDK-Info"
                    r5.DxDJysLV5r(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.http.a.a.b.a.a(oOOO0O0O.oO0O0O.OooO0oo):void");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((C7702OooO0oo) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(C6900OooO0oO oooO0oO, OooOOOO oooOOOO) {
            super(1);
            this.a = oooO0oO;
            this.f6279b = oooOOOO;
        }

        public final void a(@NotNull eyd3OXAZgV eyd3oxazgv) {
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$defaultRequest");
            io.ktor.client.request.eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv, new a(this.a, this.f6279b));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((eyd3OXAZgV) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(C6900OooO0oO oooO0oO, OooOOOO oooOOOO) {
        super(1);
        this.a = oooO0oO;
        this.f6278b = oooOOOO;
    }

    public final void a(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$HttpClient");
        wja3o2vx62.OyIbF7L6XB(C7693OooOoOO.HISPj7KHQ7, a.a);
        wja3o2vx62.OyIbF7L6XB(C7690OooOo0o.HISPj7KHQ7, HttpClientConfig$install$1.INSTANCE);
        wja3o2vx62.OyIbF7L6XB(C7686OooOOo0.HISPj7KHQ7, HttpClientConfig$install$1.INSTANCE);
        io.ktor.client.plugins.Wja3o2vx62.Wja3o2vx62(wja3o2vx62, new b(this.a, this.f6278b));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }
}
