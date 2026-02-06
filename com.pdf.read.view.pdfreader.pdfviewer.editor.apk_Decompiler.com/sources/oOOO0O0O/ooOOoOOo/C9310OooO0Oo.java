package oOOO0O0O.oOOOOoOO;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import zendesk.belvedere.q;

/* renamed from: oOOO0O0O.oOOOOoOO.OooO0Oo  reason: case insensitive filesystem */
public final class C9310OooO0Oo {
    private final C9313OooO0oo a;

    /* renamed from: b  reason: collision with root package name */
    private final R7N8DF4OVS f6922b;
    private final Context c;

    public C9310OooO0Oo(Context context, C9313OooO0oo oooO0oo, R7N8DF4OVS r7n8df4ovs) {
        this.c = context;
        this.a = oooO0oo;
        this.f6922b = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(Context context, int i, int i2, Intent intent, C9315eyd3OXAZgV eyd3oxazgv) {
        Context context2 = context;
        int i3 = i;
        int i4 = i2;
        ArrayList arrayList = new ArrayList();
        q Wja3o2vx62 = this.f6922b.Wja3o2vx62(i3);
        if (Wja3o2vx62 != null) {
            boolean z = true;
            if (Wja3o2vx62.HISPj7KHQ7() == null || Wja3o2vx62.eyd3OXAZgV() == null) {
                Locale locale = Locale.US;
                if (i4 != -1) {
                    z = false;
                }
                OooO0OO.HISPj7KHQ7("Parsing activity result - Gallery - Ok: " + z);
                if (i4 == -1) {
                    ArrayList arrayList2 = new ArrayList();
                    if (intent.getClipData() != null) {
                        ClipData clipData = intent.getClipData();
                        int itemCount = clipData.getItemCount();
                        for (int i5 = 0; i5 < itemCount; i5++) {
                            ClipData.Item itemAt = clipData.getItemAt(i5);
                            if (itemAt.getUri() != null) {
                                arrayList2.add(itemAt.getUri());
                            }
                        }
                    } else if (intent.getData() != null) {
                        arrayList2.add(intent.getData());
                    }
                    Locale locale2 = Locale.US;
                    OooO0OO.HISPj7KHQ7("Number of items received from gallery: " + arrayList2.size());
                    OooO0OO.HISPj7KHQ7("Resolving items turned off");
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(C9313OooO0oo.HISPj7KHQ7(context2, (Uri) it2.next()));
                    }
                }
            } else {
                Locale locale3 = Locale.US;
                if (i4 != -1) {
                    z = false;
                }
                OooO0OO.HISPj7KHQ7("Parsing activity result - Camera - Ok: " + z);
                C9313OooO0oo oooO0oo = this.a;
                Uri eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV();
                oooO0oo.getClass();
                context2.revokeUriPermission(eyd3OXAZgV, 3);
                if (i4 == -1) {
                    q HISPj7KHQ7 = C9313OooO0oo.HISPj7KHQ7(context2, Wja3o2vx62.eyd3OXAZgV());
                    arrayList.add(new q(Wja3o2vx62.HISPj7KHQ7(), Wja3o2vx62.eyd3OXAZgV(), Wja3o2vx62.BsUTWEAMAI(), Wja3o2vx62.R7N8DF4OVS(), HISPj7KHQ7.cWbN6pumKk(), HISPj7KHQ7.SJowARcXwM(), HISPj7KHQ7.OyIbF7L6XB(), HISPj7KHQ7.OooO00o()));
                    OooO0OO.HISPj7KHQ7(String.format(locale3, "Image from camera: %s", new Object[]{Wja3o2vx62.HISPj7KHQ7()}));
                }
                this.f6922b.HISPj7KHQ7(i3);
            }
        }
        eyd3oxazgv.HISPj7KHQ7(arrayList);
    }
}
