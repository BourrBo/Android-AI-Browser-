package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vv4 extends ja2 implements jo3 {
    public int l;
    public int m;
    public int n;
    public wv4 o;
    public rw4 p;
    public int q;
    public List r;
    public List s;

    public static vv4 h() {
        vv4 vv4Var = new vv4();
        vv4Var.o = wv4.TRUE;
        vv4Var.p = rw4.E;
        List list = Collections.EMPTY_LIST;
        vv4Var.r = list;
        vv4Var.s = list;
        return vv4Var;
    }

    public final Object clone() {
        vv4 vv4VarH = h();
        vv4VarH.i(g());
        return vv4VarH;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        xv4 xv4VarG = g();
        if (xv4VarG.c()) {
            return xv4VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        xv4 xv4Var = null;
        try {
            try {
                xv4.w.getClass();
                i(new xv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                xv4 xv4Var2 = (xv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    xv4Var = xv4Var2;
                    if (xv4Var != null) {
                        i(xv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (xv4Var != null) {
                i(xv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        i((xv4) qa2Var);
        return this;
    }

    public final xv4 g() {
        xv4 xv4Var = new xv4(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        xv4Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        xv4Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        xv4Var.o = this.o;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        xv4Var.p = this.p;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        xv4Var.q = this.q;
        if ((i & 32) == 32) {
            this.r = Collections.unmodifiableList(this.r);
            i = this.l & (-33);
            this.l = i;
        }
        xv4Var.r = this.r;
        if ((i & 64) == 64) {
            this.s = Collections.unmodifiableList(this.s);
            this.l &= -65;
        }
        xv4Var.s = this.s;
        xv4Var.l = i2;
        return xv4Var;
    }

    public final void i(xv4 xv4Var) {
        rw4 rw4Var;
        if (xv4Var == xv4.v) {
            return;
        }
        int i = xv4Var.l;
        if ((i & 1) == 1) {
            int i2 = xv4Var.m;
            this.l = 1 | this.l;
            this.m = i2;
        }
        if ((i & 2) == 2) {
            int i3 = xv4Var.n;
            this.l = 2 | this.l;
            this.n = i3;
        }
        if ((i & 4) == 4) {
            wv4 wv4Var = xv4Var.o;
            wv4Var.getClass();
            this.l = 4 | this.l;
            this.o = wv4Var;
        }
        if ((xv4Var.l & 8) == 8) {
            rw4 rw4Var2 = xv4Var.p;
            if ((this.l & 8) != 8 || (rw4Var = this.p) == rw4.E) {
                this.p = rw4Var2;
            } else {
                qw4 qw4VarR = rw4.r(rw4Var);
                qw4VarR.k(rw4Var2);
                this.p = qw4VarR.h();
            }
            this.l |= 8;
        }
        if ((xv4Var.l & 16) == 16) {
            int i4 = xv4Var.q;
            this.l = 16 | this.l;
            this.q = i4;
        }
        if (!xv4Var.r.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = xv4Var.r;
                this.l &= -33;
            } else {
                if ((this.l & 32) != 32) {
                    this.r = new ArrayList(this.r);
                    this.l |= 32;
                }
                this.r.addAll(xv4Var.r);
            }
        }
        if (!xv4Var.s.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = xv4Var.s;
                this.l &= -65;
            } else {
                if ((this.l & 64) != 64) {
                    this.s = new ArrayList(this.s);
                    this.l |= 64;
                }
                this.s.addAll(xv4Var.s);
            }
        }
        this.k = this.k.b(xv4Var.k);
    }
}
