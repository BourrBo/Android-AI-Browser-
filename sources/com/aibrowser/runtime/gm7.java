package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gm7 {
    public static final vs0 a = vs0.v;
    public static final al6 b = al6.o;
    public static final vs0 c = vs0.B;
    public static final dq5 d = dq5.k;
    public static final vs0 e = vs0.r;
    public static final al6 f = al6.n;
    public static final vs0 g = vs0.s;
    public static final al6 h = al6.l;
    public static final vs0 i = vs0.x;

    public static final uf1 a(fx4 fx4Var) {
        switch (fx4Var == null ? -1 : kx4.b[fx4Var.ordinal()]) {
            case 1:
                uf1 uf1Var = vf1.d;
                uf1Var.getClass();
                return uf1Var;
            case 2:
                uf1 uf1Var2 = vf1.a;
                uf1Var2.getClass();
                return uf1Var2;
            case 3:
                uf1 uf1Var3 = vf1.b;
                uf1Var3.getClass();
                return uf1Var3;
            case 4:
                uf1 uf1Var4 = vf1.c;
                uf1Var4.getClass();
                return uf1Var4;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                uf1 uf1Var5 = vf1.e;
                uf1Var5.getClass();
                return uf1Var5;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                uf1 uf1Var6 = vf1.f;
                uf1Var6.getClass();
                return uf1Var6;
            default:
                uf1 uf1Var7 = vf1.a;
                uf1Var7.getClass();
                return uf1Var7;
        }
    }

    public static final int b(aw4 aw4Var) {
        int i2 = aw4Var == null ? -1 : kx4.a[aw4Var.ordinal()];
        if (i2 != 1) {
            int i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    i3 = 4;
                    if (i2 != 4) {
                    }
                }
            }
            return i3;
        }
        return 1;
    }
}
