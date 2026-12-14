package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uw4 extends ma2 {
    public int n;
    public int o;
    public int p;
    public boolean q;
    public vw4 r;
    public List s;
    public List t;
    public List u;

    public static uw4 i() {
        uw4 uw4Var = new uw4();
        uw4Var.r = vw4.INV;
        List list = Collections.EMPTY_LIST;
        uw4Var.s = list;
        uw4Var.t = list;
        uw4Var.u = list;
        return uw4Var;
    }

    public final Object clone() {
        uw4 uw4VarI = i();
        uw4VarI.k(h());
        return uw4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        ww4 ww4VarH = h();
        if (ww4VarH.c()) {
            return ww4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        ww4 ww4Var = null;
        try {
            try {
                ww4.y.getClass();
                k(new ww4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                ww4 ww4Var2 = (ww4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    ww4Var = ww4Var2;
                    if (ww4Var != null) {
                        k(ww4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (ww4Var != null) {
                k(ww4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((ww4) qa2Var);
        return this;
    }

    public final ww4 h() {
        ww4 ww4Var = new ww4(this);
        int i = this.n;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ww4Var.n = this.o;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ww4Var.o = this.p;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ww4Var.p = this.q;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ww4Var.q = this.r;
        if ((i & 16) == 16) {
            this.s = Collections.unmodifiableList(this.s);
            i = this.n & (-17);
            this.n = i;
        }
        ww4Var.r = this.s;
        if ((i & 32) == 32) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.n & (-33);
            this.n = i;
        }
        ww4Var.s = this.t;
        if ((i & 64) == 64) {
            this.u = Collections.unmodifiableList(this.u);
            this.n &= -65;
        }
        ww4Var.u = this.u;
        ww4Var.m = i2;
        return ww4Var;
    }

    public final void k(ww4 ww4Var) {
        if (ww4Var == ww4.x) {
            return;
        }
        int i = ww4Var.m;
        if ((i & 1) == 1) {
            int i2 = ww4Var.n;
            this.n = 1 | this.n;
            this.o = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ww4Var.o;
            this.n = 2 | this.n;
            this.p = i3;
        }
        if ((i & 4) == 4) {
            boolean z = ww4Var.p;
            this.n = 4 | this.n;
            this.q = z;
        }
        if ((i & 8) == 8) {
            vw4 vw4Var = ww4Var.q;
            vw4Var.getClass();
            this.n = 8 | this.n;
            this.r = vw4Var;
        }
        if (!ww4Var.r.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = ww4Var.r;
                this.n &= -17;
            } else {
                if ((this.n & 16) != 16) {
                    this.s = new ArrayList(this.s);
                    this.n |= 16;
                }
                this.s.addAll(ww4Var.r);
            }
        }
        if (!ww4Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = ww4Var.s;
                this.n &= -33;
            } else {
                if ((this.n & 32) != 32) {
                    this.t = new ArrayList(this.t);
                    this.n |= 32;
                }
                this.t.addAll(ww4Var.s);
            }
        }
        if (!ww4Var.u.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = ww4Var.u;
                this.n &= -65;
            } else {
                if ((this.n & 64) != 64) {
                    this.u = new ArrayList(this.u);
                    this.n |= 64;
                }
                this.u.addAll(ww4Var.u);
            }
        }
        g(ww4Var);
        this.k = this.k.b(ww4Var.l);
    }
}
