package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yw4 extends ma2 {
    public int n;
    public int o;
    public int p;
    public rw4 q;
    public int r;
    public rw4 s;
    public int t;
    public List u;
    public dv4 v;

    public static yw4 i() {
        yw4 yw4Var = new yw4();
        rw4 rw4Var = rw4.E;
        yw4Var.q = rw4Var;
        yw4Var.s = rw4Var;
        yw4Var.u = Collections.EMPTY_LIST;
        yw4Var.v = dv4.z;
        return yw4Var;
    }

    public final Object clone() {
        yw4 yw4VarI = i();
        yw4VarI.k(h());
        return yw4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        zw4 zw4VarH = h();
        if (zw4VarH.c()) {
            return zw4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        zw4 zw4Var = null;
        try {
            try {
                zw4.y.getClass();
                k(new zw4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                zw4 zw4Var2 = (zw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    zw4Var = zw4Var2;
                    if (zw4Var != null) {
                        k(zw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (zw4Var != null) {
                k(zw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((zw4) qa2Var);
        return this;
    }

    public final zw4 h() {
        zw4 zw4Var = new zw4(this);
        int i = this.n;
        int i2 = (i & 1) != 1 ? 0 : 1;
        zw4Var.n = this.o;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        zw4Var.o = this.p;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        zw4Var.p = this.q;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        zw4Var.q = this.r;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        zw4Var.r = this.s;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        zw4Var.s = this.t;
        if ((i & 64) == 64) {
            this.u = Collections.unmodifiableList(this.u);
            this.n &= -65;
        }
        zw4Var.t = this.u;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        zw4Var.u = this.v;
        zw4Var.m = i2;
        return zw4Var;
    }

    public final void k(zw4 zw4Var) {
        dv4 dv4Var;
        rw4 rw4Var;
        rw4 rw4Var2;
        if (zw4Var == zw4.x) {
            return;
        }
        int i = zw4Var.m;
        if ((i & 1) == 1) {
            int i2 = zw4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = zw4Var.o;
            this.n = 2 | this.n;
            this.p = i3;
        }
        if ((i & 4) == 4) {
            rw4 rw4Var3 = zw4Var.p;
            if ((this.n & 4) != 4 || (rw4Var2 = this.q) == rw4.E) {
                this.q = rw4Var3;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var2);
                qw4VarR.k(rw4Var3);
                this.q = qw4VarR.h();
            }
            this.n |= 4;
        }
        int i4 = zw4Var.m;
        if ((i4 & 8) == 8) {
            int i5 = zw4Var.q;
            this.n = 8 | this.n;
            this.r = i5;
        }
        if ((i4 & 16) == 16) {
            rw4 rw4Var4 = zw4Var.r;
            if ((this.n & 16) != 16 || (rw4Var = this.s) == rw4.E) {
                this.s = rw4Var4;
            } else {
                qw4 qw4VarR2 = rw4.r(rw4Var);
                qw4VarR2.k(rw4Var4);
                this.s = qw4VarR2.h();
            }
            this.n |= 16;
        }
        if ((zw4Var.m & 32) == 32) {
            int i6 = zw4Var.s;
            this.n = 32 | this.n;
            this.t = i6;
        }
        if (!zw4Var.t.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = zw4Var.t;
                this.n &= -65;
            } else {
                if ((this.n & 64) != 64) {
                    this.u = new ArrayList(this.u);
                    this.n |= 64;
                }
                this.u.addAll(zw4Var.t);
            }
        }
        if ((zw4Var.m & 64) == 64) {
            dv4 dv4Var2 = zw4Var.u;
            if ((this.n & 128) != 128 || (dv4Var = this.v) == dv4.z) {
                this.v = dv4Var2;
            } else {
                bv4 bv4VarH = bv4.h();
                bv4VarH.i(dv4Var);
                bv4VarH.i(dv4Var2);
                this.v = bv4VarH.g();
            }
            this.n |= 128;
        }
        g(zw4Var);
        this.k = this.k.b(zw4Var.l);
    }
}
