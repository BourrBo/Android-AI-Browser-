package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ f12 l;

    public /* synthetic */ z51(f12 f12Var, byte b) {
        this.k = b;
        this.l = f12Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) throws Throwable {
        y51 y51Var;
        x61 x61Var;
        ds1 ds1Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        f12 f12Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof y51) {
                    y51Var = (y51) g11Var;
                    int i = y51Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        y51Var.l = i - Integer.MIN_VALUE;
                    } else {
                        y51Var = new y51(this, g11Var);
                    }
                } else {
                    y51Var = new y51(this, g11Var);
                }
                Object obj2 = y51Var.k;
                int i2 = y51Var.l;
                if (i2 == 0) {
                    et2.M(obj2);
                    sy5 sy5Var = (sy5) obj;
                    if (sy5Var instanceof az4) {
                        throw ((az4) sy5Var).b;
                    }
                    if (sy5Var instanceof e51) {
                        Object obj3 = ((e51) sy5Var).b;
                        y51Var.l = 1;
                        return f12Var.d(obj3, y51Var) == e31Var ? e31Var : nm6Var;
                    }
                    if ((sy5Var instanceof gz1) || (sy5Var instanceof cm6) || (sy5Var instanceof fz3)) {
                        lw.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        lw.q();
                    }
                } else {
                    if (i2 == 1) {
                        et2.M(obj2);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 1:
                if (g11Var instanceof x61) {
                    x61Var = (x61) g11Var;
                    int i3 = x61Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        x61Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        x61Var = new x61(this, g11Var);
                    }
                } else {
                    x61Var = new x61(this, g11Var);
                }
                Object obj4 = x61Var.k;
                int i4 = x61Var.l;
                if (i4 != 0) {
                    if (i4 == 1) {
                        et2.M(obj4);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj4);
                String str = (String) ((yt3) obj).c(g71.h);
                ob5.l.getClass();
                ob5 ob5VarC = nb5.c(str);
                x61Var.l = 1;
                return f12Var.d(ob5VarC, x61Var) == e31Var ? e31Var : nm6Var;
            default:
                if (g11Var instanceof ds1) {
                    ds1Var = (ds1) g11Var;
                    int i5 = ds1Var.l;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ds1Var.l = i5 - Integer.MIN_VALUE;
                    } else {
                        ds1Var = new ds1(this, g11Var);
                    }
                } else {
                    ds1Var = new ds1(this, g11Var);
                }
                Object obj5 = ds1Var.k;
                int i6 = ds1Var.l;
                if (i6 != 0) {
                    if (i6 == 1) {
                        et2.M(obj5);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj5);
                r91 r91Var = (r91) obj;
                kj5 kj5Var = new kj5(r91Var.a.a, r91Var.b, true);
                ds1Var.l = 1;
                return f12Var.d(kj5Var, ds1Var) == e31Var ? e31Var : nm6Var;
        }
    }
}
