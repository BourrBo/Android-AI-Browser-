package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bv4 extends ja2 implements jo3 {
    public int l;
    public cv4 m;
    public long n;
    public float o;
    public double p;
    public int q;
    public int r;
    public int s;
    public gv4 t;
    public List u;
    public int v;
    public int w;

    public static bv4 h() {
        bv4 bv4Var = new bv4();
        bv4Var.m = cv4.BYTE;
        bv4Var.t = gv4.q;
        bv4Var.u = Collections.EMPTY_LIST;
        return bv4Var;
    }

    public final Object clone() {
        bv4 bv4VarH = h();
        bv4VarH.i(g());
        return bv4VarH;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        dv4 dv4VarG = g();
        if (dv4VarG.c()) {
            return dv4VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        dv4 dv4Var = null;
        try {
            try {
                dv4.A.getClass();
                i(new dv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                dv4 dv4Var2 = (dv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    dv4Var = dv4Var2;
                    if (dv4Var != null) {
                        i(dv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (dv4Var != null) {
                i(dv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        i((dv4) qa2Var);
        return this;
    }

    public final dv4 g() {
        dv4 dv4Var = new dv4(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        dv4Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        dv4Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        dv4Var.o = this.o;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        dv4Var.p = this.p;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        dv4Var.q = this.q;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        dv4Var.r = this.r;
        if ((i & 64) == 64) {
            i2 |= 64;
        }
        dv4Var.s = this.s;
        if ((i & 128) == 128) {
            i2 |= 128;
        }
        dv4Var.t = this.t;
        if ((i & 256) == 256) {
            this.u = Collections.unmodifiableList(this.u);
            this.l &= -257;
        }
        dv4Var.u = this.u;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        dv4Var.v = this.v;
        if ((i & 1024) == 1024) {
            i2 |= 512;
        }
        dv4Var.w = this.w;
        dv4Var.l = i2;
        return dv4Var;
    }

    public final void i(dv4 dv4Var) {
        gv4 gv4Var;
        if (dv4Var == dv4.z) {
            return;
        }
        if ((dv4Var.l & 1) == 1) {
            cv4 cv4Var = dv4Var.m;
            cv4Var.getClass();
            this.l = 1 | this.l;
            this.m = cv4Var;
        }
        int i = dv4Var.l;
        if ((i & 2) == 2) {
            long j = dv4Var.n;
            this.l |= 2;
            this.n = j;
        }
        if ((i & 4) == 4) {
            float f = dv4Var.o;
            this.l = 4 | this.l;
            this.o = f;
        }
        if ((i & 8) == 8) {
            double d = dv4Var.p;
            this.l |= 8;
            this.p = d;
        }
        if ((i & 16) == 16) {
            int i2 = dv4Var.q;
            this.l = 16 | this.l;
            this.q = i2;
        }
        if ((i & 32) == 32) {
            int i3 = dv4Var.r;
            this.l = 32 | this.l;
            this.r = i3;
        }
        if ((i & 64) == 64) {
            int i4 = dv4Var.s;
            this.l = 64 | this.l;
            this.s = i4;
        }
        if ((i & 128) == 128) {
            gv4 gv4Var2 = dv4Var.t;
            if ((this.l & 128) != 128 || (gv4Var = this.t) == gv4.q) {
                this.t = gv4Var2;
            } else {
                fv4 fv4Var = new fv4((byte) 0);
                fv4Var.n = Collections.EMPTY_LIST;
                fv4Var.i(gv4Var);
                fv4Var.i(gv4Var2);
                this.t = fv4Var.g();
            }
            this.l |= 128;
        }
        if (!dv4Var.u.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = dv4Var.u;
                this.l &= -257;
            } else {
                if ((this.l & 256) != 256) {
                    this.u = new ArrayList(this.u);
                    this.l |= 256;
                }
                this.u.addAll(dv4Var.u);
            }
        }
        int i5 = dv4Var.l;
        if ((i5 & 256) == 256) {
            int i6 = dv4Var.v;
            this.l |= 512;
            this.v = i6;
        }
        if ((i5 & 512) == 512) {
            int i7 = dv4Var.w;
            this.l |= 1024;
            this.w = i7;
        }
        this.k = this.k.b(dv4Var.k);
    }
}
