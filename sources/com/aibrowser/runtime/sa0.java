package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sa0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ sa0(Context context, String str, String str2, r46 r46Var, z72 z72Var, int i) {
        this.k = (byte) 2;
        this.m = context;
        this.n = str;
        this.o = str2;
        this.q = r46Var;
        this.p = z72Var;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        int i = this.l;
        Object obj3 = this.q;
        Object obj4 = this.p;
        Object obj5 = this.o;
        Object obj6 = this.n;
        nm6 nm6Var = nm6.a;
        Object obj7 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uc0.p((m46) obj7, (q90) obj6, (oa0) obj5, (z72) obj4, (y5) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.C((uk) obj7, (wc0) obj6, (cp) obj5, (r46) obj4, (ms1) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                uc0.A((Context) obj7, (String) obj6, (String) obj5, (r46) obj3, (z72) obj4, (z92) obj, hw2.z(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i) | 1;
                ((mv0) obj7).n(this.n, this.o, this.p, this.q, (z92) obj, iZ);
                break;
            case 4:
                ((Integer) obj2).intValue();
                xm7.d((tb3) obj7, (z72) obj4, (k82) obj6, (k82) obj5, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(521);
                bt7.v((ki5) obj7, (lf5) obj6, (tb3) obj5, (g53) obj4, this.l, (lq3) obj3, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ sa0(tb3 tb3Var, z72 z72Var, k82 k82Var, k82 k82Var2, z72 z72Var2, int i) {
        this.k = (byte) 4;
        this.m = tb3Var;
        this.p = z72Var;
        this.n = k82Var;
        this.o = k82Var2;
        this.q = z72Var2;
        this.l = i;
    }

    public /* synthetic */ sa0(ki5 ki5Var, lf5 lf5Var, tb3 tb3Var, g53 g53Var, int i, lq3 lq3Var, int i2) {
        this.k = (byte) 5;
        this.m = ki5Var;
        this.n = lf5Var;
        this.o = tb3Var;
        this.p = g53Var;
        this.l = i;
        this.q = lq3Var;
    }

    public /* synthetic */ sa0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.q = obj5;
        this.l = i;
    }
}
