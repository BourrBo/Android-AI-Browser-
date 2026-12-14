package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lx2 extends qa2 {
    public static final lx2 q;
    public static final ix2 r = new ix2((byte) 1);
    public final wf0 k;
    public int l;
    public int m;
    public int n;
    public byte o;
    public int p;

    static {
        lx2 lx2Var = new lx2();
        q = lx2Var;
        lx2Var.m = 0;
        lx2Var.n = 0;
    }

    public lx2(yr0 yr0Var) {
        this.o = (byte) -1;
        this.p = -1;
        boolean z = false;
        this.m = 0;
        this.n = 0;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.l |= 1;
                            this.m = yr0Var.k();
                        } else if (iN == 16) {
                            this.l |= 2;
                            this.n = yr0Var.k();
                        } else if (!yr0Var.q(iN, uqVarT)) {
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

    public static jx2 i(lx2 lx2Var) {
        jx2 jx2Var = new jx2((byte) 1);
        jx2Var.k(lx2Var);
        return jx2Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int iE = (this.l & 1) == 1 ? uq.e(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iE += uq.e(2, this.n);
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
        this.o = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return new jx2((byte) 1);
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        return i(this);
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
        uqVar.E(this.k);
    }

    public lx2() {
        this.o = (byte) -1;
        this.p = -1;
        this.k = wf0.k;
    }

    public lx2(jx2 jx2Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.k = jx2Var.k;
    }
}
