package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lv4 extends ma2 {
    public int n;
    public int o;
    public List p;
    public List q;
    public List r;
    public List s;

    public static lv4 i() {
        lv4 lv4Var = new lv4();
        lv4Var.o = 6;
        List list = Collections.EMPTY_LIST;
        lv4Var.p = list;
        lv4Var.q = list;
        lv4Var.r = list;
        lv4Var.s = list;
        return lv4Var;
    }

    public final Object clone() {
        lv4 lv4VarI = i();
        lv4VarI.k(h());
        return lv4VarI;
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        mv4 mv4VarH = h();
        if (mv4VarH.c()) {
            return mv4VarH;
        }
        throw new lu0((byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        mv4 mv4Var = null;
        try {
            try {
                mv4.v.getClass();
                k(new mv4(yr0Var, nw1Var));
                return this;
            } catch (zp2 e) {
                mv4 mv4Var2 = (mv4) e.k;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    mv4Var = mv4Var2;
                    if (mv4Var != null) {
                        k(mv4Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (mv4Var != null) {
                k(mv4Var);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        k((mv4) qa2Var);
        return this;
    }

    public final mv4 h() {
        mv4 mv4Var = new mv4(this);
        int i = this.n;
        int i2 = (i & 1) != 1 ? 0 : 1;
        mv4Var.n = this.o;
        if ((i & 2) == 2) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.n & (-3);
            this.n = i;
        }
        mv4Var.o = this.p;
        if ((i & 4) == 4) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.n & (-5);
            this.n = i;
        }
        mv4Var.p = this.q;
        if ((i & 8) == 8) {
            this.r = Collections.unmodifiableList(this.r);
            i = this.n & (-9);
            this.n = i;
        }
        mv4Var.q = this.r;
        if ((i & 16) == 16) {
            this.s = Collections.unmodifiableList(this.s);
            this.n &= -17;
        }
        mv4Var.r = this.s;
        mv4Var.m = i2;
        return mv4Var;
    }

    public final void k(mv4 mv4Var) {
        if (mv4Var == mv4.u) {
            return;
        }
        if ((mv4Var.m & 1) == 1) {
            int i = mv4Var.n;
            this.n = 1 | this.n;
            this.o = i;
        }
        if (!mv4Var.o.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = mv4Var.o;
                this.n &= -3;
            } else {
                if ((this.n & 2) != 2) {
                    this.p = new ArrayList(this.p);
                    this.n |= 2;
                }
                this.p.addAll(mv4Var.o);
            }
        }
        if (!mv4Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = mv4Var.p;
                this.n &= -5;
            } else {
                if ((this.n & 4) != 4) {
                    this.q = new ArrayList(this.q);
                    this.n |= 4;
                }
                this.q.addAll(mv4Var.p);
            }
        }
        if (!mv4Var.q.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = mv4Var.q;
                this.n &= -9;
            } else {
                if ((this.n & 8) != 8) {
                    this.r = new ArrayList(this.r);
                    this.n |= 8;
                }
                this.r.addAll(mv4Var.q);
            }
        }
        if (!mv4Var.r.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = mv4Var.r;
                this.n &= -17;
            } else {
                if ((this.n & 16) != 16) {
                    this.s = new ArrayList(this.s);
                    this.n |= 16;
                }
                this.s.addAll(mv4Var.r);
            }
        }
        g(mv4Var);
        this.k = this.k.b(mv4Var.l);
    }
}
