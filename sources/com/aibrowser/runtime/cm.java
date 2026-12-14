package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cm implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ cm(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        kj1 kj1Var;
        d22 d22Var;
        byte b = this.k;
        e31 e31Var = e31.k;
        Object obj2 = this.n;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                rg6 rg6Var = (rg6) obj4;
                ((bu4) obj3).setValue(Boolean.valueOf(((Boolean) obj).booleanValue() ? ((Boolean) ((o82) ((ku3) obj2).getValue()).invoke(rg6Var.a.g(), rg6Var.d.getValue())).booleanValue() : false));
                return nm6Var;
            case 1:
                m15 m15Var = (m15) obj4;
                lj1 lj1Var = (lj1) obj3;
                if (g11Var instanceof kj1) {
                    kj1Var = (kj1) g11Var;
                    int i = kj1Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        kj1Var.m = i - Integer.MIN_VALUE;
                    } else {
                        kj1Var = new kj1(this, g11Var);
                    }
                } else {
                    kj1Var = new kj1(this, g11Var);
                }
                Object obj5 = kj1Var.k;
                int i2 = kj1Var.m;
                if (i2 == 0) {
                    et2.M(obj5);
                    Object objA = lj1Var.l.A(obj);
                    Object obj6 = m15Var.k;
                    if (obj6 == b91.e || !((Boolean) lj1Var.m.invoke(obj6, objA)).booleanValue()) {
                        m15Var.k = objA;
                        kj1Var.m = 1;
                        if (((f12) obj2).d(obj, kj1Var) == e31Var) {
                            return e31Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj5);
                }
                return nm6Var;
            default:
                f12 f12Var = (f12) obj4;
                i15 i15Var = (i15) obj3;
                if (g11Var instanceof d22) {
                    d22Var = (d22) g11Var;
                    int i3 = d22Var.n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        d22Var.n = i3 - Integer.MIN_VALUE;
                    } else {
                        d22Var = new d22(this, g11Var);
                    }
                } else {
                    d22Var = new d22(this, g11Var);
                }
                Object objInvoke = d22Var.l;
                int i4 = d22Var.n;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            obj = d22Var.k;
                            et2.M(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                i15Var.k = true;
                                d22Var.k = null;
                                d22Var.n = 3;
                                if (f12Var.d(obj, d22Var) == e31Var) {
                                    return e31Var;
                                }
                            }
                        } else if (i4 != 3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    et2.M(objInvoke);
                } else {
                    et2.M(objInvoke);
                    if (i15Var.k) {
                        d22Var.k = null;
                        d22Var.n = 1;
                        if (f12Var.d(obj, d22Var) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        d22Var.k = obj;
                        d22Var.n = 2;
                        objInvoke = ((o82) obj2).invoke(obj, d22Var);
                        if (objInvoke == e31Var) {
                            return e31Var;
                        }
                        if (!((Boolean) objInvoke).booleanValue()) {
                            i15Var.k = true;
                            d22Var.k = null;
                            d22Var.n = 3;
                            if (f12Var.d(obj, d22Var) == e31Var) {
                                return e31Var;
                            }
                        }
                    }
                }
                return nm6Var;
        }
    }
}
