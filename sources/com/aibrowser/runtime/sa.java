package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sa implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ sa(z66 z66Var, n66 n66Var, z72 z72Var, int i) {
        this.k = (byte) 10;
        this.o = z66Var;
        this.l = n66Var;
        this.n = z72Var;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        int i = this.m;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        Object obj4 = this.o;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ya.d((z72) obj5, (nh1) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                f78.a((l34) obj5, (bb) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                fn2.a((k82) obj5, (lq3) obj4, (k82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                b91.k((lq3) obj5, (ox4) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                i98.c((ff6) obj5, (ku3) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                uc0.j((ca0) obj5, (fx3) obj4, (lq3) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(1);
                uc0.g((hj2) obj4, this.m, (z72) obj5, (z72) obj3, (z92) obj, iZ);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                uc0.M((zs5) obj5, (uk) obj4, (r46) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).intValue();
                uc0.z((String) obj4, (z72) obj5, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case lo8.a /* 9 */:
                ((Integer) obj2).getClass();
                d11.a((a11) obj5, (lq3) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case lo8.b /* 10 */:
                ((Integer) obj2).intValue();
                qb1.c((z66) obj4, (n66) obj3, (z72) obj5, (z92) obj, hw2.z(i | 1));
                break;
            case 11:
                ((Integer) obj2).intValue();
                om7.c((ww1) obj4, (z72) obj5, (o82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case lo8.c /* 12 */:
                ((Integer) obj2).getClass();
                xf2.b((zf2) obj5, (hf2) obj4, (y5) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                qt7.b((lq3) obj5, (em5) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ sa(z72 z72Var, nh1 nh1Var, mv0 mv0Var, int i) {
        this.k = (byte) 0;
        this.n = z72Var;
        this.o = nh1Var;
        this.l = mv0Var;
        this.m = i;
    }

    public /* synthetic */ sa(hj2 hj2Var, int i, z72 z72Var, z72 z72Var2, int i2) {
        this.k = (byte) 6;
        this.o = hj2Var;
        this.m = i;
        this.n = z72Var;
        this.l = z72Var2;
    }

    public /* synthetic */ sa(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.k = b;
        this.n = obj;
        this.o = obj2;
        this.l = obj3;
        this.m = i;
    }

    public /* synthetic */ sa(ff6 ff6Var, ku3 ku3Var, mv0 mv0Var, int i) {
        this.k = (byte) 4;
        this.n = ff6Var;
        this.o = ku3Var;
        this.l = mv0Var;
        this.m = i;
    }

    public /* synthetic */ sa(Object obj, z72 z72Var, w82 w82Var, int i, byte b) {
        this.k = b;
        this.o = obj;
        this.n = z72Var;
        this.l = w82Var;
        this.m = i;
    }
}
