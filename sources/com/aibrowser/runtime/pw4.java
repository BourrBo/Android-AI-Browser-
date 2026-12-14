package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pw4 extends qa2 {
    public static final pw4 r;
    public static final ix2 s = new ix2((byte) 23);
    public final wf0 k;
    public int l;
    public ow4 m;
    public rw4 n;
    public int o;
    public byte p;
    public int q;

    static {
        pw4 pw4Var = new pw4();
        r = pw4Var;
        pw4Var.m = ow4.INV;
        pw4Var.n = rw4.E;
        pw4Var.o = 0;
    }

    public pw4(yr0 yr0Var, nw1 nw1Var) {
        this.p = (byte) -1;
        this.q = -1;
        ow4 ow4Var = ow4.INV;
        this.m = ow4Var;
        this.n = rw4.E;
        boolean z = false;
        this.o = 0;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        while (!z) {
            try {
                try {
                    try {
                        int iN = yr0Var.n();
                        if (iN != 0) {
                            qw4 qw4VarR = null;
                            ow4 ow4Var2 = null;
                            if (iN == 8) {
                                int iK = yr0Var.k();
                                if (iK == 0) {
                                    ow4Var2 = ow4.IN;
                                } else if (iK == 1) {
                                    ow4Var2 = ow4.OUT;
                                } else if (iK == 2) {
                                    ow4Var2 = ow4Var;
                                } else if (iK == 3) {
                                    ow4Var2 = ow4.STAR;
                                }
                                if (ow4Var2 == null) {
                                    uqVarT.I(iN);
                                    uqVarT.I(iK);
                                } else {
                                    this.l |= 1;
                                    this.m = ow4Var2;
                                }
                            } else if (iN == 18) {
                                if ((this.l & 2) == 2) {
                                    rw4 rw4Var = this.n;
                                    rw4Var.getClass();
                                    qw4VarR = rw4.r(rw4Var);
                                }
                                rw4 rw4Var2 = (rw4) yr0Var.g(rw4.F, nw1Var);
                                this.n = rw4Var2;
                                if (qw4VarR != null) {
                                    qw4VarR.k(rw4Var2);
                                    this.n = qw4VarR.h();
                                }
                                this.l |= 2;
                            } else if (iN == 24) {
                                this.l |= 4;
                                this.o = yr0Var.k();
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
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int iD = (this.l & 1) == 1 ? uq.d(1, this.m.k) : 0;
        if ((this.l & 2) == 2) {
            iD += uq.g(2, this.n);
        }
        if ((this.l & 4) == 4) {
            iD += uq.e(3, this.o);
        }
        int size = this.k.size() + iD;
        this.q = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.p;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.l & 2) != 2 || this.n.c()) {
            this.p = (byte) 1;
            return true;
        }
        this.p = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        nw4 nw4Var = new nw4();
        nw4Var.m = ow4.INV;
        nw4Var.n = rw4.E;
        return nw4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        nw4 nw4Var = new nw4();
        nw4Var.m = ow4.INV;
        nw4Var.n = rw4.E;
        nw4Var.h(this);
        return nw4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.y(1, this.m.k);
        }
        if ((this.l & 2) == 2) {
            uqVar.B(2, this.n);
        }
        if ((this.l & 4) == 4) {
            uqVar.z(3, this.o);
        }
        uqVar.E(this.k);
    }

    public pw4() {
        this.p = (byte) -1;
        this.q = -1;
        this.k = wf0.k;
    }

    public pw4(nw4 nw4Var) {
        this.p = (byte) -1;
        this.q = -1;
        this.k = nw4Var.k;
    }
}
