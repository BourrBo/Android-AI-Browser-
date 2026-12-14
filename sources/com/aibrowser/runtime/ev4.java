package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ev4 extends qa2 {
    public static final ev4 q;
    public static final ix2 r = new ix2((byte) 6);
    public final wf0 k;
    public int l;
    public int m;
    public dv4 n;
    public byte o;
    public int p;

    static {
        ev4 ev4Var = new ev4();
        q = ev4Var;
        ev4Var.m = 0;
        ev4Var.n = dv4.z;
    }

    public ev4(yr0 yr0Var, nw1 nw1Var) {
        bv4 bv4VarH;
        this.o = (byte) -1;
        this.p = -1;
        boolean z = false;
        this.m = 0;
        this.n = dv4.z;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.l |= 1;
                                this.m = yr0Var.k();
                            } else if (iN == 18) {
                                if ((this.l & 2) == 2) {
                                    dv4 dv4Var = this.n;
                                    dv4Var.getClass();
                                    bv4VarH = bv4.h();
                                    bv4VarH.i(dv4Var);
                                } else {
                                    bv4VarH = null;
                                }
                                dv4 dv4Var2 = (dv4) yr0Var.g(dv4.A, nw1Var);
                                this.n = dv4Var2;
                                if (bv4VarH != null) {
                                    bv4VarH.i(dv4Var2);
                                    this.n = bv4VarH.g();
                                }
                                this.l |= 2;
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
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.k = vf0Var.d();
                }
                throw th;
            }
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
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int iE = (this.l & 1) == 1 ? uq.e(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iE += uq.g(2, this.n);
        }
        int size = this.k.size() + iE;
        this.p = size;
        return size;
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
        int i = this.l;
        if ((i & 1) != 1) {
            this.o = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.o = (byte) 0;
            return false;
        }
        if (this.n.c()) {
            this.o = (byte) 1;
            return true;
        }
        this.o = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        av4 av4Var = new av4((byte) 0);
        av4Var.o = dv4.z;
        return av4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        av4 av4Var = new av4((byte) 0);
        av4Var.o = dv4.z;
        av4Var.i(this);
        return av4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.z(1, this.m);
        }
        if ((this.l & 2) == 2) {
            uqVar.B(2, this.n);
        }
        uqVar.E(this.k);
    }

    public ev4() {
        this.o = (byte) -1;
        this.p = -1;
        this.k = wf0.k;
    }

    public ev4(av4 av4Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.k = av4Var.k;
    }
}
