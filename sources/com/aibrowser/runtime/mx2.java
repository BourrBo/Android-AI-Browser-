package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mx2 extends ja2 implements jo3 {
    public final /* synthetic */ byte l;
    public int m;
    public Serializable n;
    public Object o;
    public qa2 p;
    public Serializable q;
    public Serializable r;

    public /* synthetic */ mx2(byte b) {
        this.l = b;
    }

    public static mx2 i() {
        mx2 mx2Var = new mx2((byte) 0);
        mx2Var.n = kx2.q;
        lx2 lx2Var = lx2.q;
        mx2Var.o = lx2Var;
        mx2Var.p = lx2Var;
        mx2Var.q = lx2Var;
        mx2Var.r = lx2Var;
        return mx2Var;
    }

    public static mx2 k() {
        mx2 mx2Var = new mx2((byte) 1);
        mx2Var.n = qv4.RETURNS_CONSTANT;
        mx2Var.o = Collections.EMPTY_LIST;
        mx2Var.p = xv4.v;
        mx2Var.q = rv4.AT_MOST_ONCE;
        mx2Var.r = pv4.CONCLUSION_CONDITION;
        return mx2Var;
    }

    public final Object clone() {
        switch (this.l) {
            case 0:
                mx2 mx2VarI = i();
                mx2VarI.l(g());
                return mx2VarI;
            default:
                mx2 mx2VarK = k();
                mx2VarK.n(h());
                return mx2VarK;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.l) {
            case 0:
                nx2 nx2VarG = g();
                if (nx2VarG.c()) {
                    return nx2VarG;
                }
                throw new lu0((byte) 11);
            default:
                sv4 sv4VarH = h();
                if (sv4VarH.c()) {
                    return sv4VarH;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        sv4 sv4Var = null;
        nx2 nx2Var = null;
        switch (this.l) {
            case 0:
                try {
                    try {
                        nx2.u.getClass();
                        l(new nx2(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e) {
                        nx2 nx2Var2 = (nx2) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            nx2Var = nx2Var2;
                            if (nx2Var != null) {
                                l(nx2Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (nx2Var != null) {
                        l(nx2Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        sv4.u.getClass();
                        n(new sv4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e2) {
                        sv4 sv4Var2 = (sv4) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            sv4Var = sv4Var2;
                            if (sv4Var != null) {
                                n(sv4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (sv4Var != null) {
                        n(sv4Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.l) {
            case 0:
                l((nx2) qa2Var);
                break;
            default:
                n((sv4) qa2Var);
                break;
        }
        return this;
    }

    public nx2 g() {
        nx2 nx2Var = new nx2(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        nx2Var.m = (kx2) this.n;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        nx2Var.n = (lx2) this.o;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        nx2Var.o = (lx2) this.p;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        nx2Var.p = (lx2) this.q;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        nx2Var.q = (lx2) this.r;
        nx2Var.l = i2;
        return nx2Var;
    }

    public sv4 h() {
        sv4 sv4Var = new sv4(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        sv4Var.m = (qv4) this.n;
        if ((i & 2) == 2) {
            this.o = Collections.unmodifiableList((List) this.o);
            this.m &= -3;
        }
        sv4Var.n = (List) this.o;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        sv4Var.o = (xv4) this.p;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        sv4Var.p = (rv4) this.q;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        sv4Var.q = (pv4) this.r;
        sv4Var.l = i2;
        return sv4Var;
    }

    public void l(nx2 nx2Var) {
        lx2 lx2Var;
        lx2 lx2Var2;
        lx2 lx2Var3;
        lx2 lx2Var4;
        kx2 kx2Var;
        if (nx2Var == nx2.t) {
            return;
        }
        if ((nx2Var.l & 1) == 1) {
            kx2 kx2Var2 = nx2Var.m;
            if ((this.m & 1) != 1 || (kx2Var = (kx2) this.n) == kx2.q) {
                this.n = kx2Var2;
            } else {
                jx2 jx2Var = new jx2((byte) 0);
                jx2Var.i(kx2Var);
                jx2Var.i(kx2Var2);
                this.n = jx2Var.g();
            }
            this.m |= 1;
        }
        if ((nx2Var.l & 2) == 2) {
            lx2 lx2Var5 = nx2Var.n;
            if ((this.m & 2) != 2 || (lx2Var4 = (lx2) this.o) == lx2.q) {
                this.o = lx2Var5;
            } else {
                jx2 jx2VarI = lx2.i(lx2Var4);
                jx2VarI.k(lx2Var5);
                this.o = jx2VarI.h();
            }
            this.m |= 2;
        }
        if (nx2Var.i()) {
            lx2 lx2Var6 = nx2Var.o;
            if ((this.m & 4) != 4 || (lx2Var3 = (lx2) this.p) == lx2.q) {
                this.p = lx2Var6;
            } else {
                jx2 jx2VarI2 = lx2.i(lx2Var3);
                jx2VarI2.k(lx2Var6);
                this.p = jx2VarI2.h();
            }
            this.m |= 4;
        }
        if ((nx2Var.l & 8) == 8) {
            lx2 lx2Var7 = nx2Var.p;
            if ((this.m & 8) != 8 || (lx2Var2 = (lx2) this.q) == lx2.q) {
                this.q = lx2Var7;
            } else {
                jx2 jx2VarI3 = lx2.i(lx2Var2);
                jx2VarI3.k(lx2Var7);
                this.q = jx2VarI3.h();
            }
            this.m |= 8;
        }
        if ((nx2Var.l & 16) == 16) {
            lx2 lx2Var8 = nx2Var.q;
            if ((this.m & 16) != 16 || (lx2Var = (lx2) this.r) == lx2.q) {
                this.r = lx2Var8;
            } else {
                jx2 jx2VarI4 = lx2.i(lx2Var);
                jx2VarI4.k(lx2Var8);
                this.r = jx2VarI4.h();
            }
            this.m |= 16;
        }
        this.k = this.k.b(nx2Var.k);
    }

    public void n(sv4 sv4Var) {
        xv4 xv4Var;
        if (sv4Var == sv4.t) {
            return;
        }
        if ((sv4Var.l & 1) == 1) {
            qv4 qv4Var = sv4Var.m;
            qv4Var.getClass();
            this.m = 1 | this.m;
            this.n = qv4Var;
        }
        if (!sv4Var.n.isEmpty()) {
            if (((List) this.o).isEmpty()) {
                this.o = sv4Var.n;
                this.m &= -3;
            } else {
                if ((this.m & 2) != 2) {
                    this.o = new ArrayList((List) this.o);
                    this.m |= 2;
                }
                ((List) this.o).addAll(sv4Var.n);
            }
        }
        if ((sv4Var.l & 2) == 2) {
            xv4 xv4Var2 = sv4Var.o;
            if ((this.m & 4) != 4 || (xv4Var = (xv4) this.p) == xv4.v) {
                this.p = xv4Var2;
            } else {
                vv4 vv4VarH = vv4.h();
                vv4VarH.i(xv4Var);
                vv4VarH.i(xv4Var2);
                this.p = vv4VarH.g();
            }
            this.m |= 4;
        }
        if ((sv4Var.l & 4) == 4) {
            rv4 rv4Var = sv4Var.p;
            rv4Var.getClass();
            this.m |= 8;
            this.q = rv4Var;
        }
        if ((sv4Var.l & 8) == 8) {
            pv4 pv4Var = sv4Var.q;
            pv4Var.getClass();
            this.m |= 16;
            this.r = pv4Var;
        }
        this.k = this.k.b(sv4Var.k);
    }
}
