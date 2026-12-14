package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jw4 extends qa2 {
    public static final jw4 r;
    public static final ix2 s = new ix2((byte) 20);
    public final wf0 k;
    public int l;
    public int m;
    public int n;
    public iw4 o;
    public byte p;
    public int q;

    static {
        jw4 jw4Var = new jw4();
        r = jw4Var;
        jw4Var.m = -1;
        jw4Var.n = 0;
        jw4Var.o = iw4.PACKAGE;
    }

    public jw4(yr0 yr0Var) {
        this.p = (byte) -1;
        this.q = -1;
        this.m = -1;
        boolean z = false;
        this.n = 0;
        iw4 iw4Var = iw4.PACKAGE;
        this.o = iw4Var;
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
                        } else if (iN == 24) {
                            int iK = yr0Var.k();
                            iw4 iw4Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : iw4.LOCAL : iw4Var : iw4.CLASS;
                            if (iw4Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK);
                            } else {
                                this.l |= 4;
                                this.o = iw4Var2;
                            }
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

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int iE = (this.l & 1) == 1 ? uq.e(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iE += uq.e(2, this.n);
        }
        if ((this.l & 4) == 4) {
            iE += uq.d(3, this.o.k);
        }
        int size = this.k.size() + iE;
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
        if ((this.l & 2) == 2) {
            this.p = (byte) 1;
            return true;
        }
        this.p = (byte) 0;
        return false;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        hw4 hw4Var = new hw4();
        hw4Var.m = -1;
        hw4Var.o = iw4.PACKAGE;
        return hw4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        hw4 hw4Var = new hw4();
        hw4Var.m = -1;
        hw4Var.o = iw4.PACKAGE;
        hw4Var.h(this);
        return hw4Var;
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
        if ((this.l & 4) == 4) {
            uqVar.y(3, this.o.k);
        }
        uqVar.E(this.k);
    }

    public jw4() {
        this.p = (byte) -1;
        this.q = -1;
        this.k = wf0.k;
    }

    public jw4(hw4 hw4Var) {
        this.p = (byte) -1;
        this.q = -1;
        this.k = hw4Var.k;
    }
}
