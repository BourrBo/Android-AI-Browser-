package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a71 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ f12 l;
    public final /* synthetic */ g71 m;

    public /* synthetic */ a71(f12 f12Var, g71 g71Var, byte b) {
        this.k = b;
        this.l = f12Var;
        this.m = g71Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        z61 z61Var;
        kg5 kg5VarD;
        d71 d71Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g71 g71Var = this.m;
        wz7 wz7Var = kg5.n;
        f12 f12Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof z61) {
                    z61Var = (z61) g11Var;
                    int i = z61Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z61Var.l = i - Integer.MIN_VALUE;
                    } else {
                        z61Var = new z61(this, g11Var);
                    }
                } else {
                    z61Var = new z61(this, g11Var);
                }
                Object obj2 = z61Var.k;
                int i2 = z61Var.l;
                if (i2 != 0) {
                    if (i2 == 1) {
                        et2.M(obj2);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj2);
                String str = (String) ((yt3) obj).c(g71.i);
                if (str != null) {
                    wz7Var.getClass();
                    kg5VarD = wz7.d(str);
                } else {
                    kg5VarD = g71Var.c != null ? kg5.o : kg5.r;
                }
                z61Var.l = 1;
                return f12Var.d(kg5VarD, z61Var) == e31Var ? e31Var : nm6Var;
            default:
                if (g11Var instanceof d71) {
                    d71Var = (d71) g11Var;
                    int i3 = d71Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        d71Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        d71Var = new d71(this, g11Var);
                    }
                } else {
                    d71Var = new d71(this, g11Var);
                }
                Object obj3 = d71Var.k;
                int i4 = d71Var.l;
                if (i4 != 0) {
                    if (i4 == 1) {
                        et2.M(obj3);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj3);
                String str2 = (String) ((yt3) obj).c(g71.j);
                wz7Var.getClass();
                String strH = wz7.h(str2);
                if (strH == null) {
                    strH = g71Var.c;
                }
                d71Var.l = 1;
                return f12Var.d(strH, d71Var) == e31Var ? e31Var : nm6Var;
        }
    }
}
