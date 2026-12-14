package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class av4 extends ja2 implements jo3 {
    public final /* synthetic */ byte l;
    public int m;
    public int n;
    public Object o;

    public /* synthetic */ av4(byte b) {
        this.l = b;
    }

    public final Object clone() {
        switch (this.l) {
            case 0:
                av4 av4Var = new av4((byte) 0);
                av4Var.o = dv4.z;
                av4Var.i(g());
                return av4Var;
            default:
                av4 av4Var2 = new av4((byte) 1);
                av4Var2.o = wf0.k;
                av4Var2.k(h());
                return av4Var2;
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final d1 d() {
        switch (this.l) {
            case 0:
                ev4 ev4VarG = g();
                if (ev4VarG.c()) {
                    return ev4VarG;
                }
                throw new lu0((byte) 11);
            default:
                kv4 kv4VarH = h();
                if (kv4VarH.c()) {
                    return kv4VarH;
                }
                throw new lu0((byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    @Override // com.aibrowser.runtime.ja2
    public final ja2 e(yr0 yr0Var, nw1 nw1Var) throws Throwable {
        kv4 kv4Var = null;
        ev4 ev4Var = null;
        switch (this.l) {
            case 0:
                try {
                    try {
                        ev4.r.getClass();
                        i(new ev4(yr0Var, nw1Var));
                        return this;
                    } catch (zp2 e) {
                        ev4 ev4Var2 = (ev4) e.k;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            ev4Var = ev4Var2;
                            if (ev4Var != null) {
                                i(ev4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (ev4Var != null) {
                        i(ev4Var);
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        kv4.r.getClass();
                        k(new kv4(yr0Var));
                        return this;
                    } catch (zp2 e2) {
                        kv4 kv4Var2 = (kv4) e2.k;
                        try {
                            throw e2;
                        } catch (Throwable th3) {
                            th = th3;
                            kv4Var = kv4Var2;
                            if (kv4Var != null) {
                                k(kv4Var);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (kv4Var != null) {
                        k(kv4Var);
                    }
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.ja2
    public final /* bridge */ /* synthetic */ ja2 f(qa2 qa2Var) {
        switch (this.l) {
            case 0:
                i((ev4) qa2Var);
                break;
            default:
                k((kv4) qa2Var);
                break;
        }
        return this;
    }

    public ev4 g() {
        ev4 ev4Var = new ev4(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ev4Var.m = this.n;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ev4Var.n = (dv4) this.o;
        ev4Var.l = i2;
        return ev4Var;
    }

    public kv4 h() {
        kv4 kv4Var = new kv4(this);
        int i = this.m;
        int i2 = (i & 1) != 1 ? 0 : 1;
        kv4Var.m = this.n;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        kv4Var.n = (eg3) this.o;
        kv4Var.l = i2;
        return kv4Var;
    }

    public void i(ev4 ev4Var) {
        dv4 dv4Var;
        if (ev4Var == ev4.q) {
            return;
        }
        int i = ev4Var.l;
        if ((i & 1) == 1) {
            int i2 = ev4Var.m;
            this.m = 1 | this.m;
            this.n = i2;
        }
        if ((i & 2) == 2) {
            dv4 dv4Var2 = ev4Var.n;
            if ((this.m & 2) != 2 || (dv4Var = (dv4) this.o) == dv4.z) {
                this.o = dv4Var2;
            } else {
                bv4 bv4VarH = bv4.h();
                bv4VarH.i(dv4Var);
                bv4VarH.i(dv4Var2);
                this.o = bv4VarH.g();
            }
            this.m |= 2;
        }
        this.k = this.k.b(ev4Var.k);
    }

    public void k(kv4 kv4Var) {
        if (kv4Var == kv4.q) {
            return;
        }
        int i = kv4Var.l;
        if ((i & 1) == 1) {
            int i2 = kv4Var.m;
            this.m = 1 | this.m;
            this.n = i2;
        }
        if ((i & 2) == 2) {
            eg3 eg3Var = kv4Var.n;
            eg3Var.getClass();
            this.m = 2 | this.m;
            this.o = eg3Var;
        }
        this.k = this.k.b(kv4Var.k);
    }
}
