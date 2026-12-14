package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nd1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ nd1(um4[] um4VarArr, la5 la5Var, int i, int[] iArr) {
        this.k = (byte) 2;
        this.m = um4VarArr;
        this.n = la5Var;
        this.l = i;
        this.o = iArr;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        int i = 0;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        int i2 = this.l;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                bo2 bo2Var = (bo2) obj3;
                pt3 pt3Var = (pt3) obj2;
                if (obj == ((pd1) obj4)) {
                    lw.r("A derived state calculation cannot read itself");
                    return null;
                }
                if (!(obj instanceof bz5)) {
                    return nm6Var;
                }
                int i3 = bo2Var.a - i2;
                int iD = pt3Var.d(obj);
                pt3Var.g(Math.min(i3, iD >= 0 ? pt3Var.c[iD] : Integer.MAX_VALUE), obj);
                return nm6Var;
            case 1:
                lg2 lg2Var = (lg2) obj4;
                cm3 cm3Var = (cm3) obj3;
                um4 um4Var = (um4) obj2;
                tm4 tm4Var = (tm4) obj;
                int i4 = lg2Var.l;
                p96 p96Var = lg2Var.k;
                yf6 yf6Var = lg2Var.m;
                qb6 qb6Var = (qb6) lg2Var.n.a();
                p96Var.a(c74.l, qu2.t(tm4Var, i4, yf6Var, qb6Var != null ? qb6Var.a : null, cm3Var.getLayoutDirection() == p53.l, um4Var.k), i2, um4Var.k);
                tm4.i(tm4Var, um4Var, Math.round(-p96Var.a.g()), 0);
                return nm6Var;
            default:
                um4[] um4VarArr = (um4[]) obj4;
                la5 la5Var = (la5) obj3;
                int[] iArr = (int[]) obj2;
                tm4 tm4Var2 = (tm4) obj;
                int length = um4VarArr.length;
                int i5 = 0;
                while (i < length) {
                    um4 um4Var2 = um4VarArr[i];
                    int i6 = i5 + 1;
                    um4Var2.getClass();
                    Object objJ = um4Var2.J();
                    ja5 ja5Var = objJ instanceof ja5 ? (ja5) objJ : null;
                    p31 p31Var = ja5Var != null ? ja5Var.c : null;
                    tm4.f(tm4Var2, um4Var2, iArr[i5], p31Var != null ? p31Var.a(i2, um4Var2.l, p53.k) : la5Var.b.a(um4Var2.l, i2));
                    i++;
                    i5 = i6;
                }
                return nm6Var;
        }
    }

    public /* synthetic */ nd1(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.l = i;
    }
}
