package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xv4 extends qa2 {
    public static final xv4 v;
    public static final ix2 w = new ix2((byte) 14);
    public final wf0 k;
    public int l;
    public int m;
    public int n;
    public wv4 o;
    public rw4 p;
    public int q;
    public List r;
    public List s;
    public byte t;
    public int u;

    static {
        xv4 xv4Var = new xv4();
        v = xv4Var;
        xv4Var.m = 0;
        xv4Var.n = 0;
        xv4Var.o = wv4.TRUE;
        xv4Var.p = rw4.E;
        xv4Var.q = 0;
        List list = Collections.EMPTY_LIST;
        xv4Var.r = list;
        xv4Var.s = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xv4(yr0 yr0Var, nw1 nw1Var) {
        wv4 wv4Var;
        this.t = (byte) -1;
        this.u = -1;
        boolean z = false;
        this.m = 0;
        this.n = 0;
        wv4 wv4Var2 = wv4.TRUE;
        this.o = wv4Var2;
        this.p = rw4.E;
        this.q = 0;
        List list = Collections.EMPTY_LIST;
        this.r = list;
        this.s = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.l |= 1;
                                this.m = yr0Var.k();
                            } else if (iN != 16) {
                                Object objR = null;
                                if (iN == 24) {
                                    int iK = yr0Var.k();
                                    if (iK != 0) {
                                        if (iK == 1) {
                                            objR = wv4.FALSE;
                                        } else if (iK == 2) {
                                            objR = wv4.NULL;
                                        }
                                        wv4Var = objR;
                                    } else {
                                        wv4Var = wv4Var2;
                                    }
                                    if (wv4Var == 0) {
                                        uqVarT.I(iN);
                                        uqVarT.I(iK);
                                    } else {
                                        this.l |= 4;
                                        this.o = wv4Var;
                                    }
                                } else if (iN == 34) {
                                    if ((this.l & 8) == 8) {
                                        rw4 rw4Var = this.p;
                                        rw4Var.getClass();
                                        objR = rw4.r(rw4Var);
                                    }
                                    qw4 qw4Var = objR;
                                    rw4 rw4Var2 = (rw4) yr0Var.g(rw4.F, nw1Var);
                                    this.p = rw4Var2;
                                    if (qw4Var != 0) {
                                        qw4Var.k(rw4Var2);
                                        this.p = qw4Var.h();
                                    }
                                    this.l |= 8;
                                } else if (iN != 40) {
                                    ix2 ix2Var = w;
                                    if (iN == 50) {
                                        if ((i & 32) != 32) {
                                            this.r = new ArrayList();
                                            i |= 32;
                                        }
                                        this.r.add(yr0Var.g(ix2Var, nw1Var));
                                    } else if (iN == 58) {
                                        if ((i & 64) != 64) {
                                            this.s = new ArrayList();
                                            i |= 64;
                                        }
                                        this.s.add(yr0Var.g(ix2Var, nw1Var));
                                    } else if (!yr0Var.q(iN, uqVarT)) {
                                    }
                                } else {
                                    this.l |= 16;
                                    this.q = yr0Var.k();
                                }
                            } else {
                                this.l |= 2;
                                this.n = yr0Var.k();
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        zp2 zp2Var = new zp2(e.getMessage());
                        zp2Var.k = this;
                        throw zp2Var;
                    }
                } catch (zp2 e2) {
                    e2.k = this;
                    throw e2;
                }
            } catch (Throwable th) {
                if ((i & 32) == 32) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if ((i & 64) == 64) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.k = vf0Var.d();
                }
                throw th;
            }
        }
        if ((i & 32) == 32) {
            this.r = Collections.unmodifiableList(this.r);
        }
        if ((i & 64) == 64) {
            this.s = Collections.unmodifiableList(this.s);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.k = vf0Var.d();
        }
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.u;
        if (i != -1) {
            return i;
        }
        int iE = (this.l & 1) == 1 ? uq.e(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iE += uq.e(2, this.n);
        }
        if ((this.l & 4) == 4) {
            iE += uq.d(3, this.o.k);
        }
        if ((this.l & 8) == 8) {
            iE += uq.g(4, this.p);
        }
        if ((this.l & 16) == 16) {
            iE += uq.e(5, this.q);
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            iE += uq.g(6, (d1) this.r.get(i2));
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            iE += uq.g(7, (d1) this.s.get(i3));
        }
        int size = this.k.size() + iE;
        this.u = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.t;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.l & 8) == 8 && !this.p.c()) {
            this.t = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.r.size(); i++) {
            if (!((xv4) this.r.get(i)).c()) {
                this.t = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            if (!((xv4) this.s.get(i2)).c()) {
                this.t = (byte) 0;
                return false;
            }
        }
        this.t = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return vv4.h();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        vv4 vv4VarH = vv4.h();
        vv4VarH.i(this);
        return vv4VarH;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.z(1, this.m);
        }
        if ((this.l & 2) == 2) {
            uqVar.z(2, this.n);
        }
        if ((this.l & 4) == 4) {
            uqVar.y(3, this.o.k);
        }
        if ((this.l & 8) == 8) {
            uqVar.B(4, this.p);
        }
        if ((this.l & 16) == 16) {
            uqVar.z(5, this.q);
        }
        for (int i = 0; i < this.r.size(); i++) {
            uqVar.B(6, (d1) this.r.get(i));
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            uqVar.B(7, (d1) this.s.get(i2));
        }
        uqVar.E(this.k);
    }

    public xv4() {
        this.t = (byte) -1;
        this.u = -1;
        this.k = wf0.k;
    }

    public xv4(vv4 vv4Var) {
        this.t = (byte) -1;
        this.u = -1;
        this.k = vv4Var.k;
    }
}
