package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dx4 extends qa2 {
    public static final dx4 u;
    public static final ix2 v = new ix2((byte) 28);
    public final wf0 k;
    public int l;
    public int m;
    public int n;
    public bx4 o;
    public int p;
    public int q;
    public cx4 r;
    public byte s;
    public int t;

    static {
        dx4 dx4Var = new dx4();
        u = dx4Var;
        dx4Var.m = 0;
        dx4Var.n = 0;
        dx4Var.o = bx4.ERROR;
        dx4Var.p = 0;
        dx4Var.q = 0;
        dx4Var.r = cx4.LANGUAGE_VERSION;
    }

    public dx4(yr0 yr0Var) {
        this.s = (byte) -1;
        this.t = -1;
        boolean z = false;
        this.m = 0;
        this.n = 0;
        bx4 bx4Var = bx4.ERROR;
        this.o = bx4Var;
        this.p = 0;
        this.q = 0;
        cx4 cx4Var = cx4.LANGUAGE_VERSION;
        this.r = cx4Var;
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
                        } else if (iN != 16) {
                            cx4 cx4Var2 = null;
                            bx4 bx4Var2 = null;
                            if (iN == 24) {
                                int iK = yr0Var.k();
                                if (iK == 0) {
                                    bx4Var2 = bx4.WARNING;
                                } else if (iK == 1) {
                                    bx4Var2 = bx4Var;
                                } else if (iK == 2) {
                                    bx4Var2 = bx4.HIDDEN;
                                }
                                if (bx4Var2 == null) {
                                    uqVarT.I(iN);
                                    uqVarT.I(iK);
                                } else {
                                    this.l |= 4;
                                    this.o = bx4Var2;
                                }
                            } else if (iN == 32) {
                                this.l |= 8;
                                this.p = yr0Var.k();
                            } else if (iN == 40) {
                                this.l |= 16;
                                this.q = yr0Var.k();
                            } else if (iN == 48) {
                                int iK2 = yr0Var.k();
                                if (iK2 == 0) {
                                    cx4Var2 = cx4Var;
                                } else if (iK2 == 1) {
                                    cx4Var2 = cx4.COMPILER_VERSION;
                                } else if (iK2 == 2) {
                                    cx4Var2 = cx4.API_VERSION;
                                }
                                if (cx4Var2 == null) {
                                    uqVarT.I(iN);
                                    uqVarT.I(iK2);
                                } else {
                                    this.l |= 32;
                                    this.r = cx4Var2;
                                }
                            } else if (!yr0Var.q(iN, uqVarT)) {
                            }
                        } else {
                            this.l |= 2;
                            this.n = yr0Var.k();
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
        int i = this.t;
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
        if ((this.l & 8) == 8) {
            iE += uq.e(4, this.p);
        }
        if ((this.l & 16) == 16) {
            iE += uq.e(5, this.q);
        }
        if ((this.l & 32) == 32) {
            iE += uq.d(6, this.r.k);
        }
        int size = this.k.size() + iE;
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
        this.s = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        ax4 ax4Var = new ax4();
        ax4Var.o = bx4.ERROR;
        ax4Var.r = cx4.LANGUAGE_VERSION;
        return ax4Var;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        ax4 ax4Var = new ax4();
        ax4Var.o = bx4.ERROR;
        ax4Var.r = cx4.LANGUAGE_VERSION;
        ax4Var.h(this);
        return ax4Var;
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
        if ((this.l & 8) == 8) {
            uqVar.z(4, this.p);
        }
        if ((this.l & 16) == 16) {
            uqVar.z(5, this.q);
        }
        if ((this.l & 32) == 32) {
            uqVar.y(6, this.r.k);
        }
        uqVar.E(this.k);
    }

    public dx4() {
        this.s = (byte) -1;
        this.t = -1;
        this.k = wf0.k;
    }

    public dx4(ax4 ax4Var) {
        this.s = (byte) -1;
        this.t = -1;
        this.k = ax4Var.k;
    }
}
