package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ox2 extends ja2 implements jo3 {
    public int l;
    public List m;
    public List n;

    public final Object clone() {
        ox2 ox2Var = new ox2();
        List list = Collections.EMPTY_LIST;
        ox2Var.m = list;
        ox2Var.n = list;
        ox2Var.h(g());
        return ox2Var;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        sx2 sx2VarG = g();
        if (sx2VarG.c()) {
            return sx2VarG;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        sx2 sx2Var = null;
        try {
            try {
                sx2.r.getClass();
                h(new sx2(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                sx2 sx2Var2 = (sx2) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    sx2Var = sx2Var2;
                    if (sx2Var != null) {
                        h(sx2Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (sx2Var != null) {
                h(sx2Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        h((sx2) qa2Var);
        return this;
    }

    public final sx2 g() {
        sx2 sx2Var = new sx2(this);
        int i = this.l;
        if ((i & 1) == 1) {
            this.m = Collections.unmodifiableList(this.m);
            i = this.l & (-2);
            this.l = i;
        }
        sx2Var.l = this.m;
        if ((i & 2) == 2) {
            this.n = Collections.unmodifiableList(this.n);
            this.l &= -3;
        }
        sx2Var.m = this.n;
        return sx2Var;
    }

    public final void h(sx2 sx2Var) {
        if (sx2Var == sx2.q) {
            return;
        }
        if (!sx2Var.l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = sx2Var.l;
                this.l &= -2;
            } else {
                if ((this.l & 1) != 1) {
                    this.m = new ArrayList(this.m);
                    this.l |= 1;
                }
                this.m.addAll(sx2Var.l);
            }
        }
        if (!sx2Var.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = sx2Var.m;
                this.l &= -3;
            } else {
                if ((this.l & 2) != 2) {
                    this.n = new ArrayList(this.n);
                    this.l |= 2;
                }
                this.n.addAll(sx2Var.m);
            }
        }
        this.k = this.k.b(sx2Var.k);
    }
}
