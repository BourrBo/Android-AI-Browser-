package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ew4 extends na2 {
    public static final ew4 u;
    public static final ix2 v = new ix2((byte) 17);
    public final wf0 l;
    public int m;
    public mw4 n;
    public kw4 o;
    public dw4 p;
    public List q;
    public List r;
    public byte s;
    public int t;

    static {
        ew4 ew4Var = new ew4();
        u = ew4Var;
        ew4Var.n = mw4.o;
        ew4Var.o = kw4.o;
        ew4Var.p = dw4.u;
        List list = Collections.EMPTY_LIST;
        ew4Var.q = list;
        ew4Var.r = list;
    }

    public ew4(yr0 yr0Var, nw1 nw1Var) {
        this.s = (byte) -1;
        this.t = -1;
        this.n = mw4.o;
        this.o = kw4.o;
        this.p = dw4.u;
        List list = Collections.EMPTY_LIST;
        this.q = list;
        this.r = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        cw4 cw4VarK = null;
                        nv4 nv4Var = null;
                        nv4 nv4Var2 = null;
                        if (iN == 10) {
                            if ((this.m & 1) == 1) {
                                mw4 mw4Var = this.n;
                                mw4Var.getClass();
                                nv4Var = new nv4((byte) 3);
                                nv4Var.n = bc3.l;
                                nv4Var.o(mw4Var);
                            }
                            mw4 mw4Var2 = (mw4) yr0Var.g(mw4.p, nw1Var);
                            this.n = mw4Var2;
                            if (nv4Var != null) {
                                nv4Var.o(mw4Var2);
                                this.n = nv4Var.i();
                            }
                            this.m |= 1;
                        } else if (iN == 18) {
                            if ((this.m & 2) == 2) {
                                kw4 kw4Var = this.o;
                                kw4Var.getClass();
                                nv4Var2 = new nv4((byte) 1);
                                nv4Var2.n = Collections.EMPTY_LIST;
                                nv4Var2.n(kw4Var);
                            }
                            kw4 kw4Var2 = (kw4) yr0Var.g(kw4.p, nw1Var);
                            this.o = kw4Var2;
                            if (nv4Var2 != null) {
                                nv4Var2.n(kw4Var2);
                                this.o = nv4Var2.h();
                            }
                            this.m |= 2;
                        } else if (iN == 26) {
                            if ((this.m & 4) == 4) {
                                dw4 dw4Var = this.p;
                                dw4Var.getClass();
                                cw4VarK = cw4.k();
                                cw4VarK.n(dw4Var);
                            }
                            dw4 dw4Var2 = (dw4) yr0Var.g(dw4.v, nw1Var);
                            this.p = dw4Var2;
                            if (cw4VarK != null) {
                                cw4VarK.n(dw4Var2);
                                this.p = cw4VarK.h();
                            }
                            this.m |= 4;
                        } else if (iN == 34) {
                            int i2 = (i == true ? 1 : 0) & 8;
                            i = i;
                            if (i2 != 8) {
                                this.q = new ArrayList();
                                i = (i == true ? 1 : 0) | 8;
                            }
                            this.q.add(yr0Var.g(jv4.R, nw1Var));
                        } else if (iN == 42) {
                            int i3 = (i == true ? 1 : 0) & 16;
                            i = i;
                            if (i3 != 16) {
                                this.r = new ArrayList();
                                i = (i == true ? 1 : 0) | 16;
                            }
                            this.r.add(yr0Var.g(gv4.r, nw1Var));
                        } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((i == true ? 1 : 0) & 8) == 8) {
                        this.q = Collections.unmodifiableList(this.q);
                    }
                    if (((i == true ? 1 : 0) & 16) == 16) {
                        this.r = Collections.unmodifiableList(this.r);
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
            } catch (zp2 e) {
                e.k = this;
                throw e;
            } catch (IOException e2) {
                zp2 zp2Var = new zp2(e2.getMessage());
                zp2Var.k = this;
                throw zp2Var;
            }
        }
        if (((i == true ? 1 : 0) & 8) == 8) {
            this.q = Collections.unmodifiableList(this.q);
        }
        if (((i == true ? 1 : 0) & 16) == 16) {
            this.r = Collections.unmodifiableList(this.r);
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
        int iG = (this.m & 1) == 1 ? uq.g(1, this.n) : 0;
        if ((this.m & 2) == 2) {
            iG += uq.g(2, this.o);
        }
        if ((this.m & 4) == 4) {
            iG += uq.g(3, this.p);
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            iG += uq.g(4, (d1) this.q.get(i2));
        }
        for (int i3 = 0; i3 < this.r.size(); i3++) {
            iG += uq.g(5, (d1) this.r.get(i3));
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
        if ((this.m & 2) == 2 && !this.o.c()) {
            this.s = (byte) 0;
            return false;
        }
        if ((this.m & 4) == 4 && !this.p.c()) {
            this.s = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.q.size(); i++) {
            if (!((jv4) this.q.get(i)).c()) {
                this.s = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (!((gv4) this.r.get(i2)).c()) {
                this.s = (byte) 0;
                return false;
            }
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
        return cw4.l();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        cw4 cw4VarL = cw4.l();
        cw4VarL.o(this);
        return cw4VarL;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        ba1 ba1Var = new ba1(this);
        if ((this.m & 1) == 1) {
            uqVar.B(1, this.n);
        }
        if ((this.m & 2) == 2) {
            uqVar.B(2, this.o);
        }
        if ((this.m & 4) == 4) {
            uqVar.B(3, this.p);
        }
        for (int i = 0; i < this.q.size(); i++) {
            uqVar.B(4, (d1) this.q.get(i));
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            uqVar.B(5, (d1) this.r.get(i2));
        }
        ba1Var.E(200, uqVar);
        uqVar.E(this.l);
    }

    public ew4() {
        this.s = (byte) -1;
        this.t = -1;
        this.l = wf0.k;
    }

    public ew4(cw4 cw4Var) {
        super(cw4Var);
        this.s = (byte) -1;
        this.t = -1;
        this.l = cw4Var.k;
    }
}
