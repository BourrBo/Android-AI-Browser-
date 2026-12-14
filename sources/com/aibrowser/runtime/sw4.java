package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sw4 extends ma2 {
    public int n;
    public int o;
    public int p;
    public List q;
    public rw4 r;
    public int s;
    public rw4 t;
    public int u;
    public List v;
    public List w;
    public List x;

    public static sw4 i() {
        sw4 sw4Var = new sw4();
        sw4Var.o = 6;
        List list = Collections.EMPTY_LIST;
        sw4Var.q = list;
        rw4 rw4Var = rw4.E;
        sw4Var.r = rw4Var;
        sw4Var.t = rw4Var;
        sw4Var.v = list;
        sw4Var.w = list;
        sw4Var.x = list;
        return sw4Var;
    }

    public final Object clone() {
        sw4 sw4VarI = i();
        sw4VarI.k(h());
        return sw4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        tw4 tw4VarH = h();
        if (tw4VarH.c()) {
            return tw4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        tw4 tw4Var = null;
        try {
            try {
                tw4.A.getClass();
                k(new tw4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                tw4 tw4Var2 = (tw4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    tw4Var = tw4Var2;
                    if (tw4Var != null) {
                        k(tw4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (tw4Var != null) {
                k(tw4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((tw4) qa2Var);
        return this;
    }

    public final tw4 h() {
        int i;
        tw4 tw4Var = new tw4(this);
        int i2 = this.n;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        tw4Var.n = this.o;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        tw4Var.o = this.p;
        if ((i2 & 4) == 4) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.n & (-5);
            this.n = i;
        } else {
            i = i2;
        }
        tw4Var.p = this.q;
        if ((i2 & 8) == 8) {
            i3 |= 4;
        }
        tw4Var.q = this.r;
        if ((i2 & 16) == 16) {
            i3 |= 8;
        }
        tw4Var.r = this.s;
        if ((i2 & 32) == 32) {
            i3 |= 16;
        }
        tw4Var.s = this.t;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        tw4Var.t = this.u;
        if ((i & 128) == 128) {
            this.v = Collections.unmodifiableList(this.v);
            i = this.n & (-129);
            this.n = i;
        }
        tw4Var.u = this.v;
        if ((i & 256) == 256) {
            this.w = Collections.unmodifiableList(this.w);
            i = this.n & (-257);
            this.n = i;
        }
        tw4Var.v = this.w;
        if ((i & 512) == 512) {
            this.x = Collections.unmodifiableList(this.x);
            this.n &= -513;
        }
        tw4Var.w = this.x;
        tw4Var.m = i3;
        return tw4Var;
    }

    public final void k(tw4 tw4Var) {
        rw4 rw4Var;
        rw4 rw4Var2;
        if (tw4Var == tw4.z) {
            return;
        }
        int i = tw4Var.m;
        if ((i & 1) == 1) {
            int i2 = tw4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = tw4Var.o;
            this.n = 2 | this.n;
            this.p = i3;
        }
        if (!tw4Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = tw4Var.p;
                this.n &= -5;
            } else {
                if ((this.n & 4) != 4) {
                    this.q = new ArrayList(this.q);
                    this.n |= 4;
                }
                this.q.addAll(tw4Var.p);
            }
        }
        if ((tw4Var.m & 4) == 4) {
            rw4 rw4Var3 = tw4Var.q;
            if ((this.n & 8) != 8 || (rw4Var2 = this.r) == rw4.E) {
                this.r = rw4Var3;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var2);
                qw4VarR.k(rw4Var3);
                this.r = qw4VarR.h();
            }
            this.n |= 8;
        }
        int i4 = tw4Var.m;
        if ((i4 & 8) == 8) {
            int i5 = tw4Var.r;
            this.n |= 16;
            this.s = i5;
        }
        if ((i4 & 16) == 16) {
            rw4 rw4Var4 = tw4Var.s;
            if ((this.n & 32) != 32 || (rw4Var = this.t) == rw4.E) {
                this.t = rw4Var4;
            } else {
                qw4 qw4VarR2 = rw4.r(rw4Var);
                qw4VarR2.k(rw4Var4);
                this.t = qw4VarR2.h();
            }
            this.n |= 32;
        }
        if ((tw4Var.m & 32) == 32) {
            int i6 = tw4Var.t;
            this.n |= 64;
            this.u = i6;
        }
        if (!tw4Var.u.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = tw4Var.u;
                this.n &= -129;
            } else {
                if ((this.n & 128) != 128) {
                    this.v = new ArrayList(this.v);
                    this.n |= 128;
                }
                this.v.addAll(tw4Var.u);
            }
        }
        if (!tw4Var.v.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = tw4Var.v;
                this.n &= -257;
            } else {
                if ((this.n & 256) != 256) {
                    this.w = new ArrayList(this.w);
                    this.n |= 256;
                }
                this.w.addAll(tw4Var.v);
            }
        }
        if (!tw4Var.w.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = tw4Var.w;
                this.n &= -513;
            } else {
                if ((this.n & 512) != 512) {
                    this.x = new ArrayList(this.x);
                    this.n |= 512;
                }
                this.x.addAll(tw4Var.w);
            }
        }
        g(tw4Var);
        this.k = this.k.b(tw4Var.l);
    }
}
