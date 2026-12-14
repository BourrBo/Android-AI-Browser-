package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nv4 extends ja2 implements jo3 {
    public final /* synthetic */ byte l;
    public int m;
    public List n;

    public /* synthetic */ nv4(byte b) {
        this.l = b;
    }

    public final Object clone() {
        switch (this.l) {
            case 0:
                nv4 nv4Var = new nv4((byte) 0);
                nv4Var.n = Collections.EMPTY_LIST;
                nv4Var.l(g());
                return nv4Var;
            case 1:
                nv4 nv4Var2 = new nv4((byte) 1);
                nv4Var2.n = Collections.EMPTY_LIST;
                nv4Var2.n(h());
                return nv4Var2;
            case 2:
                nv4 nv4Var3 = new nv4((byte) 2);
                nv4Var3.n = Collections.EMPTY_LIST;
                nv4Var3.p(k());
                return nv4Var3;
            default:
                nv4 nv4Var4 = new nv4((byte) 3);
                nv4Var4.n = bc3.l;
                nv4Var4.o(i());
                return nv4Var4;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.l) {
            case 0:
                ov4 ov4VarG = g();
                if (ov4VarG.c()) {
                    return ov4VarG;
                }
                throw new lu0((byte) 11);
            case 1:
                kw4 kw4VarH = h();
                if (kw4VarH.c()) {
                    return kw4VarH;
                }
                throw new lu0((byte) 11);
            case 2:
                ex4 ex4VarK = k();
                if (ex4VarK.c()) {
                    return ex4VarK;
                }
                throw new lu0((byte) 11);
            default:
                mw4 mw4VarI = i();
                if (mw4VarI.c()) {
                    return mw4VarI;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    /* JADX WARN: Code duplicated, block: B:41:0x005c  */
    /* JADX WARN: Code duplicated, block: B:54:0x007a  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        ov4 ov4Var = null;
        kw4 kw4Var = null;
        ex4 ex4Var = null;
        mw4 mw4Var = null;
        switch (this.l) {
            case 0:
                try {
                    try {
                        ov4.p.getClass();
                        l(new ov4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e) {
                        ov4 ov4Var2 = (ov4) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            ov4Var = ov4Var2;
                            if (ov4Var != null) {
                                l(ov4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (ov4Var != null) {
                        l(ov4Var);
                    }
                    throw th;
                }
            case 1:
                try {
                    try {
                        kw4.p.getClass();
                        n(new kw4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e2) {
                        kw4 kw4Var2 = (kw4) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            kw4Var = kw4Var2;
                            if (kw4Var != null) {
                                n(kw4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (kw4Var != null) {
                        n(kw4Var);
                    }
                    throw th;
                }
            case 2:
                try {
                    try {
                        ex4.p.getClass();
                        p(new ex4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e3) {
                        ex4 ex4Var2 = (ex4) e3.k;
                        try {
                            throw e3;
                        } catch (Throwable th5) {
                            th = th5;
                            ex4Var = ex4Var2;
                            if (ex4Var != null) {
                                p(ex4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (ex4Var != null) {
                        p(ex4Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        mw4.p.getClass();
                        o(new mw4(yr0Var));
                        return this;
                    } catch (zp2 e4) {
                        mw4 mw4Var2 = (mw4) e4.k;
                        try {
                            throw e4;
                        } catch (Throwable th7) {
                            th = th7;
                            mw4Var = mw4Var2;
                            if (mw4Var != null) {
                                o(mw4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    if (mw4Var != null) {
                        o(mw4Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.l) {
            case 0:
                l((ov4) qa2Var);
                break;
            case 1:
                n((kw4) qa2Var);
                break;
            case 2:
                p((ex4) qa2Var);
                break;
            default:
                o((mw4) qa2Var);
                break;
        }
        return this;
    }

    public ov4 g() {
        ov4 ov4Var = new ov4(this);
        if ((this.m & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
            this.m &= -2;
        }
        ov4Var.l = this.n;
        return ov4Var;
    }

    public kw4 h() {
        kw4 kw4Var = new kw4(this);
        if ((this.m & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
            this.m &= -2;
        }
        kw4Var.l = this.n;
        return kw4Var;
    }

    public mw4 i() {
        mw4 mw4Var = new mw4(this);
        if ((this.m & 1) == 1) {
            this.n = ((cc3) this.n).T();
            this.m &= -2;
        }
        mw4Var.l = (cc3) this.n;
        return mw4Var;
    }

    public ex4 k() {
        ex4 ex4Var = new ex4(this);
        if ((this.m & 1) == 1) {
            this.n = Collections.unmodifiableList(this.n);
            this.m &= -2;
        }
        ex4Var.l = this.n;
        return ex4Var;
    }

    public void l(ov4 ov4Var) {
        if (ov4Var == ov4.o) {
            return;
        }
        if (!ov4Var.l.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = ov4Var.l;
                this.m &= -2;
            } else {
                if ((this.m & 1) != 1) {
                    this.n = new ArrayList(this.n);
                    this.m |= 1;
                }
                this.n.addAll(ov4Var.l);
            }
        }
        this.k = this.k.b(ov4Var.k);
    }

    public void n(kw4 kw4Var) {
        if (kw4Var == kw4.o) {
            return;
        }
        if (!kw4Var.l.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = kw4Var.l;
                this.m &= -2;
            } else {
                if ((this.m & 1) != 1) {
                    this.n = new ArrayList(this.n);
                    this.m |= 1;
                }
                this.n.addAll(kw4Var.l);
            }
        }
        this.k = this.k.b(kw4Var.k);
    }

    public void o(mw4 mw4Var) {
        if (mw4Var == mw4.o) {
            return;
        }
        if (!mw4Var.l.isEmpty()) {
            if (((cc3) this.n).isEmpty()) {
                this.n = mw4Var.l;
                this.m &= -2;
            } else {
                if ((this.m & 1) != 1) {
                    this.n = new bc3((cc3) this.n);
                    this.m |= 1;
                }
                ((cc3) this.n).addAll(mw4Var.l);
            }
        }
        this.k = this.k.b(mw4Var.k);
    }

    public void p(ex4 ex4Var) {
        if (ex4Var == ex4.o) {
            return;
        }
        if (!ex4Var.l.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = ex4Var.l;
                this.m &= -2;
            } else {
                if ((this.m & 1) != 1) {
                    this.n = new ArrayList(this.n);
                    this.m |= 1;
                }
                this.n.addAll(ex4Var.l);
            }
        }
        this.k = this.k.b(ex4Var.k);
    }
}
