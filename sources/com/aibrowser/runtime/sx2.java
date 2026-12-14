package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sx2 extends qa2 {
    public static final sx2 q;
    public static final ix2 r = new ix2((byte) 3);
    public final wf0 k;
    public List l;
    public List m;
    public int n;
    public byte o;
    public int p;

    static {
        sx2 sx2Var = new sx2();
        q = sx2Var;
        List list = Collections.EMPTY_LIST;
        sx2Var.l = list;
        sx2Var.m = list;
    }

    public sx2(yr0 yr0Var, nw1 nw1Var) {
        this.n = -1;
        this.o = (byte) -1;
        this.p = -1;
        List list = Collections.EMPTY_LIST;
        this.l = list;
        this.m = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if ((i & 1) != 1) {
                                    this.l = new ArrayList();
                                    i |= 1;
                                }
                                this.l.add(yr0Var.g(rx2.x, nw1Var));
                            } else if (iN == 40) {
                                if ((i & 2) != 2) {
                                    this.m = new ArrayList();
                                    i |= 2;
                                }
                                this.m.add(Integer.valueOf(yr0Var.k()));
                            } else if (iN == 42) {
                                int iE = yr0Var.e(yr0Var.k());
                                if ((i & 2) != 2 && yr0Var.c() > 0) {
                                    this.m = new ArrayList();
                                    i |= 2;
                                }
                                while (yr0Var.c() > 0) {
                                    this.m.add(Integer.valueOf(yr0Var.k()));
                                }
                                yr0Var.d(iE);
                            } else if (!yr0Var.q(iN, uqVarT)) {
                            }
                        }
                        z = true;
                    } catch (zp2 e) {
                        e.k = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    zp2 zp2Var = new zp2(e2.getMessage());
                    zp2Var.k = this;
                    throw zp2Var;
                }
            } catch (Throwable th) {
                if ((i & 1) == 1) {
                    this.l = Collections.unmodifiableList(this.l);
                }
                if ((i & 2) == 2) {
                    this.m = Collections.unmodifiableList(this.m);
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
        if ((i & 1) == 1) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if ((i & 2) == 2) {
            this.m = Collections.unmodifiableList(this.m);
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
        List list;
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int iG = 0;
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            iG += uq.g(1, (d1) this.l.get(i3));
        }
        int iF = 0;
        while (true) {
            int size = this.m.size();
            list = this.m;
            if (i2 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iF2 = iG + iF;
        if (!list.isEmpty()) {
            iF2 = iF2 + 1 + uq.f(iF);
        }
        this.n = iF;
        int size2 = this.k.size() + iF2;
        this.p = size2;
        return size2;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.o;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.o = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        ox2 ox2Var = new ox2();
        List list = Collections.EMPTY_LIST;
        ox2Var.m = list;
        ox2Var.n = list;
        return ox2Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        ox2 ox2Var = new ox2();
        List list = Collections.EMPTY_LIST;
        ox2Var.m = list;
        ox2Var.n = list;
        ox2Var.h(this);
        return ox2Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        for (int i = 0; i < this.l.size(); i++) {
            uqVar.B(1, (d1) this.l.get(i));
        }
        if (this.m.size() > 0) {
            uqVar.I(42);
            uqVar.I(this.n);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            uqVar.A(((Integer) this.m.get(i2)).intValue());
        }
        uqVar.E(this.k);
    }

    public sx2() {
        this.n = -1;
        this.o = (byte) -1;
        this.p = -1;
        this.k = wf0.k;
    }

    public sx2(ox2 ox2Var) {
        this.n = -1;
        this.o = (byte) -1;
        this.p = -1;
        this.k = ox2Var.k;
    }
}
