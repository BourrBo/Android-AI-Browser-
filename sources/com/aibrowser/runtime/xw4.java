package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xw4 extends qa2 {
    public static final xw4 q;
    public static final ix2 r = new ix2((byte) 26);
    public final wf0 k;
    public int l;
    public List m;
    public int n;
    public byte o;
    public int p;

    static {
        xw4 xw4Var = new xw4();
        q = xw4Var;
        xw4Var.m = Collections.EMPTY_LIST;
        xw4Var.n = -1;
    }

    public xw4(yr0 yr0Var, nw1 nw1Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.m = Collections.EMPTY_LIST;
        this.n = -1;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if (!z2) {
                                    this.m = new ArrayList();
                                    z2 = true;
                                }
                                this.m.add(yr0Var.g(rw4.F, nw1Var));
                            } else if (iN == 16) {
                                this.l |= 1;
                                this.n = yr0Var.k();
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
                if (z2) {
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
        if (z2) {
            this.m = Collections.unmodifiableList(this.m);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.k = vf0Var.d();
        }
    }

    public static fv4 i(xw4 xw4Var) {
        fv4 fv4Var = new fv4((byte) 1);
        fv4Var.n = Collections.EMPTY_LIST;
        fv4Var.o = -1;
        fv4Var.k(xw4Var);
        return fv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            iE += uq.g(1, (d1) this.m.get(i2));
        }
        if ((this.l & 1) == 1) {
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
        for (int i = 0; i < this.m.size(); i++) {
            if (!((rw4) this.m.get(i)).c()) {
                this.o = (byte) 0;
                return false;
            }
        }
        this.o = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        fv4 fv4Var = new fv4((byte) 1);
        fv4Var.n = Collections.EMPTY_LIST;
        fv4Var.o = -1;
        return fv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        return i(this);
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        for (int i = 0; i < this.m.size(); i++) {
            uqVar.B(1, (d1) this.m.get(i));
        }
        if ((this.l & 1) == 1) {
            uqVar.z(2, this.n);
        }
        uqVar.E(this.k);
    }

    public xw4() {
        this.o = (byte) -1;
        this.p = -1;
        this.k = wf0.k;
    }

    public xw4(fv4 fv4Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.k = fv4Var.k;
    }
}
