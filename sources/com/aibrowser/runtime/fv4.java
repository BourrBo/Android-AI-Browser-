package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv4 extends ja2 implements jo3 {
    public final /* synthetic */ byte l;
    public int m;
    public List n;
    public int o;

    public /* synthetic */ fv4(byte b) {
        this.l = b;
    }

    public final Object clone() {
        switch (this.l) {
            case 0:
                fv4 fv4Var = new fv4((byte) 0);
                fv4Var.n = Collections.EMPTY_LIST;
                fv4Var.i(g());
                return fv4Var;
            default:
                fv4 fv4Var2 = new fv4((byte) 1);
                fv4Var2.n = Collections.EMPTY_LIST;
                fv4Var2.o = -1;
                fv4Var2.k(h());
                return fv4Var2;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.l) {
            case 0:
                gv4 gv4VarG = g();
                if (gv4VarG.c()) {
                    return gv4VarG;
                }
                throw new lu0((byte) 11);
            default:
                xw4 xw4VarH = h();
                if (xw4VarH.c()) {
                    return xw4VarH;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        xw4 xw4Var = null;
        gv4 gv4Var = null;
        switch (this.l) {
            case 0:
                try {
                    try {
                        gv4.r.getClass();
                        i(new gv4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e) {
                        gv4 gv4Var2 = (gv4) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            gv4Var = gv4Var2;
                            if (gv4Var != null) {
                                i(gv4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (gv4Var != null) {
                        i(gv4Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        xw4.r.getClass();
                        k(new xw4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e2) {
                        xw4 xw4Var2 = (xw4) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            xw4Var = xw4Var2;
                            if (xw4Var != null) {
                                k(xw4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (xw4Var != null) {
                        k(xw4Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.l) {
            case 0:
                i((gv4) qa2Var);
                break;
            default:
                k((xw4) qa2Var);
                break;
        }
        return this;
    }

    public gv4 g() {
        gv4 gv4Var = new gv4(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        gv4Var.m = this.o;
        if ((i & 2) == 2) {
            this.n = Collections.unmodifiableList(this.n);
            this.m &= -3;
        }
        gv4Var.n = this.n;
        gv4Var.l = i2;
        return gv4Var;
    }

    public xw4 h() {
        xw4 xw4Var = new xw4(this);
        int i = this.m;
        if ((i & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
            this.m &= -2;
        }
        xw4Var.m = this.n;
        int i2 = (i & 2) != 2 ? 0 : 1;
        xw4Var.n = this.o;
        xw4Var.l = i2;
        return xw4Var;
    }

    public void i(gv4 gv4Var) {
        if (gv4Var == gv4.q) {
            return;
        }
        if ((gv4Var.l & 1) == 1) {
            int i = gv4Var.m;
            this.m = 1 | this.m;
            this.o = i;
        }
        if (!gv4Var.n.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = gv4Var.n;
                this.m &= -3;
            } else {
                if ((this.m & 2) != 2) {
                    this.n = new ArrayList(this.n);
                    this.m |= 2;
                }
                this.n.addAll(gv4Var.n);
            }
        }
        this.k = this.k.b(gv4Var.k);
    }

    public void k(xw4 xw4Var) {
        if (xw4Var == xw4.q) {
            return;
        }
        if (!xw4Var.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = xw4Var.m;
                this.m &= -2;
            } else {
                if ((this.m & 1) != 1) {
                    this.n = new ArrayList(this.n);
                    this.m |= 1;
                }
                this.n.addAll(xw4Var.m);
            }
        }
        if ((xw4Var.l & 1) == 1) {
            int i = xw4Var.n;
            this.m |= 2;
            this.o = i;
        }
        this.k = this.k.b(xw4Var.k);
    }
}
