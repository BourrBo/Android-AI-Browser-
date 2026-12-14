package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nw4 extends ja2 implements jo3 {
    public int l;
    public ow4 m;
    public rw4 n;
    public int o;

    public final Object clone() {
        nw4 nw4Var = new nw4();
        nw4Var.m = ow4.INV;
        nw4Var.n = rw4.E;
        nw4Var.h(g());
        return nw4Var;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        pw4 pw4VarG = g();
        if (pw4VarG.c()) {
            return pw4VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        pw4 pw4Var = null;
        try {
            try {
                pw4.s.getClass();
                h(new pw4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                pw4 pw4Var2 = (pw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    pw4Var = pw4Var2;
                    if (pw4Var != null) {
                        h(pw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (pw4Var != null) {
                h(pw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        h((pw4) qa2Var);
        return this;
    }

    public final pw4 g() {
        pw4 pw4Var = new pw4(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        pw4Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        pw4Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        pw4Var.o = this.o;
        pw4Var.l = i2;
        return pw4Var;
    }

    public final void h(pw4 pw4Var) {
        rw4 rw4Var;
        if (pw4Var == pw4.r) {
            return;
        }
        if ((pw4Var.l & 1) == 1) {
            ow4 ow4Var = pw4Var.m;
            ow4Var.getClass();
            this.l = 1 | this.l;
            this.m = ow4Var;
        }
        if ((pw4Var.l & 2) == 2) {
            rw4 rw4Var2 = pw4Var.n;
            if ((this.l & 2) != 2 || (rw4Var = this.n) == rw4.E) {
                this.n = rw4Var2;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var);
                qw4VarR.k(rw4Var2);
                this.n = qw4VarR.h();
            }
            this.l |= 2;
        }
        if ((pw4Var.l & 4) == 4) {
            int i = pw4Var.o;
            this.l = 4 | this.l;
            this.o = i;
        }
        this.k = this.k.b(pw4Var.k);
    }
}
