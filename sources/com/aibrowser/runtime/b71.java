package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b71 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ v12 l;
    public final /* synthetic */ g71 m;

    public /* synthetic */ b71(v12 v12Var, g71 g71Var, byte b) {
        this.k = b;
        this.l = v12Var;
        this.m = g71Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        y61 y61Var;
        c71 c71Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g71 g71Var = this.m;
        v12 v12Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof y61) {
                    y61Var = (y61) g11Var;
                    int i = y61Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        y61Var.l = i - Integer.MIN_VALUE;
                    } else {
                        y61Var = new y61(this, g11Var);
                    }
                } else {
                    y61Var = new y61(this, g11Var);
                }
                Object obj = y61Var.k;
                int i2 = y61Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    a71 a71Var = new a71(f12Var, g71Var, (byte) 0);
                    y61Var.l = 1;
                    return v12Var.f0(a71Var, y61Var) == e31Var ? e31Var : nm6Var;
                }
                if (i2 == 1) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (g11Var instanceof c71) {
                    c71Var = (c71) g11Var;
                    int i3 = c71Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c71Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        c71Var = new c71(this, g11Var);
                    }
                } else {
                    c71Var = new c71(this, g11Var);
                }
                Object obj2 = c71Var.k;
                int i4 = c71Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    a71 a71Var2 = new a71(f12Var, g71Var, (byte) 1);
                    c71Var.l = 1;
                    return v12Var.f0(a71Var2, c71Var) == e31Var ? e31Var : nm6Var;
                }
                if (i4 == 1) {
                    et2.M(obj2);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
