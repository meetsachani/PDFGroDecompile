package oOOO0O0O.o0oOOoOO;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.widget.FrameLayout;
import com.grow.common.utilities.caller.helper.CallerDataHelper$Companion;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0Oo0o.C6303Wja3o2vx62;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.o0oOooOO.C6429Wja3o2vx62;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0Ooo0o.C8009DxDJysLV5r;
import oOOO0O0O.oO0Ooo0o.C8011R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6326HISPj7KHQ7 {
    public static final CallerDataHelper$Companion HISPj7KHQ7 = new CallerDataHelper$Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8218SJowARcXwM instance$delegate = HISPj7KHQ7.Wja3o2vx62(new C2490Oooo0o0(27));
    @Nullable
    private Function1<? super Activity, Unit> mAllActivityDestroyCall;
    @Nullable
    private Function3<? super Activity, ? super FrameLayout, ? super Function1<? super Boolean, Unit>, Unit> mBottomAdManagement;
    @Nullable
    private Function1<? super Integer, Unit> mCompressPdfClick;
    @Nullable
    private Function1<? super Integer, Unit> mImageToPdfClick;
    @Nullable
    private Function1<? super Integer, Unit> mItemsClick;
    @Nullable
    private Function1<? super Integer, Unit> mLockPdfClick;
    @Nullable
    private Function1<? super Integer, Unit> mMergePdfClick;
    @Nullable
    private Function2<? super Activity, ? super MasterDocsEntity, Unit> mOpenDocumentClick;
    @Nullable
    private Function1<? super Integer, Unit> mPdfToImageClick;
    @Nullable
    private Function1<? super Integer, Unit> mRecentClick;
    @Nullable
    private Function0<Unit> mScreenFinishCallback;
    @Nullable
    private Function1<? super Integer, Unit> mSettingClick;
    @Nullable
    private Function1<? super Integer, Unit> mSplitPdfClick;
    @Nullable
    private Function3<? super Activity, ? super FrameLayout, ? super Function1<? super Boolean, Unit>, Unit> mTopAdManagement;
    @Nullable
    private Function1<? super Integer, Unit> mUnlockPdfClick;

    public static C6429Wja3o2vx62 OooOO0(Context context, String str) {
        try {
            Cursor query = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name", "_id", "photo_uri", "lookup"}, (String) null, (String[]) null, (String) null);
            if (query == null || !query.moveToFirst()) {
                if (query != null) {
                    query.close();
                }
                return new C6429Wja3o2vx62("", "", "", false);
            }
            String string = query.getString(0);
            if (string == null) {
                string = "";
            }
            boolean z = true;
            String string2 = query.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            String string3 = query.getString(2);
            if (string3 == null) {
                string3 = "";
            }
            query.getString(3);
            query.close();
            if (string2.length() <= 0 || string.length() <= 0) {
                z = false;
            }
            return new C6429Wja3o2vx62(string, string2, string3, z);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oOooOO.C6429Wja3o2vx62 Wja3o2vx62(android.content.Context r17, java.lang.String r18, java.lang.String r19) {
        /*
            r0 = r18
            r1 = r19
            int r2 = r18.length()
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x0013
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r0 = new oOOO0O0O.o0oOooOO.Wja3o2vx62
            r0.<init>(r4, r4, r4, r3)
            return r0
        L_0x0013:
            r2 = 1
            if (r1 == 0) goto L_0x0023
            int r5 = r19.length()
            if (r5 != 0) goto L_0x001d
            goto L_0x0023
        L_0x001d:
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r0 = new oOOO0O0O.o0oOooOO.Wja3o2vx62
            r0.<init>(r1, r4, r4, r2)
            return r0
        L_0x0023:
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r1 = OooOO0(r17, r18)
            boolean r5 = r1.eyd3OXAZgV()
            if (r5 == 0) goto L_0x002e
            return r1
        L_0x002e:
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r5 = "[^+\\d]"
            r1.<init>((java.lang.String) r5)
            java.lang.String r1 = r1.replace((java.lang.CharSequence) r0, (java.lang.String) r4)
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r0)
            if (r6 != 0) goto L_0x004c
            r6 = r17
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r1 = OooOO0(r6, r1)
            boolean r7 = r1.eyd3OXAZgV()
            if (r7 == 0) goto L_0x004e
            return r1
        L_0x004c:
            r6 = r17
        L_0x004e:
            java.lang.String r1 = "%"
            java.lang.String r7 = "display_name"
            java.lang.String r8 = "contact_id"
            java.lang.String r9 = "photo_uri"
            java.lang.String r10 = "data1"
            java.lang.String[] r13 = new java.lang.String[]{r7, r8, r9, r10}     // Catch:{ Exception -> 0x00bb }
            java.lang.String r14 = "data1 = ? OR data1 = ? OR data1 LIKE ?"
            kotlin.text.Regex r7 = new kotlin.text.Regex     // Catch:{ Exception -> 0x00bb }
            r7.<init>((java.lang.String) r5)     // Catch:{ Exception -> 0x00bb }
            java.lang.String r5 = r7.replace((java.lang.CharSequence) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x00bb }
            r7 = 10
            java.lang.String r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000oo0(r7, r0)     // Catch:{ Exception -> 0x00bb }
            java.lang.String r1 = r1.concat(r7)     // Catch:{ Exception -> 0x00bb }
            java.lang.String[] r15 = new java.lang.String[]{r0, r5, r1}     // Catch:{ Exception -> 0x00bb }
            android.content.ContentResolver r11 = r17.getContentResolver()     // Catch:{ Exception -> 0x00bb }
            android.net.Uri r12 = android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_URI     // Catch:{ Exception -> 0x00bb }
            r16 = 0
            android.database.Cursor r0 = r11.query(r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x00bb }
            if (r0 == 0) goto L_0x00b6
            boolean r1 = r0.moveToFirst()     // Catch:{ Exception -> 0x00bb }
            if (r1 == 0) goto L_0x00b6
            java.lang.String r1 = r0.getString(r3)     // Catch:{ Exception -> 0x00bb }
            if (r1 != 0) goto L_0x0090
            r1 = r4
        L_0x0090:
            java.lang.String r5 = r0.getString(r2)     // Catch:{ Exception -> 0x00bb }
            if (r5 != 0) goto L_0x0097
            r5 = r4
        L_0x0097:
            r6 = 2
            java.lang.String r6 = r0.getString(r6)     // Catch:{ Exception -> 0x00bb }
            if (r6 != 0) goto L_0x009f
            r6 = r4
        L_0x009f:
            r0.close()     // Catch:{ Exception -> 0x00bb }
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r0 = new oOOO0O0O.o0oOooOO.Wja3o2vx62     // Catch:{ Exception -> 0x00bb }
            int r7 = r5.length()     // Catch:{ Exception -> 0x00bb }
            if (r7 <= 0) goto L_0x00b1
            int r7 = r1.length()     // Catch:{ Exception -> 0x00bb }
            if (r7 <= 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r2 = r3
        L_0x00b2:
            r0.<init>(r1, r5, r6, r2)     // Catch:{ Exception -> 0x00bb }
            goto L_0x00c0
        L_0x00b6:
            if (r0 == 0) goto L_0x00bb
            r0.close()     // Catch:{ Exception -> 0x00bb }
        L_0x00bb:
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r0 = new oOOO0O0O.o0oOooOO.Wja3o2vx62
            r0.<init>(r4, r4, r4, r3)
        L_0x00c0:
            boolean r1 = r0.eyd3OXAZgV()
            if (r1 == 0) goto L_0x00c7
            return r0
        L_0x00c7:
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r0 = new oOOO0O0O.o0oOooOO.Wja3o2vx62
            r0.<init>(r4, r4, r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7.Wja3o2vx62(android.content.Context, java.lang.String, java.lang.String):oOOO0O0O.o0oOooOO.Wja3o2vx62");
    }

    public final Function1 BsUTWEAMAI() {
        return this.mCompressPdfClick;
    }

    public final Function3 DxDJysLV5r() {
        return this.mBottomAdManagement;
    }

    public final void OooO(C8011R7N8DF4OVS r7n8df4ovs) {
        this.mTopAdManagement = r7n8df4ovs;
    }

    public final Function2 OooO00o() {
        return this.mOpenDocumentClick;
    }

    public final Function1 OooO0O0() {
        return this.mPdfToImageClick;
    }

    public final Function0 OooO0OO() {
        return this.mScreenFinishCallback;
    }

    public final Function1 OooO0Oo() {
        return this.mSettingClick;
    }

    public final Function3 OooO0o() {
        return this.mTopAdManagement;
    }

    public final Function1 OooO0o0() {
        return this.mSplitPdfClick;
    }

    public final Function1 OooO0oO() {
        return this.mUnlockPdfClick;
    }

    public final void OooO0oo(C8011R7N8DF4OVS r7n8df4ovs) {
        this.mBottomAdManagement = r7n8df4ovs;
    }

    public final void OooOO0O(C7098Wja3o2vx62 wja3o2vx62) {
        this.mAllActivityDestroyCall = wja3o2vx62;
    }

    public final void OooOO0o(C8009DxDJysLV5r dxDJysLV5r) {
        this.mCompressPdfClick = dxDJysLV5r;
    }

    public final void OooOOO(C8009DxDJysLV5r dxDJysLV5r) {
        this.mItemsClick = dxDJysLV5r;
    }

    public final void OooOOO0(C8009DxDJysLV5r dxDJysLV5r) {
        this.mImageToPdfClick = dxDJysLV5r;
    }

    public final void OooOOOO(C8009DxDJysLV5r dxDJysLV5r) {
        this.mLockPdfClick = dxDJysLV5r;
    }

    public final void OooOOOo(C6303Wja3o2vx62 wja3o2vx62) {
        this.mScreenFinishCallback = wja3o2vx62;
    }

    public final void OooOOo(C6355eyd3OXAZgV eyd3oxazgv) {
        this.mOpenDocumentClick = eyd3oxazgv;
    }

    public final void OooOOo0(C8009DxDJysLV5r dxDJysLV5r) {
        this.mMergePdfClick = dxDJysLV5r;
    }

    public final void OooOOoo(C8009DxDJysLV5r dxDJysLV5r) {
        this.mPdfToImageClick = dxDJysLV5r;
    }

    public final void OooOo0(C8009DxDJysLV5r dxDJysLV5r) {
        this.mSettingClick = dxDJysLV5r;
    }

    public final void OooOo00(C8009DxDJysLV5r dxDJysLV5r) {
        this.mRecentClick = dxDJysLV5r;
    }

    public final void OooOo0O(C8009DxDJysLV5r dxDJysLV5r) {
        this.mSplitPdfClick = dxDJysLV5r;
    }

    public final void OooOo0o(C8009DxDJysLV5r dxDJysLV5r) {
        this.mUnlockPdfClick = dxDJysLV5r;
    }

    public final Function1 OyIbF7L6XB() {
        return this.mMergePdfClick;
    }

    public final Function1 R7N8DF4OVS() {
        return this.mImageToPdfClick;
    }

    public final Function1 SJowARcXwM() {
        return this.mLockPdfClick;
    }

    public final Function1 cWbN6pumKk() {
        return this.mItemsClick;
    }

    public final Function1 eyd3OXAZgV() {
        return this.mAllActivityDestroyCall;
    }
}
