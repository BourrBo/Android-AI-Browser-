package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax4 extends ja2 implements jo3 {
    public int l;
    public int m;
    public int n;
    public bx4 o;
    public int p;
    public int q;
    public cx4 r;

    public final Object clone() {
        ax4 ax4Var = new ax4();
        ax4Var.o = bx4.ERROR;
        ax4Var.r = cx4.LANGUAGE_VERSION;
        ax4Var.h(g());
        return ax4Var;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        dx4 dx4VarG = g();
        if (dx4VarG.c()) {
            return dx4VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        dx4 dx4Var = null;
        try {
            try {
                dx4.v.getClass();
                h(new dx4(yr0Var));
                return this;
            } catch (zp2 e) {
                dx4 dx4Var2 = (dx4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    dx4Var = dx4Var2;
                    if (dx4Var != null) {
                        h(dx4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (dx4Var != null) {
                h(dx4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        h((dx4) qa2Var);
        return this;
    }

    public final dx4 g() {
        dx4 dx4Var = new dx4(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        dx4Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        dx4Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        dx4Var.o = this.o;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        dx4Var.p = this.p;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        dx4Var.q = this.q;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        dx4Var.r = this.r;
        dx4Var.l = i2;
        return dx4Var;
    }

    public final void h(dx4 dx4Var) {
        if (dx4Var == dx4.u) {
            return;
        }
        int i = dx4Var.l;
        if ((i & 1) == 1) {
            int i2 = dx4Var.m;
            this.l = 1 | this.l;
            this.m = i2;
        }
        if ((i & 2) == 2) {
            int i3 = dx4Var.n;
            this.l = 2 | this.l;
            this.n = i3;
        }
        if ((i & 4) == 4) {
            bx4 bx4Var = dx4Var.o;
            bx4Var.getClass();
            this.l = 4 | this.l;
            this.o = bx4Var;
        }
        int i4 = dx4Var.l;
        if ((i4 & 8) == 8) {
            int i5 = dx4Var.p;
            this.l = 8 | this.l;
            this.p = i5;
        }
        if ((i4 & 16) == 16) {
            int i6 = dx4Var.q;
            this.l = 16 | this.l;
            this.q = i6;
        }
        if ((i4 & 32) == 32) {
            cx4 cx4Var = dx4Var.r;
            cx4Var.getClass();
            this.l = 32 | this.l;
            this.r = cx4Var;
        }
        this.k = this.k.b(dx4Var.k);
    }
}
