package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cw4 extends ma2 {
    public final /* synthetic */ byte n;
    public int o;
    public List p;
    public List q;
    public Object r;
    public qa2 s;
    public qa2 t;

    public /* synthetic */ cw4(byte b) {
        this.n = b;
    }

    public static cw4 k() {
        cw4 cw4Var = new cw4((byte) 0);
        List list = Collections.EMPTY_LIST;
        cw4Var.p = list;
        cw4Var.q = list;
        cw4Var.r = list;
        cw4Var.s = xw4.q;
        cw4Var.t = ex4.o;
        return cw4Var;
    }

    public static cw4 l() {
        cw4 cw4Var = new cw4((byte) 1);
        cw4Var.r = mw4.o;
        cw4Var.s = kw4.o;
        cw4Var.t = dw4.u;
        List list = Collections.EMPTY_LIST;
        cw4Var.p = list;
        cw4Var.q = list;
        return cw4Var;
    }

    public final Object clone() {
        switch (this.n) {
            case 0:
                cw4 cw4VarK = k();
                cw4VarK.n(h());
                return cw4VarK;
            default:
                cw4 cw4VarL = l();
                cw4VarL.o(i());
                return cw4VarL;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.n) {
            case 0:
                dw4 dw4VarH = h();
                if (dw4VarH.c()) {
                    return dw4VarH;
                }
                throw new lu0((byte) 11);
            default:
                ew4 ew4VarI = i();
                if (ew4VarI.c()) {
                    return ew4VarI;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        ew4 ew4Var = null;
        dw4 dw4Var = null;
        switch (this.n) {
            case 0:
                try {
                    try {
                        dw4.v.getClass();
                        n(new dw4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e) {
                        dw4 dw4Var2 = (dw4) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            dw4Var = dw4Var2;
                            if (dw4Var != null) {
                                n(dw4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dw4Var != null) {
                        n(dw4Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        ew4.v.getClass();
                        o(new ew4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e2) {
                        ew4 ew4Var2 = (ew4) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            ew4Var = ew4Var2;
                            if (ew4Var != null) {
                                o(ew4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (ew4Var != null) {
                        o(ew4Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.n) {
            case 0:
                n((dw4) qa2Var);
                break;
            default:
                o((ew4) qa2Var);
                break;
        }
        return this;
    }

    public dw4 h() {
        int i;
        dw4 dw4Var = new dw4(this);
        int i2 = this.o;
        if ((i2 & 1) == 1) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.o & (-2);
            this.o = i;
        } else {
            i = i2;
        }
        dw4Var.n = this.p;
        if ((i & 2) == 2) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.o & (-3);
            this.o = i;
        }
        dw4Var.o = this.q;
        if ((i & 4) == 4) {
            this.r = Collections.unmodifiableList((List) this.r);
            this.o &= -5;
        }
        dw4Var.p = (List) this.r;
        int i3 = (i2 & 8) != 8 ? 0 : 1;
        dw4Var.q = (xw4) this.s;
        if ((i2 & 16) == 16) {
            i3 |= 2;
        }
        dw4Var.r = (ex4) this.t;
        dw4Var.m = i3;
        return dw4Var;
    }

    public ew4 i() {
        ew4 ew4Var = new ew4(this);
        int i = this.o;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ew4Var.n = (mw4) this.r;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ew4Var.o = (kw4) this.s;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ew4Var.p = (dw4) this.t;
        if ((i & 8) == 8) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.o & (-9);
            this.o = i;
        }
        ew4Var.q = this.p;
        if ((i & 16) == 16) {
            this.q = Collections.unmodifiableList(this.q);
            this.o &= -17;
        }
        ew4Var.r = this.q;
        ew4Var.m = i2;
        return ew4Var;
    }

    public void n(dw4 dw4Var) {
        ex4 ex4Var;
        xw4 xw4Var;
        if (dw4Var == dw4.u) {
            return;
        }
        if (!dw4Var.n.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = dw4Var.n;
                this.o &= -2;
            } else {
                if ((this.o & 1) != 1) {
                    this.p = new ArrayList(this.p);
                    this.o |= 1;
                }
                this.p.addAll(dw4Var.n);
            }
        }
        if (!dw4Var.o.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = dw4Var.o;
                this.o &= -3;
            } else {
                if ((this.o & 2) != 2) {
                    this.q = new ArrayList(this.q);
                    this.o |= 2;
                }
                this.q.addAll(dw4Var.o);
            }
        }
        if (!dw4Var.p.isEmpty()) {
            if (((List) this.r).isEmpty()) {
                this.r = dw4Var.p;
                this.o &= -5;
            } else {
                if ((this.o & 4) != 4) {
                    this.r = new ArrayList((List) this.r);
                    this.o |= 4;
                }
                ((List) this.r).addAll(dw4Var.p);
            }
        }
        if ((dw4Var.m & 1) == 1) {
            xw4 xw4Var2 = dw4Var.q;
            if ((this.o & 8) != 8 || (xw4Var = (xw4) this.s) == xw4.q) {
                this.s = xw4Var2;
            } else {
                fv4 fv4VarI = xw4.i(xw4Var);
                fv4VarI.k(xw4Var2);
                this.s = fv4VarI.h();
            }
            this.o |= 8;
        }
        if ((dw4Var.m & 2) == 2) {
            ex4 ex4Var2 = dw4Var.r;
            if ((this.o & 16) != 16 || (ex4Var = (ex4) this.t) == ex4.o) {
                this.t = ex4Var2;
            } else {
                nv4 nv4Var = new nv4((byte) 2);
                nv4Var.n = Collections.EMPTY_LIST;
                nv4Var.p(ex4Var);
                nv4Var.p(ex4Var2);
                this.t = nv4Var.k();
            }
            this.o |= 16;
        }
        g(dw4Var);
        this.k = this.k.b(dw4Var.l);
    }

    public void o(ew4 ew4Var) {
        dw4 dw4Var;
        kw4 kw4Var;
        mw4 mw4Var;
        if (ew4Var == ew4.u) {
            return;
        }
        if ((ew4Var.m & 1) == 1) {
            mw4 mw4Var2 = ew4Var.n;
            if ((this.o & 1) != 1 || (mw4Var = (mw4) this.r) == mw4.o) {
                this.r = mw4Var2;
            } else {
                nv4 nv4Var = new nv4((byte) 3);
                nv4Var.n = bc3.l;
                nv4Var.o(mw4Var);
                nv4Var.o(mw4Var2);
                this.r = nv4Var.i();
            }
            this.o |= 1;
        }
        if ((ew4Var.m & 2) == 2) {
            kw4 kw4Var2 = ew4Var.o;
            if ((this.o & 2) != 2 || (kw4Var = (kw4) this.s) == kw4.o) {
                this.s = kw4Var2;
            } else {
                nv4 nv4Var2 = new nv4((byte) 1);
                nv4Var2.n = Collections.EMPTY_LIST;
                nv4Var2.n(kw4Var);
                nv4Var2.n(kw4Var2);
                this.s = nv4Var2.h();
            }
            this.o |= 2;
        }
        if ((ew4Var.m & 4) == 4) {
            dw4 dw4Var2 = ew4Var.p;
            if ((this.o & 4) != 4 || (dw4Var = (dw4) this.t) == dw4.u) {
                this.t = dw4Var2;
            } else {
                cw4 cw4VarK = k();
                cw4VarK.n(dw4Var);
                cw4VarK.n(dw4Var2);
                this.t = cw4VarK.h();
            }
            this.o |= 4;
        }
        if (!ew4Var.q.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = ew4Var.q;
                this.o &= -9;
            } else {
                if ((this.o & 8) != 8) {
                    this.p = new ArrayList(this.p);
                    this.o |= 8;
                }
                this.p.addAll(ew4Var.q);
            }
        }
        if (!ew4Var.r.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = ew4Var.r;
                this.o &= -17;
            } else {
                if ((this.o & 16) != 16) {
                    this.q = new ArrayList(this.q);
                    this.o |= 16;
                }
                this.q.addAll(ew4Var.r);
            }
        }
        g(ew4Var);
        this.k = this.k.b(ew4Var.l);
    }
}
