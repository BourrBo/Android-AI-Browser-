package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv4 extends qa2 {
    public static final gv4 q;
    public static final ix2 r = new ix2((byte) 5);
    public final wf0 k;
    public int l;
    public int m;
    public List n;
    public byte o;
    public int p;

    static {
        gv4 gv4Var = new gv4();
        q = gv4Var;
        gv4Var.m = 0;
        gv4Var.n = Collections.EMPTY_LIST;
    }

    public gv4(yr0 yr0Var, nw1 nw1Var) {
        this.o = (byte) -1;
        this.p = -1;
        boolean z = false;
        this.m = 0;
        this.n = Collections.EMPTY_LIST;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        char c = 0;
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
                                if ((c & 2) != 2) {
                                    this.n = new ArrayList();
                                    c = 2;
                                }
                                this.n.add(yr0Var.g(ev4.r, nw1Var));
                            } else if (!yr0Var.q(iN, uqVarT)) {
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
                if ((c & 2) == 2) {
                    this.n = Collections.unmodifiableList(this.n);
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
        if ((c & 2) == 2) {
            this.n = Collections.unmodifiableList(this.n);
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
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            iE += uq.g(2, (d1) this.n.get(i2));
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
        if ((this.l & 1) != 1) {
            this.o = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((ev4) this.n.get(i)).c()) {
                this.o = (byte) 0;
                return false;
            }
        }
        this.o = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        fv4 fv4Var = new fv4((byte) 0);
        fv4Var.n = Collections.EMPTY_LIST;
        return fv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        fv4 fv4Var = new fv4((byte) 0);
        fv4Var.n = Collections.EMPTY_LIST;
        fv4Var.i(this);
        return fv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.z(1, this.m);
        }
        for (int i = 0; i < this.n.size(); i++) {
            uqVar.B(2, (d1) this.n.get(i));
        }
        uqVar.E(this.k);
    }

    public gv4() {
        this.o = (byte) -1;
        this.p = -1;
        this.k = wf0.k;
    }

    public gv4(fv4 fv4Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.k = fv4Var.k;
    }
}
