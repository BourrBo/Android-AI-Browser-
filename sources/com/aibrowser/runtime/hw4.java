package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hw4 extends ja2 implements jo3 {
    public int l;
    public int m;
    public int n;
    public iw4 o;

    public final Object clone() {
        hw4 hw4Var = new hw4();
        hw4Var.m = -1;
        hw4Var.o = iw4.PACKAGE;
        hw4Var.h(g());
        return hw4Var;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        jw4 jw4VarG = g();
        if (jw4VarG.c()) {
            return jw4VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        jw4 jw4Var = null;
        try {
            try {
                jw4.s.getClass();
                h(new jw4(yr0Var));
                return this;
            } catch (zp2 e) {
                jw4 jw4Var2 = (jw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    jw4Var = jw4Var2;
                    if (jw4Var != null) {
                        h(jw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jw4Var != null) {
                h(jw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        h((jw4) qa2Var);
        return this;
    }

    public final jw4 g() {
        jw4 jw4Var = new jw4(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        jw4Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        jw4Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        jw4Var.o = this.o;
        jw4Var.l = i2;
        return jw4Var;
    }

    public final void h(jw4 jw4Var) {
        if (jw4Var == jw4.r) {
            return;
        }
        int i = jw4Var.l;
        if ((i & 1) == 1) {
            int i2 = jw4Var.m;
            this.l = 1 | this.l;
            this.m = i2;
        }
        if ((i & 2) == 2) {
            int i3 = jw4Var.n;
            this.l = 2 | this.l;
            this.n = i3;
        }
        if ((i & 4) == 4) {
            iw4 iw4Var = jw4Var.o;
            iw4Var.getClass();
            this.l = 4 | this.l;
            this.o = iw4Var;
        }
        this.k = this.k.b(jw4Var.k);
    }
}
