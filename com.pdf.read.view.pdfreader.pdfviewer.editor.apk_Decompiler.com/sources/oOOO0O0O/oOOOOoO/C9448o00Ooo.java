package oOOO0O0O.oOOOOoo;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.Comparator;
import java.util.Locale;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOo00.C5662DxDJysLV5r;
import oOOO0O0O.oOo00oo0.C9912cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOoo.o00Ooo  reason: case insensitive filesystem */
public final class C9448o00Ooo implements Comparator {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9448o00Ooo(int i) {
        this.o0000OO0 = i;
    }

    public final int compare(Object obj, Object obj2) {
        String str;
        String name;
        String name2;
        String str2;
        String name3;
        String name4;
        switch (this.o0000OO0) {
            case 0:
                ((C9381R7N8DF4OVS) obj2).getClass();
                ((C9381R7N8DF4OVS) obj).getClass();
                return 0;
            case 1:
                return ((C5662DxDJysLV5r) obj2).BsUTWEAMAI().compareTo(((C5662DxDJysLV5r) obj).BsUTWEAMAI());
            case 2:
                return eyd3OXAZgV.OooO0o0(((C9912cWbN6pumKk) obj).HISPj7KHQ7(), ((C9912cWbN6pumKk) obj2).HISPj7KHQ7());
            case 3:
                return ((oOOO0O0O.oo00oO.eyd3OXAZgV) obj).Wja3o2vx62 - ((oOOO0O0O.oo00oO.eyd3OXAZgV) obj2).Wja3o2vx62;
            case 4:
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
                Long l = null;
                Long valueOf = masterDocsEntity != null ? Long.valueOf(masterDocsEntity.getLastModified()) : null;
                MasterDocsEntity masterDocsEntity2 = (MasterDocsEntity) obj2;
                if (masterDocsEntity2 != null) {
                    l = Long.valueOf(masterDocsEntity2.getLastModified());
                }
                return eyd3OXAZgV.OooO0o0(valueOf, l);
            case 5:
                MasterDocsEntity masterDocsEntity3 = (MasterDocsEntity) obj;
                String str3 = null;
                if (masterDocsEntity3 == null || (name2 = masterDocsEntity3.getName()) == null) {
                    str = null;
                } else {
                    str = name2.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
                }
                MasterDocsEntity masterDocsEntity4 = (MasterDocsEntity) obj2;
                if (!(masterDocsEntity4 == null || (name = masterDocsEntity4.getName()) == null)) {
                    str3 = name.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str3, "toLowerCase(...)");
                }
                return eyd3OXAZgV.OooO0o0(str, str3);
            case 6:
                MasterDocsEntity masterDocsEntity5 = (MasterDocsEntity) obj;
                Long l2 = null;
                Long valueOf2 = masterDocsEntity5 != null ? Long.valueOf(masterDocsEntity5.getLength()) : null;
                MasterDocsEntity masterDocsEntity6 = (MasterDocsEntity) obj2;
                if (masterDocsEntity6 != null) {
                    l2 = Long.valueOf(masterDocsEntity6.getLength());
                }
                return eyd3OXAZgV.OooO0o0(valueOf2, l2);
            case 7:
                MasterDocsEntity masterDocsEntity7 = (MasterDocsEntity) obj2;
                String str4 = null;
                if (masterDocsEntity7 == null || (name4 = masterDocsEntity7.getName()) == null) {
                    str2 = null;
                } else {
                    str2 = name4.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str2, "toLowerCase(...)");
                }
                MasterDocsEntity masterDocsEntity8 = (MasterDocsEntity) obj;
                if (!(masterDocsEntity8 == null || (name3 = masterDocsEntity8.getName()) == null)) {
                    str4 = name3.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str4, "toLowerCase(...)");
                }
                return eyd3OXAZgV.OooO0o0(str2, str4);
            default:
                MasterDocsEntity masterDocsEntity9 = (MasterDocsEntity) obj2;
                Long l3 = null;
                Long valueOf3 = masterDocsEntity9 != null ? Long.valueOf(masterDocsEntity9.getLength()) : null;
                MasterDocsEntity masterDocsEntity10 = (MasterDocsEntity) obj;
                if (masterDocsEntity10 != null) {
                    l3 = Long.valueOf(masterDocsEntity10.getLength());
                }
                return eyd3OXAZgV.OooO0o0(valueOf3, l3);
        }
    }
}
