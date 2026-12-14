package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v12 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ e12 l;
    public final /* synthetic */ p82 m;

    public /* synthetic */ v12(e12 e12Var, p82 p82Var, byte b) {
        this.k = b;
        this.l = e12Var;
        this.m = p82Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) throws Throwable {
        u12 u12Var;
        bb5 bb5Var;
        bb5 bb5Var2;
        y12 y12Var;
        f12 f12Var2 = f12Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        p82 p82Var = this.m;
        e12 e12Var = this.l;
        int i = 0;
        Object obj = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof u12) {
                    u12Var = (u12) g11Var;
                    int i2 = u12Var.l;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        u12Var.l = i2 - Integer.MIN_VALUE;
                    } else {
                        u12Var = new u12(this, g11Var);
                    }
                } else {
                    u12Var = new u12(this, g11Var);
                }
                Object obj2 = u12Var.k;
                int i3 = u12Var.l;
                try {
                    try {
                        if (i3 == 0) {
                            et2.M(obj2);
                            u12Var.n = f12Var2;
                            u12Var.p = 0;
                            u12Var.l = 1;
                            if (e12Var.f0(f12Var2, u12Var) != obj) {
                            }
                            return obj;
                        }
                        if (i3 != 1) {
                            if (i3 == 2) {
                                Throwable th = (Throwable) u12Var.o;
                                et2.M(obj2);
                                throw th;
                            }
                            if (i3 != 3) {
                                lw.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            bb5Var2 = (bb5) u12Var.o;
                            try {
                                et2.M(obj2);
                                bb5Var2.releaseIntercepted();
                                return nm6Var;
                            } catch (Throwable th2) {
                                th = th2;
                                bb5Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        i = u12Var.p;
                        f12Var2 = u12Var.n;
                        et2.M(obj2);
                        u12Var.n = null;
                        u12Var.o = bb5Var;
                        u12Var.p = i;
                        u12Var.l = 3;
                        if (p82Var.f(bb5Var, null, u12Var) != obj) {
                            bb5Var2 = bb5Var;
                            bb5Var2.releaseIntercepted();
                            return nm6Var;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bb5Var2 = bb5Var;
                        bb5Var2.releaseIntercepted();
                        throw th;
                    }
                    bb5Var = new bb5(f12Var2, u12Var.getContext());
                } catch (Throwable th4) {
                    kd6 kd6Var = new kd6(th4);
                    u12Var.n = null;
                    u12Var.o = th4;
                    u12Var.p = i;
                    u12Var.l = 2;
                    if (pj6.i0(kd6Var, p82Var, th4, u12Var) != obj) {
                        throw th4;
                    }
                }
                return obj;
            default:
                if (g11Var instanceof y12) {
                    y12Var = (y12) g11Var;
                    int i4 = y12Var.l;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        y12Var.l = i4 - Integer.MIN_VALUE;
                    } else {
                        y12Var = new y12(this, g11Var);
                    }
                } else {
                    y12Var = new y12(this, g11Var);
                }
                Object objN = y12Var.k;
                int i5 = y12Var.l;
                if (i5 == 0) {
                    et2.M(objN);
                    y12Var.n = f12Var2;
                    y12Var.o = 0;
                    y12Var.l = 1;
                    objN = he.n(e12Var, f12Var2, y12Var);
                    if (objN != obj) {
                    }
                    return obj;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        et2.M(objN);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = y12Var.o;
                f12Var2 = y12Var.n;
                et2.M(objN);
                Throwable th5 = (Throwable) objN;
                if (th5 == null) {
                    return nm6Var;
                }
                y12Var.n = null;
                y12Var.o = i;
                y12Var.l = 2;
                if (p82Var.f(f12Var2, th5, y12Var) != obj) {
                    return nm6Var;
                }
                return obj;
        }
    }
}
