package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ov4 extends qa2 {
    public static final ov4 o;
    public static final ix2 p = new ix2((byte) 11);
    public final wf0 k;
    public List l;
    public byte m;
    public int n;

    static {
        ov4 ov4Var = new ov4();
        o = ov4Var;
        ov4Var.l = Collections.EMPTY_LIST;
    }

    public ov4(yr0 yr0Var, nw1 nw1Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.l = Collections.EMPTY_LIST;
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
                                    this.l = new ArrayList();
                                    z2 = true;
                                }
                                this.l.add(yr0Var.g(sv4.u, nw1Var));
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
                if (z2) {
                    this.l = Collections.unmodifiableList(this.l);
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
            this.l = Collections.unmodifiableList(this.l);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.k = vf0Var.d();
        }
    }

    public static nv4 i(ov4 ov4Var) {
        nv4 nv4Var = new nv4((byte) 0);
        nv4Var.n = Collections.EMPTY_LIST;
        nv4Var.l(ov4Var);
        return nv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int iG = 0;
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            iG += uq.g(1, (d1) this.l.get(i2));
        }
        int size = this.k.size() + iG;
        this.n = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.l.size(); i++) {
            if (!((sv4) this.l.get(i)).c()) {
                this.m = (byte) 0;
                return false;
            }
        }
        this.m = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        nv4 nv4Var = new nv4((byte) 0);
        nv4Var.n = Collections.EMPTY_LIST;
        return nv4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        return i(this);
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        for (int i = 0; i < this.l.size(); i++) {
            uqVar.B(1, (d1) this.l.get(i));
        }
        uqVar.E(this.k);
    }

    public ov4() {
        this.m = (byte) -1;
        this.n = -1;
        this.k = wf0.k;
    }

    public ov4(nv4 nv4Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.k = nv4Var.k;
    }
}
