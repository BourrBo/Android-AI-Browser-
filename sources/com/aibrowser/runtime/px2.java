package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class px2 extends ja2 implements jo3 {
    public int l;
    public int m;
    public int n;
    public Object o;
    public qx2 p;
    public List q;
    public List r;

    public static px2 h() {
        px2 px2Var = new px2();
        px2Var.m = 1;
        px2Var.o = "";
        px2Var.p = qx2.NONE;
        List list = Collections.EMPTY_LIST;
        px2Var.q = list;
        px2Var.r = list;
        return px2Var;
    }

    public final Object clone() {
        px2 px2VarH = h();
        px2VarH.i(g());
        return px2VarH;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        rx2 rx2VarG = g();
        if (rx2VarG.c()) {
            return rx2VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        rx2 rx2Var = null;
        try {
            try {
                rx2.x.getClass();
                i(new rx2(yr0Var));
                return this;
            } catch (zp2 e) {
                rx2 rx2Var2 = (rx2) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    rx2Var = rx2Var2;
                    if (rx2Var != null) {
                        i(rx2Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (rx2Var != null) {
                i(rx2Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        i((rx2) qa2Var);
        return this;
    }

    public final rx2 g() {
        rx2 rx2Var = new rx2(this);
        int i = this.l;
        int i2 = (i & 1) != 1 ? 0 : 1;
        rx2Var.m = this.m;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        rx2Var.n = this.n;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        rx2Var.o = this.o;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        rx2Var.p = this.p;
        if ((i & 16) == 16) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.l & (-17);
            this.l = i;
        }
        rx2Var.q = this.q;
        if ((i & 32) == 32) {
            this.r = Collections.unmodifiableList(this.r);
            this.l &= -33;
        }
        rx2Var.s = this.r;
        rx2Var.l = i2;
        return rx2Var;
    }

    public final void i(rx2 rx2Var) {
        if (rx2Var == rx2.w) {
            return;
        }
        int i = rx2Var.l;
        if ((i & 1) == 1) {
            int i2 = rx2Var.m;
            this.l = 1 | this.l;
            this.m = i2;
        }
        if ((i & 2) == 2) {
            int i3 = rx2Var.n;
            this.l = 2 | this.l;
            this.n = i3;
        }
        if ((i & 4) == 4) {
            this.l |= 4;
            this.o = rx2Var.o;
        }
        if ((i & 8) == 8) {
            qx2 qx2Var = rx2Var.p;
            qx2Var.getClass();
            this.l = 8 | this.l;
            this.p = qx2Var;
        }
        if (!rx2Var.q.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = rx2Var.q;
                this.l &= -17;
            } else {
                if ((this.l & 16) != 16) {
                    this.q = new ArrayList(this.q);
                    this.l |= 16;
                }
                this.q.addAll(rx2Var.q);
            }
        }
        if (!rx2Var.s.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = rx2Var.s;
                this.l &= -33;
            } else {
                if ((this.l & 32) != 32) {
                    this.r = new ArrayList(this.r);
                    this.l |= 32;
                }
                this.r.addAll(rx2Var.s);
            }
        }
        this.k = this.k.b(rx2Var.k);
    }
}
