package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tv4 extends ma2 {
    public int n;
    public int o;
    public List p;

    public final Object clone() {
        tv4 tv4Var = new tv4();
        tv4Var.p = Collections.EMPTY_LIST;
        tv4Var.i(h());
        return tv4Var;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        uv4 uv4VarH = h();
        if (uv4VarH.c()) {
            return uv4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        uv4 uv4Var = null;
        try {
            try {
                uv4.s.getClass();
                i(new uv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                uv4 uv4Var2 = (uv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    uv4Var = uv4Var2;
                    if (uv4Var != null) {
                        i(uv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (uv4Var != null) {
                i(uv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        i((uv4) qa2Var);
        return this;
    }

    public final uv4 h() {
        uv4 uv4Var = new uv4(this);
        int i = this.n;
        int i2 = (i & 1) != 1 ? 0 : 1;
        uv4Var.n = this.o;
        if ((i & 2) == 2) {
            this.p = Collections.unmodifiableList(this.p);
            this.n &= -3;
        }
        uv4Var.o = this.p;
        uv4Var.m = i2;
        return uv4Var;
    }

    public final void i(uv4 uv4Var) {
        if (uv4Var == uv4.r) {
            return;
        }
        if ((uv4Var.m & 1) == 1) {
            int i = uv4Var.n;
            this.n = 1 | this.n;
            this.o = i;
        }
        if (!uv4Var.o.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = uv4Var.o;
                this.n &= -3;
            } else {
                if ((this.n & 2) != 2) {
                    this.p = new ArrayList(this.p);
                    this.n |= 2;
                }
                this.p.addAll(uv4Var.o);
            }
        }
        g(uv4Var);
        this.k = this.k.b(uv4Var.l);
    }
}
