package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO0oo00.C9154BsUTWEAMAI;
import oOOO0O0O.oOO0oo00.C9155DxDJysLV5r;
import oOOO0O0O.oOO0oo00.C9158OooO00o;
import oOOO0O0O.oOO0oo00.C9159OooO0O0;
import oOOO0O0O.oOO0oo00.C9161OooO0Oo;
import oOOO0O0O.oOO0oo00.C9163OooO0o0;
import oOOO0O0O.oOO0oo00.C9172OooOOOo;
import oOOO0O0O.oOO0oo00.C9178OyIbF7L6XB;
import oOOO0O0O.oOO0oo00.C9180SJowARcXwM;
import oOOO0O0O.oOO0oo00.C9182cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;
    private List<XMSSNode> authenticationPath;
    private int index;
    private int k;
    private Map<Integer, XMSSNode> keep;
    private transient int maxIndex;
    private Map<Integer, LinkedList<XMSSNode>> retain;
    private XMSSNode root;
    private Stack<XMSSNode> stack;
    private final List<BDSTreeHash> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient C9159OooO0O0 wotsPlus;

    private BDS(C9159OooO0O0 oooO0O0, int i, int i2, int i3) {
        this.wotsPlus = oooO0O0;
        this.treeHeight = i;
        this.maxIndex = i3;
        this.k = i2;
        if (i2 <= i && i2 >= 2) {
            int i4 = i - i2;
            if (i4 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    this.treeHashInstances.add(new BDSTreeHash(i5));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash next : this.treeHashInstances) {
            if (!next.isFinished() && next.isInitialized()) {
                if (bDSTreeHash == null || next.getHeight() < bDSTreeHash.getHeight() || (next.getHeight() == bDSTreeHash.getHeight() && next.getIndexLeaf() < bDSTreeHash.getIndexLeaf())) {
                    bDSTreeHash = next;
                }
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        if (oooO00o != null) {
            C9180SJowARcXwM sJowARcXwM = new C9180SJowARcXwM((C9182cWbN6pumKk) ((C9182cWbN6pumKk) new C9182cWbN6pumKk().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV()));
            C9154BsUTWEAMAI bsUTWEAMAI = new C9154BsUTWEAMAI((C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV()));
            int i = 0;
            while (i < (1 << this.treeHeight)) {
                C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
                oyIbF7L6XB.OooO0o0(i);
                oyIbF7L6XB.OooO0OO(oooO00o.BsUTWEAMAI());
                oyIbF7L6XB.OooO0Oo(oooO00o.R7N8DF4OVS());
                C9158OooO00o oooO00o2 = new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB.R7N8DF4OVS(oooO00o.HISPj7KHQ7()));
                C9159OooO0O0 oooO0O0 = this.wotsPlus;
                oooO0O0.cWbN6pumKk(oooO0O0.R7N8DF4OVS(bArr2, oooO00o2), bArr);
                C9163OooO0o0 DxDJysLV5r = this.wotsPlus.DxDJysLV5r(oooO00o2);
                C9182cWbN6pumKk cwbn6pumkk = (C9182cWbN6pumKk) ((C9182cWbN6pumKk) new C9182cWbN6pumKk().cWbN6pumKk(sJowARcXwM.Wja3o2vx62())).SJowARcXwM(sJowARcXwM.eyd3OXAZgV());
                cwbn6pumkk.OooO0OO(i);
                cwbn6pumkk.OooO0Oo(sJowARcXwM.R7N8DF4OVS());
                cwbn6pumkk.OooO0o0(sJowARcXwM.cWbN6pumKk());
                C9180SJowARcXwM sJowARcXwM2 = new C9180SJowARcXwM((C9182cWbN6pumKk) cwbn6pumkk.R7N8DF4OVS(sJowARcXwM.HISPj7KHQ7()));
                XMSSNode Oooo0 = Wja3o2vx62.Oooo0(this.wotsPlus, DxDJysLV5r, sJowARcXwM2);
                C9155DxDJysLV5r dxDJysLV5r = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI.eyd3OXAZgV());
                dxDJysLV5r.OooO0Oo(i);
                bsUTWEAMAI = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(bsUTWEAMAI.HISPj7KHQ7()));
                while (!this.stack.isEmpty() && this.stack.peek().getHeight() == Oooo0.getHeight()) {
                    int height = i / (1 << Oooo0.getHeight());
                    if (height == 1) {
                        this.authenticationPath.add(Oooo0);
                    }
                    if (height == 3 && Oooo0.getHeight() < this.treeHeight - this.k) {
                        this.treeHashInstances.get(Oooo0.getHeight()).setNode(Oooo0);
                    }
                    if (height >= 3 && (height & 1) == 1 && Oooo0.getHeight() >= this.treeHeight - this.k && Oooo0.getHeight() <= this.treeHeight - 2) {
                        if (this.retain.get(Integer.valueOf(Oooo0.getHeight())) == null) {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(Oooo0);
                            this.retain.put(Integer.valueOf(Oooo0.getHeight()), linkedList);
                        } else {
                            this.retain.get(Integer.valueOf(Oooo0.getHeight())).add(Oooo0);
                        }
                    }
                    C9155DxDJysLV5r dxDJysLV5r2 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI.eyd3OXAZgV());
                    dxDJysLV5r2.OooO0OO(bsUTWEAMAI.BsUTWEAMAI());
                    dxDJysLV5r2.OooO0Oo((bsUTWEAMAI.R7N8DF4OVS() - 1) / 2);
                    C9154BsUTWEAMAI bsUTWEAMAI2 = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r2.R7N8DF4OVS(bsUTWEAMAI.HISPj7KHQ7()));
                    XMSSNode Oooo0oo = Wja3o2vx62.Oooo0oo(this.wotsPlus, this.stack.pop(), Oooo0, bsUTWEAMAI2);
                    XMSSNode xMSSNode = new XMSSNode(Oooo0oo.getHeight() + 1, Oooo0oo.getValue());
                    C9155DxDJysLV5r dxDJysLV5r3 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI2.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI2.eyd3OXAZgV());
                    dxDJysLV5r3.OooO0OO(bsUTWEAMAI2.BsUTWEAMAI() + 1);
                    dxDJysLV5r3.OooO0Oo(bsUTWEAMAI2.R7N8DF4OVS());
                    bsUTWEAMAI = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r3.R7N8DF4OVS(bsUTWEAMAI2.HISPj7KHQ7()));
                    Oooo0 = xMSSNode;
                }
                this.stack.push(Oooo0);
                i++;
                oooO00o = oooO00o2;
                sJowARcXwM = sJowARcXwM2;
            }
            this.root = this.stack.pop();
            return;
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        List<XMSSNode> list;
        Object removeFirst;
        if (oooO00o == null) {
            throw new NullPointerException("otsHashAddress == null");
        } else if (!this.used) {
            int i = this.index;
            if (i <= this.maxIndex - 1) {
                int i2 = this.treeHeight;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = 0;
                        break;
                    } else if (((i >> i3) & 1) == 0) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (((this.index >> (i3 + 1)) & 1) == 0 && i3 < this.treeHeight - 1) {
                    this.keep.put(Integer.valueOf(i3), this.authenticationPath.get(i3));
                }
                C9180SJowARcXwM sJowARcXwM = new C9180SJowARcXwM((C9182cWbN6pumKk) ((C9182cWbN6pumKk) new C9182cWbN6pumKk().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV()));
                C9154BsUTWEAMAI bsUTWEAMAI = new C9154BsUTWEAMAI((C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV()));
                if (i3 == 0) {
                    C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
                    oyIbF7L6XB.OooO0o0(this.index);
                    oyIbF7L6XB.OooO0OO(oooO00o.BsUTWEAMAI());
                    oyIbF7L6XB.OooO0Oo(oooO00o.R7N8DF4OVS());
                    C9158OooO00o oooO00o2 = new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB.R7N8DF4OVS(oooO00o.HISPj7KHQ7()));
                    C9159OooO0O0 oooO0O0 = this.wotsPlus;
                    oooO0O0.cWbN6pumKk(oooO0O0.R7N8DF4OVS(bArr2, oooO00o2), bArr);
                    C9163OooO0o0 DxDJysLV5r = this.wotsPlus.DxDJysLV5r(oooO00o2);
                    C9182cWbN6pumKk cwbn6pumkk = (C9182cWbN6pumKk) ((C9182cWbN6pumKk) new C9182cWbN6pumKk().cWbN6pumKk(sJowARcXwM.Wja3o2vx62())).SJowARcXwM(sJowARcXwM.eyd3OXAZgV());
                    cwbn6pumkk.OooO0OO(this.index);
                    cwbn6pumkk.OooO0Oo(sJowARcXwM.R7N8DF4OVS());
                    cwbn6pumkk.OooO0o0(sJowARcXwM.cWbN6pumKk());
                    this.authenticationPath.set(0, Wja3o2vx62.Oooo0(this.wotsPlus, DxDJysLV5r, new C9180SJowARcXwM((C9182cWbN6pumKk) cwbn6pumkk.R7N8DF4OVS(sJowARcXwM.HISPj7KHQ7()))));
                    oooO00o = oooO00o2;
                } else {
                    C9155DxDJysLV5r dxDJysLV5r = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI.eyd3OXAZgV());
                    int i4 = i3 - 1;
                    dxDJysLV5r.OooO0OO(i4);
                    dxDJysLV5r.OooO0Oo(this.index >> i3);
                    C9154BsUTWEAMAI bsUTWEAMAI2 = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(bsUTWEAMAI.HISPj7KHQ7()));
                    C9159OooO0O0 oooO0O02 = this.wotsPlus;
                    oooO0O02.cWbN6pumKk(oooO0O02.R7N8DF4OVS(bArr2, oooO00o), bArr);
                    XMSSNode Oooo0oo = Wja3o2vx62.Oooo0oo(this.wotsPlus, this.authenticationPath.get(i4), this.keep.get(Integer.valueOf(i4)), bsUTWEAMAI2);
                    this.authenticationPath.set(i3, new XMSSNode(Oooo0oo.getHeight() + 1, Oooo0oo.getValue()));
                    this.keep.remove(Integer.valueOf(i4));
                    for (int i5 = 0; i5 < i3; i5++) {
                        if (i5 < this.treeHeight - this.k) {
                            list = this.authenticationPath;
                            removeFirst = this.treeHashInstances.get(i5).getTailNode();
                        } else {
                            list = this.authenticationPath;
                            removeFirst = this.retain.get(Integer.valueOf(i5)).removeFirst();
                        }
                        list.set(i5, removeFirst);
                    }
                    int min = Math.min(i3, this.treeHeight - this.k);
                    for (int i6 = 0; i6 < min; i6++) {
                        int i7 = ((1 << i6) * 3) + this.index + 1;
                        if (i7 < (1 << this.treeHeight)) {
                            this.treeHashInstances.get(i6).initialize(i7);
                        }
                    }
                }
                for (int i8 = 0; i8 < ((this.treeHeight - this.k) >> 1); i8++) {
                    BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
                    if (bDSTreeHashInstanceForUpdate != null) {
                        bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr, bArr2, oooO00o);
                    }
                }
                this.index++;
                return;
            }
            throw new IllegalStateException("index out of bounds");
        } else {
            throw new IllegalStateException("index already used");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.treeHeight) - 1;
        int i = this.maxIndex;
        if (i > (1 << this.treeHeight) - 1 || this.index > i + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        } else if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        } else if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        } else if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        } else if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        } else if (!C9591OooOO0o.OooOoO0(this.treeHeight, (long) this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.maxIndex);
    }

    public List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        for (XMSSNode add : this.authenticationPath) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public int getIndex() {
        return this.index;
    }

    public int getMaxIndex() {
        return this.maxIndex;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        return new BDS(this, bArr, bArr2, oooO00o);
    }

    public XMSSNode getRoot() {
        return this.root;
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public BDS withMaxIndex(int i, C8812OooO oooO) {
        return new BDS(this, i, oooO);
    }

    public BDS withWOTSDigest(C8812OooO oooO) {
        return new BDS(this, oooO);
    }

    public BDS(C9172OooOOOo oooOOOo, int i, int i2) {
        this(oooOOOo.SJowARcXwM(), oooOOOo.HISPj7KHQ7(), oooOOOo.Wja3o2vx62(), i2);
        this.maxIndex = i;
        this.index = i2;
        this.used = true;
    }

    public BDS(C9172OooOOOo oooOOOo, byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        this(oooOOOo.SJowARcXwM(), oooOOOo.HISPj7KHQ7(), oooOOOo.Wja3o2vx62(), (1 << oooOOOo.HISPj7KHQ7()) - 1);
        initialize(bArr, bArr2, oooO00o);
    }

    public BDS(C9172OooOOOo oooOOOo, byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o, int i) {
        this(oooOOOo.SJowARcXwM(), oooOOOo.HISPj7KHQ7(), oooOOOo.Wja3o2vx62(), (1 << oooOOOo.HISPj7KHQ7()) - 1);
        initialize(bArr, bArr2, oooO00o);
        while (this.index < i) {
            nextAuthenticationPath(bArr, bArr2, oooO00o);
            this.used = false;
        }
    }

    public BDS(BDS bds) {
        this.wotsPlus = new C9159OooO0O0(bds.wotsPlus.eyd3OXAZgV());
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash clone : bds.treeHashInstances) {
            this.treeHashInstances.add(clone.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
    }

    private BDS(BDS bds, int i, C8812OooO oooO) {
        this.wotsPlus = new C9159OooO0O0(new C9161OooO0Oo(oooO));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash clone : bds.treeHashInstances) {
            this.treeHashInstances.add(clone.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = i;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, C8812OooO oooO) {
        this.wotsPlus = new C9159OooO0O0(new C9161OooO0Oo(oooO));
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash clone : bds.treeHashInstances) {
            this.treeHashInstances.add(clone.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = bds.used;
        validate();
    }

    private BDS(BDS bds, byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        this.wotsPlus = new C9159OooO0O0(bds.wotsPlus.eyd3OXAZgV());
        this.treeHeight = bds.treeHeight;
        this.k = bds.k;
        this.root = bds.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(bds.authenticationPath);
        this.retain = new TreeMap();
        for (Integer next : bds.retain.keySet()) {
            this.retain.put(next, (LinkedList) bds.retain.get(next).clone());
        }
        Stack<XMSSNode> stack2 = new Stack<>();
        this.stack = stack2;
        stack2.addAll(bds.stack);
        this.treeHashInstances = new ArrayList();
        for (BDSTreeHash clone : bds.treeHashInstances) {
            this.treeHashInstances.add(clone.clone());
        }
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        this.maxIndex = bds.maxIndex;
        this.used = false;
        nextAuthenticationPath(bArr, bArr2, oooO00o);
    }
}
