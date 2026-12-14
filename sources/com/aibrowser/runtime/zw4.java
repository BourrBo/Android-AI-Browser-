package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zw4 extends na2 {
    public static final zw4 x;
    public static final ix2 y = new ix2((byte) 27);
    public final wf0 l;
    public int m;
    public int n;
    public int o;
    public rw4 p;
    public int q;
    public rw4 r;
    public int s;
    public List t;
    public dv4 u;
    public byte v;
    public int w;

    static {
        zw4 zw4Var = new zw4();
        x = zw4Var;
        zw4Var.n = 0;
        zw4Var.o = 0;
        rw4 rw4Var = rw4.E;
        zw4Var.p = rw4Var;
        zw4Var.q = 0;
        zw4Var.r = rw4Var;
        zw4Var.s = 0;
        zw4Var.t = Collections.EMPTY_LIST;
        zw4Var.u = dv4.z;
    }

    public zw4(yr0 yr0Var, nw1 nw1Var) {
        this.v = (byte) -1;
        this.w = -1;
        boolean z = false;
        this.n = 0;
        this.o = 0;
        rw4 rw4Var = rw4.E;
        this.p = rw4Var;
        this.q = 0;
        this.r = rw4Var;
        this.s = 0;
        this.t = Collections.EMPTY_LIST;
        this.u = dv4.z;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.m |= 1;
                            this.n = yr0Var.k();
                        } else if (iN != 16) {
                            bv4 bv4VarH = null;
                            qw4 qw4VarR = null;
                            qw4 qw4VarR2 = null;
                            if (iN == 26) {
                                if ((this.m & 4) == 4) {
                                    rw4 rw4Var2 = this.p;
                                    rw4Var2.getClass();
                                    qw4VarR = rw4.r(rw4Var2);
                                }
                                rw4 rw4Var3 = (rw4) yr0Var.g(rw4.F, nw1Var);
                                this.p = rw4Var3;
                                if (qw4VarR != null) {
                                    qw4VarR.k(rw4Var3);
                                    this.p = qw4VarR.h();
                                }
                                this.m |= 4;
                            } else if (iN == 34) {
                                if ((this.m & 16) == 16) {
                                    rw4 rw4Var4 = this.r;
                                    rw4Var4.getClass();
                                    qw4VarR2 = rw4.r(rw4Var4);
                                }
                                rw4 rw4Var5 = (rw4) yr0Var.g(rw4.F, nw1Var);
                                this.r = rw4Var5;
                                if (qw4VarR2 != null) {
                                    qw4VarR2.k(rw4Var5);
                                    this.r = qw4VarR2.h();
                                }
                                this.m |= 16;
                            } else if (iN == 40) {
                                this.m |= 8;
                                this.q = yr0Var.k();
                            } else if (iN == 48) {
                                this.m |= 32;
                                this.s = yr0Var.k();
                            } else if (iN == 58) {
                                int i = (c == true ? 1 : 0) & '@';
                                c = c;
                                if (i != 64) {
                                    this.t = new ArrayList();
                                    c = '@';
                                }
                                this.t.add(yr0Var.g(gv4.r, nw1Var));
                            } else if (iN == 66) {
                                if ((this.m & 64) == 64) {
                                    dv4 dv4Var = this.u;
                                    dv4Var.getClass();
                                    bv4VarH = bv4.h();
                                    bv4VarH.i(dv4Var);
                                }
                                dv4 dv4Var2 = (dv4) yr0Var.g(dv4.A, nw1Var);
                                this.u = dv4Var2;
                                if (bv4VarH != null) {
                                    bv4VarH.i(dv4Var2);
                                    this.u = bv4VarH.g();
                                }
                                this.m |= 64;
                            } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                            }
                        } else {
                            this.m |= 2;
                            this.o = yr0Var.k();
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
                if (((c == true ? 1 : 0) & '@') == 64) {
                    this.t = Collections.unmodifiableList(this.t);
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
        if (((c == true ? 1 : 0) & '@') == 64) {
            this.t = Collections.unmodifiableList(this.t);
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
        return x;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.w;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        if ((this.m & 2) == 2) {
            iE += uq.e(2, this.o);
        }
        if ((this.m & 4) == 4) {
            iE += uq.g(3, this.p);
        }
        if ((this.m & 16) == 16) {
            iE += uq.g(4, this.r);
        }
        if ((this.m & 8) == 8) {
            iE += uq.e(5, this.q);
        }
        if ((this.m & 32) == 32) {
            iE += uq.e(6, this.s);
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            iE += uq.g(7, (d1) this.t.get(i2));
        }
        if ((this.m & 64) == 64) {
            iE += uq.g(8, this.u);
        }
        int size = this.l.size() + j() + iE;
        this.w = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.v;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.m;
        if ((i & 2) != 2) {
            this.v = (byte) 0;
            return false;
        }
        if ((i & 4) == 4 && !this.p.c()) {
            this.v = (byte) 0;
            return false;
        }
        if ((this.m & 16) == 16 && !this.r.c()) {
            this.v = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            if (!((gv4) this.t.get(i2)).c()) {
                this.v = (byte) 0;
                return false;
            }
        }
        if ((this.m & 64) == 64 && !this.u.c()) {
            this.v = (byte) 0;
            return false;
        }
        if (i()) {
            this.v = (byte) 1;
            return true;
        }
        this.v = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return yw4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        yw4 yw4VarI = yw4.i();
        yw4VarI.k(this);
        return yw4VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 1) == 1) {
            uqVar.z(1, this.n);
        }
        if ((this.m & 2) == 2) {
            uqVar.z(2, this.o);
        }
        if ((this.m & 4) == 4) {
            uqVar.B(3, this.p);
        }
        if ((this.m & 16) == 16) {
            uqVar.B(4, this.r);
        }
        if ((this.m & 8) == 8) {
            uqVar.z(5, this.q);
        }
        if ((this.m & 32) == 32) {
            uqVar.z(6, this.s);
        }
        for (int i = 0; i < this.t.size(); i++) {
            uqVar.B(7, (d1) this.t.get(i));
        }
        if ((this.m & 64) == 64) {
            uqVar.B(8, this.u);
        }
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public zw4() {
        this.v = (byte) -1;
        this.w = -1;
        this.l = wf0.k;
    }

    public zw4(yw4 yw4Var) {
        super(yw4Var);
        this.v = (byte) -1;
        this.w = -1;
        this.l = yw4Var.k;
    }
}
