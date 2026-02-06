package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Stack;
import oOOO0O0O.oOO0oo00.C9154BsUTWEAMAI;
import oOOO0O0O.oOO0oo00.C9155DxDJysLV5r;
import oOOO0O0O.oOO0oo00.C9158OooO00o;
import oOOO0O0O.oOO0oo00.C9159OooO0O0;
import oOOO0O0O.oOO0oo00.C9178OyIbF7L6XB;
import oOOO0O0O.oOO0oo00.C9180SJowARcXwM;
import oOOO0O0O.oOO0oo00.C9182cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

class BDSTreeHash implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    private boolean finished = false;
    private int height;
    private final int initialHeight;
    private boolean initialized = false;
    private int nextIndex;
    private XMSSNode tailNode;

    public BDSTreeHash(int i) {
        this.initialHeight = i;
    }

    public int getHeight() {
        if (!this.initialized || this.finished) {
            return Integer.MAX_VALUE;
        }
        return this.height;
    }

    public int getIndexLeaf() {
        return this.nextIndex;
    }

    public XMSSNode getTailNode() {
        return this.tailNode;
    }

    public void initialize(int i) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i;
        this.initialized = true;
        this.finished = false;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setNode(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height2 = xMSSNode.getHeight();
        this.height = height2;
        if (height2 == this.initialHeight) {
            this.finished = true;
        }
    }

    public void update(Stack<XMSSNode> stack, C9159OooO0O0 oooO0O0, byte[] bArr, byte[] bArr2, C9158OooO00o oooO00o) {
        if (oooO00o == null) {
            throw new NullPointerException("otsHashAddress == null");
        } else if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        } else {
            C9178OyIbF7L6XB oyIbF7L6XB = (C9178OyIbF7L6XB) ((C9178OyIbF7L6XB) new C9178OyIbF7L6XB().cWbN6pumKk(oooO00o.Wja3o2vx62())).SJowARcXwM(oooO00o.eyd3OXAZgV());
            oyIbF7L6XB.OooO0o0(this.nextIndex);
            oyIbF7L6XB.OooO0OO(oooO00o.BsUTWEAMAI());
            oyIbF7L6XB.OooO0Oo(oooO00o.R7N8DF4OVS());
            C9158OooO00o oooO00o2 = new C9158OooO00o((C9178OyIbF7L6XB) oyIbF7L6XB.R7N8DF4OVS(oooO00o.HISPj7KHQ7()));
            C9182cWbN6pumKk cwbn6pumkk = (C9182cWbN6pumKk) ((C9182cWbN6pumKk) new C9182cWbN6pumKk().cWbN6pumKk(oooO00o2.Wja3o2vx62())).SJowARcXwM(oooO00o2.eyd3OXAZgV());
            cwbn6pumkk.OooO0OO(this.nextIndex);
            C9180SJowARcXwM sJowARcXwM = new C9180SJowARcXwM(cwbn6pumkk);
            C9155DxDJysLV5r dxDJysLV5r = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(oooO00o2.Wja3o2vx62())).SJowARcXwM(oooO00o2.eyd3OXAZgV());
            dxDJysLV5r.OooO0Oo(this.nextIndex);
            C9154BsUTWEAMAI bsUTWEAMAI = new C9154BsUTWEAMAI(dxDJysLV5r);
            oooO0O0.cWbN6pumKk(oooO0O0.R7N8DF4OVS(bArr2, oooO00o2), bArr);
            XMSSNode Oooo0 = Wja3o2vx62.Oooo0(oooO0O0, oooO0O0.DxDJysLV5r(oooO00o2), sJowARcXwM);
            while (!stack.isEmpty() && stack.peek().getHeight() == Oooo0.getHeight() && stack.peek().getHeight() != this.initialHeight) {
                C9155DxDJysLV5r dxDJysLV5r2 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI.eyd3OXAZgV());
                dxDJysLV5r2.OooO0OO(bsUTWEAMAI.BsUTWEAMAI());
                dxDJysLV5r2.OooO0Oo((bsUTWEAMAI.R7N8DF4OVS() - 1) / 2);
                C9154BsUTWEAMAI bsUTWEAMAI2 = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r2.R7N8DF4OVS(bsUTWEAMAI.HISPj7KHQ7()));
                XMSSNode Oooo0oo = Wja3o2vx62.Oooo0oo(oooO0O0, stack.pop(), Oooo0, bsUTWEAMAI2);
                XMSSNode xMSSNode = new XMSSNode(Oooo0oo.getHeight() + 1, Oooo0oo.getValue());
                C9155DxDJysLV5r dxDJysLV5r3 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI2.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI2.eyd3OXAZgV());
                dxDJysLV5r3.OooO0OO(bsUTWEAMAI2.BsUTWEAMAI() + 1);
                dxDJysLV5r3.OooO0Oo(bsUTWEAMAI2.R7N8DF4OVS());
                bsUTWEAMAI = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r3.R7N8DF4OVS(bsUTWEAMAI2.HISPj7KHQ7()));
                Oooo0 = xMSSNode;
            }
            XMSSNode xMSSNode2 = this.tailNode;
            if (xMSSNode2 == null) {
                this.tailNode = Oooo0;
            } else if (xMSSNode2.getHeight() == Oooo0.getHeight()) {
                C9155DxDJysLV5r dxDJysLV5r4 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI.eyd3OXAZgV());
                dxDJysLV5r4.OooO0OO(bsUTWEAMAI.BsUTWEAMAI());
                dxDJysLV5r4.OooO0Oo((bsUTWEAMAI.R7N8DF4OVS() - 1) / 2);
                C9154BsUTWEAMAI bsUTWEAMAI3 = new C9154BsUTWEAMAI((C9155DxDJysLV5r) dxDJysLV5r4.R7N8DF4OVS(bsUTWEAMAI.HISPj7KHQ7()));
                Oooo0 = new XMSSNode(this.tailNode.getHeight() + 1, Wja3o2vx62.Oooo0oo(oooO0O0, this.tailNode, Oooo0, bsUTWEAMAI3).getValue());
                this.tailNode = Oooo0;
                C9155DxDJysLV5r dxDJysLV5r5 = (C9155DxDJysLV5r) ((C9155DxDJysLV5r) new C9155DxDJysLV5r().cWbN6pumKk(bsUTWEAMAI3.Wja3o2vx62())).SJowARcXwM(bsUTWEAMAI3.eyd3OXAZgV());
                dxDJysLV5r5.OooO0OO(bsUTWEAMAI3.BsUTWEAMAI() + 1);
                dxDJysLV5r5.OooO0Oo(bsUTWEAMAI3.R7N8DF4OVS());
                ((C9155DxDJysLV5r) dxDJysLV5r5.R7N8DF4OVS(bsUTWEAMAI3.HISPj7KHQ7())).OooO0O0();
            } else {
                stack.push(Oooo0);
            }
            if (this.tailNode.getHeight() == this.initialHeight) {
                this.finished = true;
                return;
            }
            this.height = Oooo0.getHeight();
            this.nextIndex++;
        }
    }

    public BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.initialHeight);
        bDSTreeHash.tailNode = this.tailNode;
        bDSTreeHash.height = this.height;
        bDSTreeHash.nextIndex = this.nextIndex;
        bDSTreeHash.initialized = this.initialized;
        bDSTreeHash.finished = this.finished;
        return bDSTreeHash;
    }
}
