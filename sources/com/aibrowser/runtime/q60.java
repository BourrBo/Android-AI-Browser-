package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q60 {
    public static final q60 a = new q60();
    public static final float b = 640.0f;
    public static final float c = 56.0f;
    public static final float d = 125.0f;

    public final void a(lq3 lq3Var, float f, float f2, bq5 bq5Var, long j, z92 z92Var, final int i) {
        final lq3 lq3Var2;
        final float f3;
        final float f4;
        final bq5 bq5Var2;
        final long j2;
        lq3 lq3Var3;
        float f5;
        float f6;
        long j3;
        bq5 bq5Var3;
        z92Var.X(-1364277227);
        int i2 = i | 9654;
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                aa5 aa5Var = ((gq5) z92Var.j(hq5.a)).e;
                long jE = ws0.e(kt7.c, z92Var);
                lq3Var3 = iq3.k;
                f5 = kt7.e;
                f6 = kt7.d;
                j3 = jE;
                bq5Var3 = aa5Var;
            } else {
                z92Var.Q();
                lq3Var3 = lq3Var;
                f5 = f;
                f6 = f2;
                bq5Var3 = bq5Var;
                j3 = j;
            }
            z92Var.q();
            String strS = ip2.s(R.string.m3c_bottom_sheet_drag_handle_description, z92Var);
            fi6 fi6Var = uq5.a;
            lq3 lq3VarY = ds3.Y(lq3Var3, 0.0f, 22.0f, 1);
            boolean zF = z92Var.f(strS);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new h30(strS, (byte) 4);
                z92Var.g0(objK);
            }
            long j4 = j3;
            q26.a(jm5.a(lq3VarY, false, (k82) objK), bq5Var3, j4, 0L, 0.0f, 0.0f, ds3.e0(-1039573072, new p60(f5, f6), z92Var), z92Var, 12582912, 120);
            bq5Var2 = bq5Var3;
            j2 = j4;
            lq3Var2 = lq3Var3;
            f3 = f5;
            f4 = f6;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            f3 = f;
            f4 = f2;
            bq5Var2 = bq5Var;
            j2 = j;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var2, f3, f4, bq5Var2, j2, i) { // from class: com.aibrowser.runtime.o60
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ float m;
                public final /* synthetic */ float n;
                public final /* synthetic */ bq5 o;
                public final /* synthetic */ long p;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(196609);
                    this.k.a(this.l, this.m, this.n, this.o, this.p, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }
}
