package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ww4 extends na2 {
    public static final ww4 x;
    public static final ix2 y = new ix2((byte) 25);
    public final wf0 l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public vw4 q;
    public List r;
    public List s;
    public int t;
    public List u;
    public byte v;
    public int w;

    static {
        ww4 ww4Var = new ww4();
        x = ww4Var;
        ww4Var.n = 0;
        ww4Var.o = 0;
        ww4Var.p = false;
        ww4Var.q = vw4.INV;
        List list = Collections.EMPTY_LIST;
        ww4Var.r = list;
        ww4Var.s = list;
        ww4Var.u = list;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    public ww4(yr0 yr0Var, nw1 nw1Var) {
        this.t = -1;
        this.v = (byte) -1;
        this.w = -1;
        this.n = 0;
        this.o = 0;
        this.p = false;
        vw4 vw4Var = vw4.INV;
        this.q = vw4Var;
        List list = Collections.EMPTY_LIST;
        this.r = list;
        this.s = list;
        this.u = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN == 0) {
                            z = true;
                        } else if (iN == 8) {
                            this.m |= 1;
                            this.n = yr0Var.k();
                        } else if (iN == 16) {
                            this.m |= 2;
                            this.o = yr0Var.k();
                        } else if (iN == 24) {
                            this.m |= 4;
                            this.p = yr0Var.l() != 0;
                        } else if (iN == 32) {
                            int iK = yr0Var.k();
                            vw4 vw4Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : vw4Var : vw4.OUT : vw4.IN;
                            if (vw4Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK);
                            } else {
                                this.m |= 8;
                                this.q = vw4Var2;
                            }
                        } else if (iN == 42) {
                            if ((i & 16) != 16) {
                                this.r = new ArrayList();
                                i |= 16;
                            }
                            this.r.add(yr0Var.g(rw4.F, nw1Var));
                        } else if (iN == 48) {
                            if ((i & 32) != 32) {
                                this.s = new ArrayList();
                                i |= 32;
                            }
                            this.s.add(Integer.valueOf(yr0Var.k()));
                        } else if (iN == 50) {
                            int iE = yr0Var.e(yr0Var.k());
                            if ((i & 32) != 32 && yr0Var.c() > 0) {
                                this.s = new ArrayList();
                                i |= 32;
                            }
                            while (yr0Var.c() > 0) {
                                this.s.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE);
                        } else if (iN == 802) {
                            if ((i & 64) != 64) {
                                this.u = new ArrayList();
                                i |= 64;
                            }
                            this.u.add(yr0Var.g(gv4.r, nw1Var));
                        } else if (!n(yr0Var, uqVarT, nw1Var, iN)) {
                            z = true;
                        }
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
                if ((i & 16) == 16) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if ((i & 32) == 32) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i & 64) == 64) {
                    this.u = Collections.unmodifiableList(this.u);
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
        if ((i & 16) == 16) {
            this.r = Collections.unmodifiableList(this.r);
        }
        if ((i & 32) == 32) {
            this.s = Collections.unmodifiableList(this.s);
        }
        if ((i & 64) == 64) {
            this.u = Collections.unmodifiableList(this.u);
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
        List list;
        int i = this.w;
        if (i != -1) {
            return i;
        }
        int iE = (this.m & 1) == 1 ? uq.e(1, this.n) : 0;
        if ((this.m & 2) == 2) {
            iE += uq.e(2, this.o);
        }
        if ((this.m & 4) == 4) {
            iE += uq.k(3) + 1;
        }
        if ((this.m & 8) == 8) {
            iE += uq.d(4, this.q.k);
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            iE += uq.g(5, (d1) this.r.get(i2));
        }
        int i3 = 0;
        int iF = 0;
        while (true) {
            int size = this.s.size();
            list = this.s;
            if (i3 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i3)).intValue());
            i3++;
        }
        int iG = iE + iF;
        if (!list.isEmpty()) {
            iG = iG + 1 + uq.f(iF);
        }
        this.t = iF;
        for (int i4 = 0; i4 < this.u.size(); i4++) {
            iG += uq.g(100, (d1) this.u.get(i4));
        }
        int size2 = this.l.size() + j() + iG;
        this.w = size2;
        return size2;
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
        if ((i & 1) != 1) {
            this.v = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.v = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (!((rw4) this.r.get(i2)).c()) {
                this.v = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.u.size(); i3++) {
            if (!((gv4) this.u.get(i3)).c()) {
                this.v = (byte) 0;
                return false;
            }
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
        return uw4.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        uw4 uw4VarI = uw4.i();
        uw4VarI.k(this);
        return uw4VarI;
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
            boolean z = this.p;
            uqVar.K(3, 0);
            uqVar.D(z ? 1 : 0);
        }
        if ((this.m & 8) == 8) {
            uqVar.y(4, this.q.k);
        }
        for (int i = 0; i < this.r.size(); i++) {
            uqVar.B(5, (d1) this.r.get(i));
        }
        if (this.s.size() > 0) {
            uqVar.I(50);
            uqVar.I(this.t);
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            uqVar.A(((Integer) this.s.get(i2)).intValue());
        }
        for (int i3 = 0; i3 < this.u.size(); i3++) {
            uqVar.B(100, (d1) this.u.get(i3));
        }
        ba1Var.E(1000, uqVar);
        uqVar.E(this.l);
    }

    public ww4() {
        this.t = -1;
        this.v = (byte) -1;
        this.w = -1;
        this.l = wf0.k;
    }

    public ww4(uw4 uw4Var) {
        super(uw4Var);
        this.t = -1;
        this.v = (byte) -1;
        this.w = -1;
        this.l = uw4Var.k;
    }
}
