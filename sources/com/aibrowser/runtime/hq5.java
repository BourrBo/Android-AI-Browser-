package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hq5 {
    public static final zn1 a = new zn1(new ol3((byte) 20), (byte) 1);

    public static final bq5 a(dq5 dq5Var, z92 z92Var) {
        gq5 gq5Var = (gq5) z92Var.j(a);
        switch (dq5Var.ordinal()) {
            case 0:
                return gq5Var.h;
            case 1:
                return gq5Var.e;
            case 2:
                return gq5Var.g;
            case 3:
                return b(gq5Var.e);
            case 4:
                return gq5Var.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return b(gq5Var.a);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ba5.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return gq5Var.d;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                aa5 aa5Var = gq5Var.d;
                wk1 wk1Var = cq5.i;
                return aa5.b(aa5Var, wk1Var, null, null, wk1Var, 6);
            case lo8.a /* 9 */:
                return gq5Var.f;
            case lo8.b /* 10 */:
                aa5 aa5Var2 = gq5Var.d;
                wk1 wk1Var2 = cq5.i;
                return aa5.b(aa5Var2, null, wk1Var2, wk1Var2, null, 9);
            case 11:
                return b(gq5Var.d);
            case lo8.c /* 12 */:
                return gq5Var.c;
            case 13:
                return rl3.L;
            case 14:
                return gq5Var.b;
            default:
                lw.q();
                return null;
        }
    }

    public static aa5 b(aa5 aa5Var) {
        wk1 wk1Var = cq5.i;
        return aa5.b(aa5Var, null, null, wk1Var, wk1Var, 3);
    }
}
