package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nn0 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ nn0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        mn0 mn0Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                m15 m15Var = (m15) obj4;
                if (g11Var instanceof mn0) {
                    mn0Var = (mn0) g11Var;
                    int i = mn0Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mn0Var.n = i - Integer.MIN_VALUE;
                    } else {
                        mn0Var = new mn0(this, g11Var);
                    }
                } else {
                    mn0Var = new mn0(this, g11Var);
                }
                Object obj6 = mn0Var.l;
                int i2 = mn0Var.n;
                if (i2 == 0) {
                    et2.M(obj6);
                    bt2 bt2Var = (bt2) m15Var.k;
                    if (bt2Var != null) {
                        bt2Var.a(new so0("Child of the scoped flow was cancelled"));
                        mn0Var.k = obj;
                        mn0Var.n = 1;
                        Object objM = bt2Var.m(mn0Var);
                        e31 e31Var = e31.k;
                        if (objM == e31Var) {
                            return e31Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = mn0Var.k;
                    et2.M(obj6);
                }
                m15Var.k = qp2.U((d31) obj3, null, g31.n, new ln0((on0) obj5, (f12) obj2, obj, null), 1);
                return nm6Var;
            default:
                y96 y96Var = (y96) obj5;
                uc3 uc3Var = (uc3) obj4;
                if (((Boolean) obj).booleanValue() && uc3Var.b()) {
                    pj6.s0((hb6) obj3, uc3Var, y96Var.l(), (rj2) obj2, y96Var.b);
                } else {
                    pj6.Y(uc3Var);
                }
                return nm6Var;
        }
    }
}
