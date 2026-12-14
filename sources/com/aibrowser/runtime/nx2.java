package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nx2 extends qa2 {
    public static final nx2 t;
    public static final ix2 u = new ix2((byte) 2);
    public final wf0 k;
    public int l;
    public kx2 m;
    public lx2 n;
    public lx2 o;
    public lx2 p;
    public lx2 q;
    public byte r;
    public int s;

    static {
        nx2 nx2Var = new nx2();
        t = nx2Var;
        nx2Var.m = kx2.q;
        lx2 lx2Var = lx2.q;
        nx2Var.n = lx2Var;
        nx2Var.o = lx2Var;
        nx2Var.p = lx2Var;
        nx2Var.q = lx2Var;
    }

    public nx2(yr0 yr0Var, nw1 nw1Var) {
        this.r = (byte) -1;
        this.s = -1;
        this.m = kx2.q;
        lx2 lx2Var = lx2.q;
        this.n = lx2Var;
        this.o = lx2Var;
        this.p = lx2Var;
        this.q = lx2Var;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        jx2 jx2VarI = null;
                        if (iN == 10) {
                            if ((this.l & 1) == 1) {
                                kx2 kx2Var = this.m;
                                kx2Var.getClass();
                                jx2VarI = new jx2((byte) 0);
                                jx2VarI.i(kx2Var);
                            }
                            kx2 kx2Var2 = (kx2) yr0Var.g(kx2.r, nw1Var);
                            this.m = kx2Var2;
                            if (jx2VarI != null) {
                                jx2VarI.i(kx2Var2);
                                this.m = jx2VarI.g();
                            }
                            this.l |= 1;
                        } else if (iN == 18) {
                            if ((this.l & 2) == 2) {
                                lx2 lx2Var2 = this.n;
                                lx2Var2.getClass();
                                jx2VarI = lx2.i(lx2Var2);
                            }
                            lx2 lx2Var3 = (lx2) yr0Var.g(lx2.r, nw1Var);
                            this.n = lx2Var3;
                            if (jx2VarI != null) {
                                jx2VarI.k(lx2Var3);
                                this.n = jx2VarI.h();
                            }
                            this.l |= 2;
                        } else if (iN == 26) {
                            if ((this.l & 4) == 4) {
                                lx2 lx2Var4 = this.o;
                                lx2Var4.getClass();
                                jx2VarI = lx2.i(lx2Var4);
                            }
                            lx2 lx2Var5 = (lx2) yr0Var.g(lx2.r, nw1Var);
                            this.o = lx2Var5;
                            if (jx2VarI != null) {
                                jx2VarI.k(lx2Var5);
                                this.o = jx2VarI.h();
                            }
                            this.l |= 4;
                        } else if (iN == 34) {
                            if ((this.l & 8) == 8) {
                                lx2 lx2Var6 = this.p;
                                lx2Var6.getClass();
                                jx2VarI = lx2.i(lx2Var6);
                            }
                            lx2 lx2Var7 = (lx2) yr0Var.g(lx2.r, nw1Var);
                            this.p = lx2Var7;
                            if (jx2VarI != null) {
                                jx2VarI.k(lx2Var7);
                                this.p = jx2VarI.h();
                            }
                            this.l |= 8;
                        } else if (iN == 42) {
                            if ((this.l & 16) == 16) {
                                lx2 lx2Var8 = this.q;
                                lx2Var8.getClass();
                                jx2VarI = lx2.i(lx2Var8);
                            }
                            lx2 lx2Var9 = (lx2) yr0Var.g(lx2.r, nw1Var);
                            this.q = lx2Var9;
                            if (jx2VarI != null) {
                                jx2VarI.k(lx2Var9);
                                this.q = jx2VarI.h();
                            }
                            this.l |= 16;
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
        int i = this.s;
        if (i != -1) {
            return i;
        }
        int iG = (this.l & 1) == 1 ? uq.g(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iG += uq.g(2, this.n);
        }
        if ((this.l & 4) == 4) {
            iG += uq.g(3, this.o);
        }
        if ((this.l & 8) == 8) {
            iG += uq.g(4, this.p);
        }
        if ((this.l & 16) == 16) {
            iG += uq.g(5, this.q);
        }
        int size = this.k.size() + iG;
        this.s = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.r;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.r = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return mx2.i();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        mx2 mx2VarI = mx2.i();
        mx2VarI.l(this);
        return mx2VarI;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.B(1, this.m);
        }
        if ((this.l & 2) == 2) {
            uqVar.B(2, this.n);
        }
        if ((this.l & 4) == 4) {
            uqVar.B(3, this.o);
        }
        if ((this.l & 8) == 8) {
            uqVar.B(4, this.p);
        }
        if ((this.l & 16) == 16) {
            uqVar.B(5, this.q);
        }
        uqVar.E(this.k);
    }

    public final boolean i() {
        return (this.l & 4) == 4;
    }

    public nx2() {
        this.r = (byte) -1;
        this.s = -1;
        this.k = wf0.k;
    }

    public nx2(mx2 mx2Var) {
        this.r = (byte) -1;
        this.s = -1;
        this.k = mx2Var.k;
    }
}
