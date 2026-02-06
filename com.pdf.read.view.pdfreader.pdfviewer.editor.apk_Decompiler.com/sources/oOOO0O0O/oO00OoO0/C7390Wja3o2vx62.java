package oOOO0O0O.oO00Ooo0;

import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00OoOo.C7372OyIbF7L6XB;
import oOOO0O0O.oO00Ooo.C7386Wja3o2vx62;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;
import oOOO0O0O.oO0OOO00.HISPj7KHQ7;
import oOOO0O0O.oO0OoOo0.C7973OyIbF7L6XB;
import oOOO0O0O.oO0oOOOo.C8280BsUTWEAMAI;
import oOOO0O0O.oO0oOOOo.C8287eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9558OooO;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9560OooO0O0;
import oOOO0O0O.oOOoOOO0.C9561OooO0OO;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9564OooO0o0;
import oOOO0O0O.oOOoOOO0.C9565OooO0oO;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9567OooOO0;
import oOOO0O0O.oOOoOOO0.C9568OooOO0O;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO00Ooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7390Wja3o2vx62 implements C9568OooOO0O, Closeable {
    public static final byte[] o000;
    public static final byte[] o0000OO;
    public static final byte[] o0000OO0;
    public static final byte[] o0000OOO = {32};
    public static final byte[] o0000OOo = {37};
    public static final byte[] o0000Oo;
    public static final byte[] o0000Oo0 = {-10, -28, -4, -33};
    public static final byte[] o0000OoO;
    public static final byte[] o0000o;
    public static final byte[] o0000o0;
    public static final byte[] o0000o0O;
    public static final byte[] o0000o0o;
    public static final byte[] o0000oO0;
    public static final byte[] o0000oOO;
    public static final byte[] o0000oOo;
    public static final byte[] o0000oo0;
    public static final byte[] o0000ooO;
    public static final byte[] o000O000;
    private final Set<C9574Wja3o2vx62> actualsAdded = new HashSet();
    private C9557HISPj7KHQ7 byteRangeArray;
    private long byteRangeLength;
    private long byteRangeOffset;
    private C9564OooO0o0 currentObjectKey = null;
    private HISPj7KHQ7 fdfDocument;
    private final NumberFormat formatXrefGeneration;
    private final NumberFormat formatXrefOffset;
    private byte[] incrementPart;
    private C8280BsUTWEAMAI incrementalInput;
    private OutputStream incrementalOutput;
    private boolean incrementalUpdate = false;
    private final Map<C9564OooO0o0, C9574Wja3o2vx62> keyObject = new HashMap();
    private long number = 0;
    private final Map<C9574Wja3o2vx62, C9564OooO0o0> objectKeys = new Hashtable();
    private final Deque<C9574Wja3o2vx62> objectsToWrite = new LinkedList();
    private final Set<C9574Wja3o2vx62> objectsToWriteSet = new HashSet();
    private OutputStream output;
    private C7386Wja3o2vx62 pdDocument = null;
    private boolean reachedSignature = false;
    private oOOO0O0O.oO0OOOOo.HISPj7KHQ7 signatureInterface;
    private long signatureLength;
    private long signatureOffset;
    private C7389HISPj7KHQ7 standardOutput;
    private long startxref = 0;
    private boolean willEncrypt = false;
    private final Set<C9574Wja3o2vx62> writtenObjects = new HashSet();
    private final List<eyd3OXAZgV> xRefEntries = new ArrayList();

    static {
        Charset charset = C7421HISPj7KHQ7.HISPj7KHQ7;
        o0000OO0 = "<<".getBytes(charset);
        o0000OO = ">>".getBytes(charset);
        "PDF-1.4".getBytes(charset);
        o0000Oo = "%%EOF".getBytes(charset);
        o0000OoO = "R".getBytes(charset);
        o0000o0 = "xref".getBytes(charset);
        o0000o0O = "f".getBytes(charset);
        o0000o0o = dc.q.getBytes(charset);
        o0000o = "trailer".getBytes(charset);
        o0000oO0 = "startxref".getBytes(charset);
        o0000oOO = "obj".getBytes(charset);
        o0000oOo = "endobj".getBytes(charset);
        o0000oo0 = d9.i.d.getBytes(charset);
        o0000ooO = d9.i.e.getBytes(charset);
        o000 = "stream".getBytes(charset);
        o000O000 = "endstream".getBytes(charset);
    }

    public C7390Wja3o2vx62(BufferedOutputStream bufferedOutputStream) {
        Locale locale = Locale.US;
        this.formatXrefOffset = new DecimalFormat("0000000000", DecimalFormatSymbols.getInstance(locale));
        this.formatXrefGeneration = new DecimalFormat("00000", DecimalFormatSymbols.getInstance(locale));
        this.output = bufferedOutputStream;
        this.standardOutput = new C7389HISPj7KHQ7(this.output);
    }

    public final void DxDJysLV5r(C9555BsUTWEAMAI bsUTWEAMAI) {
        this.standardOutput.write(o0000o);
        this.standardOutput.eyd3OXAZgV();
        C9556DxDJysLV5r OoooOoO = bsUTWEAMAI.OoooOoO();
        Collections.sort(this.xRefEntries);
        OoooOoO.o0000O(C9559OooO00o.o00O0oO, ((eyd3OXAZgV) C3038OoooO.OooO00o(1, this.xRefEntries)).HISPj7KHQ7().Wja3o2vx62() + 1);
        if (!this.incrementalUpdate) {
            OoooOoO.o0000oO(C9559OooO00o.o00O0OOO);
        }
        if (!bsUTWEAMAI.o0O0O00()) {
            OoooOoO.o0000oO(C9559OooO00o.o00OOO00);
        }
        OoooOoO.o0000oO(C9559OooO00o.o000Oo0O);
        C9557HISPj7KHQ7 Oooo000 = OoooOoO.Oooo000(C9559OooO00o.o000o0o);
        if (Oooo000 != null) {
            Oooo000.OooOOO();
        }
        OoooOoO.OooO0O0(this);
    }

    public final C9564OooO0o0 OooO0O0(C9574Wja3o2vx62 wja3o2vx62) {
        C9574Wja3o2vx62 Oooo00O = wja3o2vx62 instanceof C9562OooO0Oo ? ((C9562OooO0Oo) wja3o2vx62).Oooo00O() : wja3o2vx62;
        C9564OooO0o0 oooO0o0 = this.objectKeys.get(wja3o2vx62);
        if (oooO0o0 == null && Oooo00O != null) {
            oooO0o0 = this.objectKeys.get(Oooo00O);
        }
        if (oooO0o0 != null) {
            return oooO0o0;
        }
        long j = this.number + 1;
        this.number = j;
        C9564OooO0o0 oooO0o02 = new C9564OooO0o0(j, 0);
        this.objectKeys.put(wja3o2vx62, oooO0o02);
        if (Oooo00O != null) {
            this.objectKeys.put(Oooo00O, oooO0o02);
        }
        return oooO0o02;
    }

    public final void OooO0oo(C9557HISPj7KHQ7 hISPj7KHQ7) {
        this.standardOutput.write(o0000oo0);
        Iterator it2 = hISPj7KHQ7.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) it2.next();
            if (wja3o2vx62 instanceof C9556DxDJysLV5r) {
                if (wja3o2vx62.OooO0oo()) {
                    OooOOOo((C9556DxDJysLV5r) wja3o2vx62);
                } else {
                    Wja3o2vx62(wja3o2vx62);
                    o000oOoO(wja3o2vx62);
                }
            } else if (wja3o2vx62 instanceof C9562OooO0Oo) {
                C9574Wja3o2vx62 Oooo00O = ((C9562OooO0Oo) wja3o2vx62).Oooo00O();
                if (this.willEncrypt || this.incrementalUpdate || (Oooo00O instanceof C9556DxDJysLV5r) || Oooo00O == null) {
                    Wja3o2vx62(wja3o2vx62);
                    o000oOoO(wja3o2vx62);
                } else {
                    Oooo00O.OooO0O0(this);
                }
            } else if (wja3o2vx62 == null) {
                Oooo00O(C9560OooO0O0.o0000OO);
            } else {
                wja3o2vx62.OooO0O0(this);
            }
            i++;
            if (it2.hasNext()) {
                if (i % 10 == 0) {
                    this.standardOutput.eyd3OXAZgV();
                } else {
                    this.standardOutput.write(o0000OOO);
                }
            }
        }
        this.standardOutput.write(o0000ooO);
        this.standardOutput.eyd3OXAZgV();
    }

    public final void OooOOO(C9576eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.OooOo0o(this.standardOutput);
    }

    public final void OooOOOo(C9556DxDJysLV5r dxDJysLV5r) {
        if (!this.reachedSignature) {
            C9574Wja3o2vx62 o0Oo0oo = dxDJysLV5r.o0Oo0oo(C9559OooO00o.o00OO0);
            if (C9559OooO00o.o00O0o.equals(o0Oo0oo) || C9559OooO00o.o000Oo0o.equals(o0Oo0oo)) {
                this.reachedSignature = true;
            }
        }
        this.standardOutput.write(o0000OO0);
        this.standardOutput.eyd3OXAZgV();
        for (Map.Entry entry : dxDJysLV5r.o0000OO0.entrySet()) {
            C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) entry.getValue();
            if (wja3o2vx62 != null) {
                C9559OooO00o oooO00o = (C9559OooO00o) entry.getKey();
                oooO00o.getClass();
                oooO00o.OooOoOO(this.standardOutput);
                this.standardOutput.write(o0000OOO);
                if (wja3o2vx62 instanceof C9556DxDJysLV5r) {
                    C9556DxDJysLV5r dxDJysLV5r2 = (C9556DxDJysLV5r) wja3o2vx62;
                    if (!this.incrementalUpdate) {
                        C9559OooO00o oooO00o2 = C9559OooO00o.oo0O;
                        C9574Wja3o2vx62 o0Oo0oo2 = dxDJysLV5r2.o0Oo0oo(oooO00o2);
                        if (o0Oo0oo2 != null && !oooO00o2.equals(entry.getKey())) {
                            o0Oo0oo2.OooOOO();
                        }
                        C9559OooO00o oooO00o3 = C9559OooO00o.o00O0OoO;
                        C9574Wja3o2vx62 o0Oo0oo3 = dxDJysLV5r2.o0Oo0oo(oooO00o3);
                        if (o0Oo0oo3 != null && !oooO00o3.equals(entry.getKey())) {
                            o0Oo0oo3.OooOOO();
                        }
                    }
                    if (dxDJysLV5r2.OooO0oo()) {
                        OooOOOo(dxDJysLV5r2);
                    } else {
                        Wja3o2vx62(dxDJysLV5r2);
                        o000oOoO(dxDJysLV5r2);
                    }
                } else if (wja3o2vx62 instanceof C9562OooO0Oo) {
                    C9574Wja3o2vx62 Oooo00O = ((C9562OooO0Oo) wja3o2vx62).Oooo00O();
                    if (this.willEncrypt || this.incrementalUpdate || (Oooo00O instanceof C9556DxDJysLV5r) || Oooo00O == null) {
                        Wja3o2vx62(wja3o2vx62);
                        o000oOoO(wja3o2vx62);
                    } else {
                        Oooo00O.OooO0O0(this);
                    }
                } else if (this.reachedSignature && C9559OooO00o.o000O0Oo.equals(entry.getKey())) {
                    this.signatureOffset = this.standardOutput.Wja3o2vx62();
                    wja3o2vx62.OooO0O0(this);
                    this.signatureLength = this.standardOutput.Wja3o2vx62() - this.signatureOffset;
                } else if (!this.reachedSignature || !C9559OooO00o.o000.equals(entry.getKey())) {
                    wja3o2vx62.OooO0O0(this);
                } else {
                    this.byteRangeArray = (C9557HISPj7KHQ7) entry.getValue();
                    this.byteRangeOffset = this.standardOutput.Wja3o2vx62() + 1;
                    wja3o2vx62.OooO0O0(this);
                    this.byteRangeLength = (this.standardOutput.Wja3o2vx62() - 1) - this.byteRangeOffset;
                    this.reachedSignature = false;
                }
                this.standardOutput.eyd3OXAZgV();
            }
        }
        this.standardOutput.write(o0000OO);
        this.standardOutput.eyd3OXAZgV();
    }

    public final void OooOOoo(C9555BsUTWEAMAI bsUTWEAMAI) {
        if (!this.incrementalUpdate) {
            this.standardOutput.write(("%PDF-" + bsUTWEAMAI.o00ooo()).getBytes(C7421HISPj7KHQ7.DxDJysLV5r));
            this.standardOutput.eyd3OXAZgV();
            this.standardOutput.write(o0000OOo);
            this.standardOutput.write(o0000Oo0);
            this.standardOutput.eyd3OXAZgV();
        } else {
            this.standardOutput.write(C7389HISPj7KHQ7.o0000OO0);
        }
        C9556DxDJysLV5r OoooOoO = bsUTWEAMAI.OoooOoO();
        C9556DxDJysLV5r Oooo00O = OoooOoO.Oooo00O(C9559OooO00o.o00O0o00);
        C9556DxDJysLV5r Oooo00O2 = OoooOoO.Oooo00O(C9559OooO00o.o000oo0O);
        C9556DxDJysLV5r Oooo00O3 = OoooOoO.Oooo00O(C9559OooO00o.o000OooO);
        if (Oooo00O != null) {
            Wja3o2vx62(Oooo00O);
        }
        if (Oooo00O2 != null) {
            Wja3o2vx62(Oooo00O2);
        }
        while (this.objectsToWrite.size() > 0) {
            C9574Wja3o2vx62 removeFirst = this.objectsToWrite.removeFirst();
            this.objectsToWriteSet.remove(removeFirst);
            eyd3OXAZgV(removeFirst);
        }
        int i = 0;
        this.willEncrypt = false;
        if (Oooo00O3 != null) {
            Wja3o2vx62(Oooo00O3);
        }
        while (this.objectsToWrite.size() > 0) {
            C9574Wja3o2vx62 removeFirst2 = this.objectsToWrite.removeFirst();
            this.objectsToWriteSet.remove(removeFirst2);
            eyd3OXAZgV(removeFirst2);
        }
        C9556DxDJysLV5r OoooOoO2 = bsUTWEAMAI.OoooOoO();
        long o0O0O00 = OoooOoO2 != null ? OoooOoO2.o0O0O00(C9559OooO00o.o00OOO00) : -1;
        if (this.incrementalUpdate || bsUTWEAMAI.o0O0O00()) {
            if (bsUTWEAMAI.o0O0O00() || o0O0O00 != -1) {
                C7372OyIbF7L6XB oyIbF7L6XB = new C7372OyIbF7L6XB(bsUTWEAMAI);
                for (eyd3OXAZgV HISPj7KHQ7 : this.xRefEntries) {
                    oyIbF7L6XB.HISPj7KHQ7(HISPj7KHQ7);
                }
                C9556DxDJysLV5r OoooOoO3 = bsUTWEAMAI.OoooOoO();
                if (this.incrementalUpdate) {
                    OoooOoO3.o0000O(C9559OooO00o.o00O0OOO, bsUTWEAMAI.o000oOoO());
                } else {
                    OoooOoO3.o0000oO(C9559OooO00o.o00O0OOO);
                }
                oyIbF7L6XB.Wja3o2vx62(OoooOoO3);
                oyIbF7L6XB.DxDJysLV5r(this.number + 2);
                this.startxref = this.standardOutput.Wja3o2vx62();
                eyd3OXAZgV(oyIbF7L6XB.eyd3OXAZgV());
            }
            if (!bsUTWEAMAI.o0O0O00() || o0O0O00 != -1) {
                C9556DxDJysLV5r OoooOoO4 = bsUTWEAMAI.OoooOoO();
                OoooOoO4.o0000O(C9559OooO00o.o00O0OOO, bsUTWEAMAI.o000oOoO());
                if (o0O0O00 != -1) {
                    C9559OooO00o oooO00o = C9559OooO00o.o00OOO00;
                    OoooOoO4.o0000oO(oooO00o);
                    OoooOoO4.o0000O(oooO00o, this.startxref);
                }
                OyIbF7L6XB();
                DxDJysLV5r(bsUTWEAMAI);
            }
        } else {
            OyIbF7L6XB();
            DxDJysLV5r(bsUTWEAMAI);
        }
        this.standardOutput.write(o0000oO0);
        this.standardOutput.eyd3OXAZgV();
        C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
        String valueOf = String.valueOf(this.startxref);
        Charset charset = C7421HISPj7KHQ7.DxDJysLV5r;
        hISPj7KHQ7.write(valueOf.getBytes(charset));
        this.standardOutput.eyd3OXAZgV();
        this.standardOutput.write(o0000Oo);
        this.standardOutput.eyd3OXAZgV();
        if (!this.incrementalUpdate) {
            return;
        }
        if (this.signatureOffset == 0 || this.byteRangeOffset == 0) {
            C4651Wja3o2vx62.OooOOOO(new C8287eyd3OXAZgV(this.incrementalInput), this.incrementalOutput);
            this.incrementalOutput.write(((ByteArrayOutputStream) this.output).toByteArray());
            return;
        }
        long length = this.incrementalInput.length();
        long j = this.signatureOffset;
        long j2 = this.signatureLength + j;
        long Wja3o2vx62 = (this.standardOutput.Wja3o2vx62() - (this.signatureLength + length)) - (this.signatureOffset - length);
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("0 ", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, j);
        OooOO0o.append(j2);
        OooOO0o.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        OooOO0o.append(Wja3o2vx62);
        OooOO0o.append(d9.i.e);
        String sb = OooOO0o.toString();
        this.byteRangeArray.o000000(0, C9571OyIbF7L6XB.o0000OO0);
        this.byteRangeArray.o000000(1, C9571OyIbF7L6XB.Oooo00O(j));
        this.byteRangeArray.o000000(2, C9571OyIbF7L6XB.Oooo00O(j2));
        this.byteRangeArray.o000000(3, C9571OyIbF7L6XB.Oooo00O(Wja3o2vx62));
        if (((long) sb.length()) <= this.byteRangeLength) {
            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.output;
            byteArrayOutputStream.flush();
            this.incrementPart = byteArrayOutputStream.toByteArray();
            byte[] bytes = sb.getBytes(charset);
            while (true) {
                long j3 = (long) i;
                if (j3 < this.byteRangeLength) {
                    if (i >= bytes.length) {
                        this.incrementPart[(int) ((this.byteRangeOffset + j3) - length)] = 32;
                    } else {
                        this.incrementPart[(int) ((this.byteRangeOffset + j3) - length)] = bytes[i];
                    }
                    i++;
                } else {
                    return;
                }
            }
        } else {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Can't write new byteRange '", sb, "' not enough space: byteRange.length(): ");
            OooOOO0.append(sb.length());
            OooOOO0.append(", byteRangeLength: ");
            OooOOO0.append(this.byteRangeLength);
            throw new IOException(OooOOO0.toString());
        }
    }

    public final void OooOo0o(C9572R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.OoooO00(this.standardOutput);
    }

    public final void OooOoOO(C9571OyIbF7L6XB oyIbF7L6XB) {
        oyIbF7L6XB.OoooO00(this.standardOutput);
    }

    public final void Oooo000(C9559OooO00o oooO00o) {
        oooO00o.OooOoOO(this.standardOutput);
    }

    public final void Oooo00O(C9560OooO0O0 oooO0O0) {
        C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
        oooO0O0.getClass();
        hISPj7KHQ7.write(C9560OooO0O0.o0000OO0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086 A[LOOP:2: B:27:0x0084->B:28:0x0086, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0o(oOOO0O0O.oOOoOOO0.C9558OooO r11) {
        /*
            r10 = this;
            boolean r0 = r10.willEncrypt
            if (r0 == 0) goto L_0x0035
            oOOO0O0O.oO00Ooo.Wja3o2vx62 r0 = r10.pdDocument
            oOOO0O0O.oO0OoOo0.eyd3OXAZgV r0 = r0.OyIbF7L6XB()
            oOOO0O0O.oO0OoOo0.OyIbF7L6XB r1 = r0.OooO00o()
            oOOO0O0O.oOOoOOO0.OooO0o0 r0 = r10.currentObjectKey
            long r2 = r0.Wja3o2vx62()
            oOOO0O0O.oOOoOOO0.OooO0o0 r0 = r10.currentObjectKey
            int r0 = r0.HISPj7KHQ7()
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            byte[] r4 = r11.OooOOOo()
            r6.<init>(r4)
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            long r4 = (long) r0
            r8 = 0
            r7 = r9
            r1.DxDJysLV5r(r2, r4, r6, r7, r8)
            byte[] r0 = r9.toByteArray()
            r11.Oooo000(r0)
        L_0x0035:
            oOOO0O0O.oO00Ooo0.HISPj7KHQ7 r0 = r10.standardOutput
            byte[] r1 = r11.OooOOOo()
            boolean r11 = r11.OooOo0o()
            r2 = 0
            if (r11 != 0) goto L_0x0057
            int r3 = r1.length
            r4 = r2
        L_0x0044:
            if (r4 >= r3) goto L_0x0057
            byte r5 = r1[r4]
            if (r5 >= 0) goto L_0x004b
            goto L_0x007e
        L_0x004b:
            r6 = 13
            if (r5 == r6) goto L_0x007e
            r6 = 10
            if (r5 != r6) goto L_0x0054
            goto L_0x007e
        L_0x0054:
            int r4 = r4 + 1
            goto L_0x0044
        L_0x0057:
            if (r11 != 0) goto L_0x007e
            r11 = 40
            r0.write(r11)
            int r3 = r1.length
        L_0x005f:
            r4 = 41
            if (r2 >= r3) goto L_0x007a
            byte r5 = r1[r2]
            r6 = 92
            if (r5 == r11) goto L_0x0071
            if (r5 == r4) goto L_0x0071
            if (r5 == r6) goto L_0x0071
            r0.write(r5)
            goto L_0x0077
        L_0x0071:
            r0.write(r6)
            r0.write(r5)
        L_0x0077:
            int r2 = r2 + 1
            goto L_0x005f
        L_0x007a:
            r0.write(r4)
            goto L_0x0093
        L_0x007e:
            r11 = 60
            r0.write(r11)
            int r11 = r1.length
        L_0x0084:
            if (r2 >= r11) goto L_0x008e
            byte r3 = r1[r2]
            oOOO0O0O.oO00o0Oo.C7423Wja3o2vx62.HISPj7KHQ7(r3, r0)
            int r2 = r2 + 1
            goto L_0x0084
        L_0x008e:
            r11 = 62
            r0.write(r11)
        L_0x0093:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62.Oooo0o(oOOO0O0O.oOOoOOO0.OooO):void");
    }

    public final void Oooo0o0(C9566OooO0oo oooO0oo) {
        if (this.willEncrypt) {
            C7973OyIbF7L6XB OooO00o = this.pdDocument.OyIbF7L6XB().OooO00o();
            long Wja3o2vx62 = this.currentObjectKey.Wja3o2vx62();
            int HISPj7KHQ7 = this.currentObjectKey.HISPj7KHQ7();
            C8287eyd3OXAZgV o0000o02 = oooO0oo.o0000o0();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4651Wja3o2vx62.OooOOOO(o0000o02, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            C9565OooO0oO o0000o0O2 = oooO0oo.o0000o0O();
            try {
                OooO00o.DxDJysLV5r(Wja3o2vx62, (long) HISPj7KHQ7, byteArrayInputStream, o0000o0O2, false);
            } finally {
                o0000o0O2.close();
            }
        }
        C8287eyd3OXAZgV eyd3oxazgv = null;
        try {
            OooOOOo(oooO0oo);
            this.standardOutput.write(o000);
            C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
            byte[] bArr = C7389HISPj7KHQ7.o0000OO0;
            hISPj7KHQ7.write(bArr);
            eyd3oxazgv = oooO0oo.o0000o0();
            C4651Wja3o2vx62.OooOOOO(eyd3oxazgv, this.standardOutput);
            this.standardOutput.write(bArr);
            this.standardOutput.write(o000O000);
            this.standardOutput.eyd3OXAZgV();
            eyd3oxazgv.close();
        } catch (Throwable th) {
            if (eyd3oxazgv != null) {
                eyd3oxazgv.close();
            }
            throw th;
        }
    }

    public final void OoooO00(C7386Wja3o2vx62 wja3o2vx62) {
        C9557HISPj7KHQ7 hISPj7KHQ7;
        long currentTimeMillis = wja3o2vx62.DxDJysLV5r() == null ? System.currentTimeMillis() : wja3o2vx62.DxDJysLV5r().longValue();
        this.pdDocument = wja3o2vx62;
        if (this.incrementalUpdate) {
            try {
                C9555BsUTWEAMAI eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                Set<C9564OooO0o0> keySet = eyd3OXAZgV.o0OOO0o().keySet();
                long Oooo0o0 = wja3o2vx62.eyd3OXAZgV().Oooo0o0();
                for (C9564OooO0o0 oooO0o0 : keySet) {
                    if (oooO0o0 != null) {
                        C9574Wja3o2vx62 Oooo00O = eyd3OXAZgV.OoooO00(oooO0o0).Oooo00O();
                        if (Oooo00O != null && !(Oooo00O instanceof C9561OooO0OO)) {
                            this.objectKeys.put(Oooo00O, oooO0o0);
                            this.keyObject.put(oooO0o0, Oooo00O);
                        }
                        long Wja3o2vx62 = oooO0o0.Wja3o2vx62();
                        if (Wja3o2vx62 > Oooo0o0) {
                            Oooo0o0 = Wja3o2vx62;
                        }
                    }
                }
                this.number = Oooo0o0;
            } catch (IOException e) {
                Log.e("PdfBox-Android", e.getMessage(), e);
            }
        }
        boolean z = true;
        if (wja3o2vx62.OooO0oo()) {
            this.willEncrypt = false;
            wja3o2vx62.eyd3OXAZgV().OoooOoO().o0000oO(C9559OooO00o.o000OooO);
        } else if (this.pdDocument.OyIbF7L6XB() == null) {
            this.willEncrypt = false;
        } else if (this.incrementalUpdate) {
            this.willEncrypt = true;
        } else {
            this.pdDocument.OyIbF7L6XB().OooO00o();
            throw new IllegalStateException("PDF contains an encryption dictionary, please remove it with setAllSecurityToBeRemoved() or set a protection policy with protect()");
        }
        C9555BsUTWEAMAI eyd3OXAZgV2 = this.pdDocument.eyd3OXAZgV();
        C9556DxDJysLV5r OoooOoO = eyd3OXAZgV2.OoooOoO();
        C9574Wja3o2vx62 o000oOoO = OoooOoO.o000oOoO(C9559OooO00o.o000o0o);
        if (o000oOoO instanceof C9557HISPj7KHQ7) {
            hISPj7KHQ7 = (C9557HISPj7KHQ7) o000oOoO;
            if (hISPj7KHQ7.size() == 2) {
                z = false;
            }
        } else {
            hISPj7KHQ7 = null;
        }
        if (hISPj7KHQ7 != null && hISPj7KHQ7.size() == 2) {
            z = false;
        }
        if (z || this.incrementalUpdate) {
            try {
                MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
                instance.update(Long.toString(currentTimeMillis).getBytes(C7421HISPj7KHQ7.DxDJysLV5r));
                C9556DxDJysLV5r Oooo00O2 = OoooOoO.Oooo00O(C9559OooO00o.o000oo0O);
                if (Oooo00O2 != null) {
                    for (C9574Wja3o2vx62 obj : Oooo00O2.o0000OO0.values()) {
                        instance.update(obj.toString().getBytes(C7421HISPj7KHQ7.DxDJysLV5r));
                    }
                }
                C9558OooO oooO = z ? new C9558OooO(instance.digest()) : (C9558OooO) hISPj7KHQ7.Oooo0o0(0);
                C9558OooO oooO2 = z ? oooO : new C9558OooO(instance.digest());
                C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
                hISPj7KHQ72.OooOoOO(oooO);
                hISPj7KHQ72.OooOoOO(oooO2);
                OoooOoO.o000OO(C9559OooO00o.o000o0o, hISPj7KHQ72);
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
        OooOOoo(eyd3OXAZgV2);
    }

    public final void OyIbF7L6XB() {
        this.xRefEntries.add(eyd3OXAZgV.Wja3o2vx62());
        Collections.sort(this.xRefEntries);
        this.startxref = this.standardOutput.Wja3o2vx62();
        this.standardOutput.write(o0000o0);
        this.standardOutput.eyd3OXAZgV();
        List<eyd3OXAZgV> list = this.xRefEntries;
        ArrayList arrayList = new ArrayList();
        long j = -2;
        long j2 = 1;
        for (eyd3OXAZgV HISPj7KHQ7 : list) {
            long Wja3o2vx62 = HISPj7KHQ7.HISPj7KHQ7().Wja3o2vx62();
            if (Wja3o2vx62 == j + 1) {
                j2++;
            } else if (j != -2) {
                arrayList.add(Long.valueOf((j - j2) + 1));
                arrayList.add(Long.valueOf(j2));
                j2 = 1;
            }
            j = Wja3o2vx62;
        }
        if (list.size() > 0) {
            arrayList.add(Long.valueOf((j - j2) + 1));
            arrayList.add(Long.valueOf(j2));
        }
        Long[] lArr = (Long[]) arrayList.toArray(new Long[arrayList.size()]);
        int length = lArr.length;
        if (length % 2 == 0) {
            int i = 0;
            for (int i2 = 0; i2 < length; i2 += 2) {
                long longValue = lArr[i2 + 1].longValue();
                long longValue2 = lArr[i2].longValue();
                C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
                String valueOf = String.valueOf(longValue2);
                Charset charset = C7421HISPj7KHQ7.DxDJysLV5r;
                hISPj7KHQ7.write(valueOf.getBytes(charset));
                C7389HISPj7KHQ7 hISPj7KHQ72 = this.standardOutput;
                byte[] bArr = o0000OOO;
                hISPj7KHQ72.write(bArr);
                this.standardOutput.write(String.valueOf(longValue).getBytes(charset));
                this.standardOutput.eyd3OXAZgV();
                int i3 = 0;
                while (((long) i3) < longValue) {
                    int i4 = i + 1;
                    eyd3OXAZgV eyd3oxazgv = this.xRefEntries.get(i);
                    String format = this.formatXrefOffset.format(eyd3oxazgv.eyd3OXAZgV());
                    String format2 = this.formatXrefGeneration.format((long) eyd3oxazgv.HISPj7KHQ7().HISPj7KHQ7());
                    C7389HISPj7KHQ7 hISPj7KHQ73 = this.standardOutput;
                    Charset charset2 = C7421HISPj7KHQ7.DxDJysLV5r;
                    hISPj7KHQ73.write(format.getBytes(charset2));
                    this.standardOutput.write(bArr);
                    this.standardOutput.write(format2.getBytes(charset2));
                    this.standardOutput.write(bArr);
                    this.standardOutput.write(eyd3oxazgv.DxDJysLV5r() ? o0000o0O : o0000o0o);
                    this.standardOutput.write(C7389HISPj7KHQ7.o0000OO0);
                    i3++;
                    i = i4;
                }
            }
        }
    }

    public final void Wja3o2vx62(C9574Wja3o2vx62 wja3o2vx62) {
        C9564OooO0o0 oooO0o0;
        C9574Wja3o2vx62 Oooo00O = wja3o2vx62 instanceof C9562OooO0Oo ? ((C9562OooO0Oo) wja3o2vx62).Oooo00O() : wja3o2vx62;
        if (!this.writtenObjects.contains(wja3o2vx62) && !this.objectsToWriteSet.contains(wja3o2vx62) && !this.actualsAdded.contains(Oooo00O)) {
            if (!(Oooo00O == null || (oooO0o0 = this.objectKeys.get(Oooo00O)) == null)) {
                C9574Wja3o2vx62 wja3o2vx622 = this.keyObject.get(oooO0o0);
                boolean z = false;
                if (!(wja3o2vx62 instanceof C9567OooOO0 ? ((C9567OooOO0) wja3o2vx62).Wja3o2vx62() : false)) {
                    if (wja3o2vx622 instanceof C9567OooOO0) {
                        z = ((C9567OooOO0) wja3o2vx622).Wja3o2vx62();
                    }
                    if (!z) {
                        return;
                    }
                }
            }
            this.objectsToWrite.add(wja3o2vx62);
            this.objectsToWriteSet.add(wja3o2vx62);
            if (Oooo00O != null) {
                this.actualsAdded.add(Oooo00O);
            }
        }
    }

    public final void close() {
        C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.close();
        }
        OutputStream outputStream = this.incrementalOutput;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    public final void eyd3OXAZgV(C9574Wja3o2vx62 wja3o2vx62) {
        this.writtenObjects.add(wja3o2vx62);
        this.currentObjectKey = OooO0O0(wja3o2vx62);
        this.xRefEntries.add(new eyd3OXAZgV(this.standardOutput.Wja3o2vx62(), wja3o2vx62, this.currentObjectKey));
        C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
        String valueOf = String.valueOf(this.currentObjectKey.Wja3o2vx62());
        Charset charset = C7421HISPj7KHQ7.DxDJysLV5r;
        hISPj7KHQ7.write(valueOf.getBytes(charset));
        C7389HISPj7KHQ7 hISPj7KHQ72 = this.standardOutput;
        byte[] bArr = o0000OOO;
        hISPj7KHQ72.write(bArr);
        this.standardOutput.write(String.valueOf(this.currentObjectKey.HISPj7KHQ7()).getBytes(charset));
        this.standardOutput.write(bArr);
        this.standardOutput.write(o0000oOO);
        this.standardOutput.eyd3OXAZgV();
        wja3o2vx62.OooO0O0(this);
        this.standardOutput.eyd3OXAZgV();
        this.standardOutput.write(o0000oOo);
        this.standardOutput.eyd3OXAZgV();
    }

    public final void o000oOoO(C9574Wja3o2vx62 wja3o2vx62) {
        C9564OooO0o0 OooO0O0 = OooO0O0(wja3o2vx62);
        C7389HISPj7KHQ7 hISPj7KHQ7 = this.standardOutput;
        String valueOf = String.valueOf(OooO0O0.Wja3o2vx62());
        Charset charset = C7421HISPj7KHQ7.DxDJysLV5r;
        hISPj7KHQ7.write(valueOf.getBytes(charset));
        C7389HISPj7KHQ7 hISPj7KHQ72 = this.standardOutput;
        byte[] bArr = o0000OOO;
        hISPj7KHQ72.write(bArr);
        this.standardOutput.write(String.valueOf(OooO0O0.HISPj7KHQ7()).getBytes(charset));
        this.standardOutput.write(bArr);
        this.standardOutput.write(o0000OoO);
    }
}
