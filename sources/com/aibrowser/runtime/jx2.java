package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jx2 extends ja2 implements jo3 {
    public final /* synthetic */ byte l;
    public int m;
    public int n;
    public int o;

    public /* synthetic */ jx2(byte b) {
        this.l = b;
    }

    public final Object clone() {
        switch (this.l) {
            case 0:
                jx2 jx2Var = new jx2((byte) 0);
                jx2Var.i(g());
                return jx2Var;
            default:
                jx2 jx2Var2 = new jx2((byte) 1);
                jx2Var2.k(h());
                return jx2Var2;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.l) {
            case 0:
                kx2 kx2VarG = g();
                if (kx2VarG.c()) {
                    return kx2VarG;
                }
                throw new lu0((byte) 11);
            default:
                lx2 lx2VarH = h();
                if (lx2VarH.c()) {
                    return lx2VarH;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        lx2 lx2Var = null;
        kx2 kx2Var = null;
        switch (this.l) {
            case 0:
                try {
                    try {
                        kx2.r.getClass();
                        i(new kx2(yr0Var));
                        return this;
                    } catch (zp2 e) {
                        kx2 kx2Var2 = (kx2) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            kx2Var = kx2Var2;
                            if (kx2Var != null) {
                                i(kx2Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (kx2Var != null) {
                        i(kx2Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        lx2.r.getClass();
                        k(new lx2(yr0Var));
                        return this;
                    } catch (zp2 e2) {
                        lx2 lx2Var2 = (lx2) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            lx2Var = lx2Var2;
                            if (lx2Var != null) {
                                k(lx2Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (lx2Var != null) {
                        k(lx2Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.l) {
            case 0:
                i((kx2) qa2Var);
                break;
            default:
                k((lx2) qa2Var);
                break;
        }
        return this;
    }

    public kx2 g() {
        kx2 kx2Var = new kx2(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        kx2Var.m = this.n;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        kx2Var.n = this.o;
        kx2Var.l = i2;
        return kx2Var;
    }

    public lx2 h() {
        lx2 lx2Var = new lx2(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        lx2Var.m = this.n;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        lx2Var.n = this.o;
        lx2Var.l = i2;
        return lx2Var;
    }

    public void i(kx2 kx2Var) {
        if (kx2Var == kx2.q) {
            return;
        }
        int i = kx2Var.l;
        if ((i & 1) == 1) {
            int i2 = kx2Var.m;
            this.m = 1 | this.m;
            this.n = i2;
        }
        if ((i & 2) == 2) {
            int i3 = kx2Var.n;
            this.m = 2 | this.m;
            this.o = i3;
        }
        this.k = this.k.b(kx2Var.k);
    }

    public void k(lx2 lx2Var) {
        if (lx2Var == lx2.q) {
            return;
        }
        int i = lx2Var.l;
        if ((i & 1) == 1) {
            int i2 = lx2Var.m;
            this.m = 1 | this.m;
            this.n = i2;
        }
        if ((i & 2) == 2) {
            int i3 = lx2Var.n;
            this.m = 2 | this.m;
            this.o = i3;
        }
        this.k = this.k.b(lx2Var.k);
    }
}
