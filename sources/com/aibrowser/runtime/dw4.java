package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dw4 extends na2 {
    public static final dw4 u;
    public static final ix2 v = new ix2((byte) 16);
    public final wf0 l;
    public int m;
    public List n;
    public List o;
    public List p;
    public xw4 q;
    public ex4 r;
    public byte s;
    public int t;

    static {
        dw4 dw4Var = new dw4();
        u = dw4Var;
        List list = Collections.EMPTY_LIST;
        dw4Var.n = list;
        dw4Var.o = list;
        dw4Var.p = list;
        dw4Var.q = xw4.q;
        dw4Var.r = ex4.o;
    }

    public dw4(yr0 yr0Var, nw1 nw1Var) {
        this.s = (byte) -1;
        this.t = -1;
        List list = Collections.EMPTY_LIST;
        this.n = list;
        this.o = list;
        this.p = list;
        this.q = xw4.q;
        this.r = ex4.o;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        if (iN == 26) {
                            int i2 = (i == true ? 1 : 0) & 1;
                            i = i;
                            if (i2 != 1) {
                                this.n = new ArrayList();
                                i = (i == true ? 1 : 0) | 1;
                            }
                            this.n.add(yr0Var.g(zv4.J, nw1Var));
                        } else if (iN == 34) {
                            int i3 = (i == true ? 1 : 0) & 2;
                            i = i;
                            if (i3 != 2) {
                                this.o = new ArrayList();
                                i = (i == true ? 1 : 0) | 2;
                            }
                            this.o.add(yr0Var.g(gw4.P, nw1Var));
                        } else if (iN != 42) {
                            nv4 nv4Var = null;
                            fv4 fv4VarI = null;
                            if (iN == 242) {
                                if ((this.m & 1) == 1) {
                                    xw4 xw4Var = this.q;
                                    xw4Var.getClass();
                                    fv4VarI = xw4.i(xw4Var);
                                }
                                xw4 xw4Var2 = (xw4) yr0Var.g(xw4.r, nw1Var);
                                this.q = xw4Var2;
                                if (fv4VarI != null) {
                                    fv4VarI.k(xw4Var2);
                                    this.q = fv4VarI.h();
                                }
                                this.m |= 1;
                            } else if (iN == 258) {
                                if ((this.m & 2) == 2) {
                                    ex4 ex4Var = this.r;
                                    ex4Var.getClass();
                                    nv4Var = new nv4((byte) 2);
                                    nv4Var.n = Collections.EMPTY_LIST;
                                    nv4Var.p(ex4Var);
                                }
                                ex4 ex4Var2 = (ex4) yr0Var.g(ex4.p, nw1Var);
                                this.r = ex4Var2;
                                if (nv4Var != null) {
                                    nv4Var.p(ex4Var2);
                                    this.r = nv4Var.k();
                                }
                                this.m |= 2;
                            } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                            }
                        } else {
                            int i4 = (i == true ? 1 : 0) & 4;
                            i = i;
                            if (i4 != 4) {
                                this.p = new ArrayList();
                                i = (i == true ? 1 : 0) | 4;
                            }
                            this.p.add(yr0Var.g(tw4.A, nw1Var));
                        }
                    }
                    z = true;
                } catch (zp2 e) {
                    e.k = this;
                    throw e;
                } catch (IOException e2) {
                    zp2 zp2Var = new zp2(e2.getMessage());
                    zp2Var.k = this;
                    throw zp2Var;
                }
            } catch (Throwable th) {
                if (((i == true ? 1 : 0) & 1) == 1) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if (((i == true ? 1 : 0) & 2) == 2) {
                    this.o = Collections.unmodifiableList(this.o);
                }
                if (((i == true ? 1 : 0) & 4) == 4) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.l = vf0Var.d();
                }
                m();
                throw th;
            }
        }
        if (((i == true ? 1 : 0) & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
        }
        if (((i == true ? 1 : 0) & 2) == 2) {
            this.o = Collections.unmodifiableList(this.o);
        }
        if (((i == true ? 1 : 0) & 4) == 4) {
            this.p = Collections.unmodifiableList(this.p);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.l = vf0Var.d();
        }
        m();
    }

    @Override // com.aibrowser.runtime.jo3
    public final d1 a() {
        return u;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.t;
        if (i != -1) {
            return i;
        }
        int iG = 0;
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            iG += uq.g(3, (d1) this.n.get(i2));
        }
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            iG += uq.g(4, (d1) this.o.get(i3));
        }
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            iG += uq.g(5, (d1) this.p.get(i4));
        }
        if ((this.m & 1) == 1) {
            iG += uq.g(30, this.q);
        }
        if ((this.m & 2) == 2) {
            iG += uq.g(32, this.r);
        }
        int size = this.l.size() + j() + iG;
        this.t = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.s;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((zv4) this.n.get(i)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            if (!((gw4) this.o.get(i2)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            if (!((tw4) this.p.get(i3)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        if ((this.m & 1) == 1 && !this.q.c()) {
            this.s = (byte) 0;
            return false;
        }
        if (i()) {
            this.s = (byte) 1;
            return true;
        }
        this.s = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return cw4.k();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        cw4 cw4VarK = cw4.k();
        cw4VarK.n(this);
        return cw4VarK;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        for (int i = 0; i < this.n.size(); i++) {
            uqVar.B(3, (d1) this.n.get(i));
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            uqVar.B(4, (d1) this.o.get(i2));
        }
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            uqVar.B(5, (d1) this.p.get(i3));
        }
        if ((this.m & 1) == 1) {
            uqVar.B(30, this.q);
        }
        if ((this.m & 2) == 2) {
            uqVar.B(32, this.r);
        }
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public dw4() {
        this.s = (byte) -1;
        this.t = -1;
        this.l = wf0.k;
    }

    public dw4(cw4 cw4Var) {
        super(cw4Var);
        this.s = (byte) -1;
        this.t = -1;
        this.l = cw4Var.k;
    }
}
