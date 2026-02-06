package oOOO0O0O.o0O000oo;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.HISPj7KHQ7;
import com.bumptech.glide.Priority;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0O0O0oO.C3762DxDJysLV5r;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;
import oOOO0O0O.o0O0OO0.Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0O0OO0O.R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O000oo.OooO0OO  reason: case insensitive filesystem */
public final class C3599OooO0OO extends C3763HISPj7KHQ7 {
    private final Context context;
    @Nullable
    private C3599OooO0OO errorBuilder;
    private final HISPj7KHQ7 glide;
    private final C3603R7N8DF4OVS glideContext;
    private boolean isDefaultTransitionOptionsSet = true;
    private boolean isModelSet;
    private boolean isThumbnailBuilt;
    @Nullable
    private Object model;
    @Nullable
    private List<C3761BsUTWEAMAI> requestListeners;
    private final C3601OooO0o0 requestManager;
    @Nullable
    private Float thumbSizeMultiplier;
    @Nullable
    private C3599OooO0OO thumbnailBuilder;
    private final Class<Object> transcodeClass;
    @NonNull
    private OooO0o transitionOptions;

    static {
        C3764R7N8DF4OVS r7n8df4ovs = (C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().BsUTWEAMAI(OooO.eyd3OXAZgV)).Oooo00o(Priority.LOW)).Oooo0oo();
    }

    public C3599OooO0OO(HISPj7KHQ7 hISPj7KHQ7, C3601OooO0o0 oooO0o0, Class cls, Context context2) {
        this.glide = hISPj7KHQ7;
        this.requestManager = oooO0o0;
        this.transcodeClass = cls;
        this.context = context2;
        this.transitionOptions = oooO0o0.o0000OO0.R7N8DF4OVS().BsUTWEAMAI(cls);
        this.glideContext = hISPj7KHQ7.R7N8DF4OVS();
        for (C3761BsUTWEAMAI OoooOO0 : oooO0o0.cWbN6pumKk()) {
            OoooOO0(OoooOO0);
        }
        HISPj7KHQ7(oooO0o0.SJowARcXwM());
    }

    public final C3599OooO0OO OoooOO0(C3761BsUTWEAMAI bsUTWEAMAI) {
        if (OooOOo0()) {
            return eyd3OXAZgV().OoooOO0(bsUTWEAMAI);
        }
        if (bsUTWEAMAI != null) {
            if (this.requestListeners == null) {
                this.requestListeners = new ArrayList();
            }
            this.requestListeners.add(bsUTWEAMAI);
        }
        Oooo0OO();
        return this;
    }

    public final C3599OooO0OO OoooOOO(C3599OooO0OO oooO0OO) {
        Context context2 = this.context;
        return (C3599OooO0OO) ((C3599OooO0OO) oooO0OO.Oooo(this.context.getTheme())).Oooo0o(new oOOO0O0O.o0O0OO0.HISPj7KHQ7(context2.getResources().getConfiguration().uiMode & 48, Wja3o2vx62.HISPj7KHQ7(context2)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: oOOO0O0O.o0O0O0oO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: oOOO0O0O.o0O0O0oO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: com.bumptech.glide.request.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: oOOO0O0O.o0O0O0oO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: oOOO0O0O.o0O0O0oO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: oOOO0O0O.o0O0O0oO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: oOOO0O0O.o0O0O0oO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: oOOO0O0O.o0O0O0oO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: oOOO0O0O.o0O0O0oO.Wja3o2vx62} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV OoooOOo(int r19, int r20, com.bumptech.glide.Priority r21, java.lang.Object r22, java.util.concurrent.Executor r23, oOOO0O0O.o0O000oo.OooO0o r24, oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7 r25, oOOO0O0O.o0O0O0oO.C3762DxDJysLV5r r26, oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk r27) {
        /*
            r18 = this;
            r10 = r18
            r11 = r21
            r12 = r22
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.errorBuilder
            if (r0 == 0) goto L_0x0014
            oOOO0O0O.o0O0O0oO.Wja3o2vx62 r0 = new oOOO0O0O.o0O0O0oO.Wja3o2vx62
            r1 = r26
            r0.<init>(r12, r1)
            r8 = r0
            r13 = r8
            goto L_0x0019
        L_0x0014:
            r1 = r26
            r0 = 0
            r13 = r0
            r8 = r1
        L_0x0019:
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.thumbnailBuilder
            if (r0 == 0) goto L_0x00a4
            boolean r1 = r10.isThumbnailBuilt
            if (r1 != 0) goto L_0x009c
            oOOO0O0O.o0O000oo.OooO0o r1 = r0.transitionOptions
            boolean r2 = r0.isDefaultTransitionOptionsSet
            if (r2 == 0) goto L_0x002a
            r14 = r24
            goto L_0x002b
        L_0x002a:
            r14 = r1
        L_0x002b:
            boolean r0 = r0.OooOo00()
            if (r0 == 0) goto L_0x0039
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.thumbnailBuilder
            com.bumptech.glide.Priority r0 = r0.OooO()
        L_0x0037:
            r15 = r0
            goto L_0x003e
        L_0x0039:
            com.bumptech.glide.Priority r0 = r10.OoooOoO(r11)
            goto L_0x0037
        L_0x003e:
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.thumbnailBuilder
            int r0 = r0.OooO0o()
            oOOO0O0O.o0O000oo.OooO0OO r1 = r10.thumbnailBuilder
            int r1 = r1.OooO0o0()
            boolean r2 = oOOO0O0O.o0O0OO0O.OooO0o.OyIbF7L6XB(r19, r20)
            if (r2 == 0) goto L_0x0060
            oOOO0O0O.o0O000oo.OooO0OO r2 = r10.thumbnailBuilder
            boolean r2 = r2.OooOoO()
            if (r2 != 0) goto L_0x0060
            int r0 = r25.OooO0o()
            int r1 = r25.OooO0o0()
        L_0x0060:
            r16 = r0
            r17 = r1
            oOOO0O0O.o0O0O0oO.SJowARcXwM r9 = new oOOO0O0O.o0O0O0oO.SJowARcXwM
            r9.<init>(r12, r8)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r9
            r11 = r9
            r9 = r27
            com.bumptech.glide.request.HISPj7KHQ7 r9 = r0.OooooOO(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 1
            r10.isThumbnailBuilt = r0
            oOOO0O0O.o0O000oo.OooO0OO r7 = r10.thumbnailBuilder
            r0 = r7
            r1 = r16
            r2 = r17
            r3 = r15
            r6 = r14
            r8 = r11
            r14 = r9
            r9 = r27
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r0.OoooOOo(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 0
            r10.isThumbnailBuilt = r1
            r11.OooO00o(r14, r0)
            goto L_0x00fa
        L_0x009c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"
            r0.<init>(r1)
            throw r0
        L_0x00a4:
            java.lang.Float r0 = r10.thumbSizeMultiplier
            if (r0 == 0) goto L_0x00e3
            oOOO0O0O.o0O0O0oO.SJowARcXwM r14 = new oOOO0O0O.o0O0O0oO.SJowARcXwM
            r14.<init>(r12, r8)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r14
            r9 = r27
            com.bumptech.glide.request.HISPj7KHQ7 r15 = r0.OooooOO(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            oOOO0O0O.o0O0O0oO.HISPj7KHQ7 r0 = r25.clone()
            java.lang.Float r1 = r10.thumbSizeMultiplier
            float r1 = r1.floatValue()
            oOOO0O0O.o0O0O0oO.HISPj7KHQ7 r7 = r0.Oooo0oO(r1)
            com.bumptech.glide.Priority r3 = r10.OoooOoO(r11)
            r0 = r18
            r1 = r19
            com.bumptech.glide.request.HISPj7KHQ7 r0 = r0.OooooOO(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r14.OooO00o(r15, r0)
            r11 = r14
            goto L_0x00fa
        L_0x00e3:
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r9 = r27
            com.bumptech.glide.request.HISPj7KHQ7 r9 = r0.OooooOO(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11 = r9
        L_0x00fa:
            if (r13 != 0) goto L_0x00fd
            return r11
        L_0x00fd:
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.errorBuilder
            int r0 = r0.OooO0o()
            oOOO0O0O.o0O000oo.OooO0OO r1 = r10.errorBuilder
            int r1 = r1.OooO0o0()
            boolean r2 = oOOO0O0O.o0O0OO0O.OooO0o.OyIbF7L6XB(r19, r20)
            if (r2 == 0) goto L_0x011f
            oOOO0O0O.o0O000oo.OooO0OO r2 = r10.errorBuilder
            boolean r2 = r2.OooOoO()
            if (r2 != 0) goto L_0x011f
            int r0 = r25.OooO0o()
            int r1 = r25.OooO0o0()
        L_0x011f:
            r2 = r1
            r1 = r0
            oOOO0O0O.o0O000oo.OooO0OO r0 = r10.errorBuilder
            oOOO0O0O.o0O000oo.OooO0o r6 = r0.transitionOptions
            com.bumptech.glide.Priority r3 = r0.OooO()
            oOOO0O0O.o0O000oo.OooO0OO r7 = r10.errorBuilder
            r4 = r22
            r5 = r23
            r8 = r13
            r9 = r27
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r0.OoooOOo(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r13.OooO00o(r11, r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3599OooO0OO.OoooOOo(int, int, com.bumptech.glide.Priority, java.lang.Object, java.util.concurrent.Executor, oOOO0O0O.o0O000oo.OooO0o, oOOO0O0O.o0O0O0oO.HISPj7KHQ7, oOOO0O0O.o0O0O0oO.DxDJysLV5r, oOOO0O0O.o0O0O0oo.cWbN6pumKk):oOOO0O0O.o0O0O0oO.eyd3OXAZgV");
    }

    /* renamed from: OoooOo0 */
    public final C3599OooO0OO eyd3OXAZgV() {
        C3599OooO0OO oooO0OO = (C3599OooO0OO) super.clone();
        oooO0OO.transitionOptions = oooO0OO.transitionOptions.clone();
        if (oooO0OO.requestListeners != null) {
            oooO0OO.requestListeners = new ArrayList(oooO0OO.requestListeners);
        }
        C3599OooO0OO oooO0OO2 = oooO0OO.thumbnailBuilder;
        if (oooO0OO2 != null) {
            oooO0OO.thumbnailBuilder = oooO0OO2.eyd3OXAZgV();
        }
        C3599OooO0OO oooO0OO3 = oooO0OO.errorBuilder;
        if (oooO0OO3 != null) {
            oooO0OO.errorBuilder = oooO0OO3.eyd3OXAZgV();
        }
        return oooO0OO;
    }

    public final Priority OoooOoO(Priority priority) {
        int i = C3598OooO0O0.Wja3o2vx62[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + OooO());
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    public final void OoooOoo(ImageView imageView) {
        C3763HISPj7KHQ7 hISPj7KHQ7;
        OooO0o.HISPj7KHQ7();
        C8368OooOo0o.OooOOOo(imageView);
        if (!OooOoO0() && OooOo0o() && imageView.getScaleType() != null) {
            switch (C3598OooO0O0.HISPj7KHQ7[imageView.getScaleType().ordinal()]) {
                case 1:
                    hISPj7KHQ7 = eyd3OXAZgV().OooOoo0(C3729OooO0oo.eyd3OXAZgV, new Object());
                    break;
                case 2:
                    hISPj7KHQ7 = eyd3OXAZgV().Oooo0O0(C3729OooO0oo.Wja3o2vx62, new Object(), false);
                    break;
                case 3:
                case 4:
                case 5:
                    hISPj7KHQ7 = eyd3OXAZgV().Oooo0O0(C3729OooO0oo.HISPj7KHQ7, new Object(), false);
                    break;
                case 6:
                    hISPj7KHQ7 = eyd3OXAZgV().Oooo0O0(C3729OooO0oo.Wja3o2vx62, new Object(), false);
                    break;
            }
        }
        hISPj7KHQ7 = this;
        Ooooo00(this.glideContext.HISPj7KHQ7(imageView, this.transcodeClass), hISPj7KHQ7, R7N8DF4OVS.Wja3o2vx62());
    }

    public final void Ooooo00(C3777cWbN6pumKk cwbn6pumkk, C3763HISPj7KHQ7 hISPj7KHQ7, Executor executor) {
        C8368OooOo0o.OooOOOo(cwbn6pumkk);
        if (this.isModelSet) {
            Object obj = new Object();
            OooO0o oooO0o = this.transitionOptions;
            C3768eyd3OXAZgV OoooOOo = OoooOOo(hISPj7KHQ7.OooO0o(), hISPj7KHQ7.OooO0o0(), hISPj7KHQ7.OooO(), obj, executor, oooO0o, hISPj7KHQ7, (C3762DxDJysLV5r) null, cwbn6pumkk);
            C3768eyd3OXAZgV request = cwbn6pumkk.getRequest();
            if (!OoooOOo.cWbN6pumKk(request) || (!hISPj7KHQ7.OooOOoo() && request.isComplete())) {
                this.requestManager.BsUTWEAMAI(cwbn6pumkk);
                cwbn6pumkk.setRequest(OoooOOo);
                this.requestManager.OyIbF7L6XB(cwbn6pumkk, OoooOOo);
                return;
            }
            C8368OooOo0o.OooOOo0(request, "Argument must not be null");
            if (!request.isRunning()) {
                request.begin();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    public final C3599OooO0OO Ooooo0o(Uri uri) {
        C3599OooO0OO OooooO0 = OooooO0(uri);
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? OooooO0 : OoooOOO(OooooO0);
    }

    public final C3599OooO0OO OooooO0(Object obj) {
        if (OooOOo0()) {
            return eyd3OXAZgV().OooooO0(obj);
        }
        this.model = obj;
        this.isModelSet = true;
        Oooo0OO();
        return this;
    }

    public final com.bumptech.glide.request.HISPj7KHQ7 OooooOO(int i, int i2, Priority priority, Object obj, Executor executor, OooO0o oooO0o, C3763HISPj7KHQ7 hISPj7KHQ7, C3762DxDJysLV5r dxDJysLV5r, C3777cWbN6pumKk cwbn6pumkk) {
        Context context2 = this.context;
        C3603R7N8DF4OVS r7n8df4ovs = this.glideContext;
        return new com.bumptech.glide.request.HISPj7KHQ7(context2, r7n8df4ovs, obj, this.model, this.transcodeClass, hISPj7KHQ7, i, i2, priority, cwbn6pumkk, this.requestListeners, dxDJysLV5r, r7n8df4ovs.R7N8DF4OVS(), oooO0o.Wja3o2vx62(), executor);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3599OooO0OO)) {
            return false;
        }
        C3599OooO0OO oooO0OO = (C3599OooO0OO) obj;
        return super.equals(oooO0OO) && Objects.equals(this.transcodeClass, oooO0OO.transcodeClass) && this.transitionOptions.equals(oooO0OO.transitionOptions) && Objects.equals(this.model, oooO0OO.model) && Objects.equals(this.requestListeners, oooO0OO.requestListeners) && Objects.equals(this.thumbnailBuilder, oooO0OO.thumbnailBuilder) && Objects.equals(this.errorBuilder, oooO0OO.errorBuilder) && Objects.equals(this.thumbSizeMultiplier, oooO0OO.thumbSizeMultiplier) && this.isDefaultTransitionOptionsSet == oooO0OO.isDefaultTransitionOptionsSet && this.isModelSet == oooO0OO.isModelSet;
    }

    public final int hashCode() {
        return OooO0o.cWbN6pumKk(this.isModelSet ? 1 : 0, OooO0o.cWbN6pumKk(this.isDefaultTransitionOptionsSet ? 1 : 0, OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(super.hashCode(), this.transcodeClass), this.transitionOptions), this.model), this.requestListeners), this.thumbnailBuilder), this.errorBuilder), this.thumbSizeMultiplier)));
    }

    /* renamed from: o000oOoO */
    public final C3599OooO0OO HISPj7KHQ7(C3763HISPj7KHQ7 hISPj7KHQ7) {
        C8368OooOo0o.OooOOOo(hISPj7KHQ7);
        return (C3599OooO0OO) super.HISPj7KHQ7(hISPj7KHQ7);
    }
}
