package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kv0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ kv0(xu5 xu5Var, lq3 lq3Var, int i) {
        this.k = (byte) 5;
        mv0 mv0Var = cw0.a;
        this.m = xu5Var;
        this.n = lq3Var;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((mv0) obj4).e(obj3, (z92) obj, hw2.z(i) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                b91.g((rx4[]) obj4, (o82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                b91.f((rx4) obj4, (o82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 3:
                y93 y93Var = (y93) obj4;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    y93Var.e(i, obj3, z92Var, 0);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((ab3) obj4).e(i, obj3, (z92) obj, hw2.z(1));
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                mv0 mv0Var = cw0.a;
                ((Integer) obj2).getClass();
                et2.d((xu5) obj4, (lq3) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((pg6) obj4).a(obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ kv0(int i, y93 y93Var, Object obj) {
        this.k = (byte) 3;
        this.m = y93Var;
        this.l = i;
        this.n = obj;
    }

    public /* synthetic */ kv0(ab3 ab3Var, int i, Object obj, int i2) {
        this.k = (byte) 4;
        this.m = ab3Var;
        this.l = i;
        this.n = obj;
    }

    public /* synthetic */ kv0(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = i;
    }
}
