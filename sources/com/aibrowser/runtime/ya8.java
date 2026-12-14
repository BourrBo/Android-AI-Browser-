package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ya8 {
    public static final void a(ed2 ed2Var, cq6 cq6Var) {
        ArrayList arrayList = cq6Var.t;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            eq6 eq6Var = (eq6) arrayList.get(i);
            if (eq6Var instanceof gq6) {
                rj4 rj4Var = new rj4();
                gq6 gq6Var = (gq6) eq6Var;
                rj4Var.d = gq6Var.l;
                rj4Var.n = true;
                rj4Var.c();
                rj4Var.s.a.setFillType(gq6Var.m == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                rj4Var.c();
                rj4Var.c();
                rj4Var.b = gq6Var.n;
                rj4Var.c();
                rj4Var.c = gq6Var.o;
                rj4Var.c();
                rj4Var.g = gq6Var.p;
                rj4Var.c();
                rj4Var.e = gq6Var.q;
                rj4Var.c();
                rj4Var.f = gq6Var.r;
                rj4Var.o = true;
                rj4Var.c();
                rj4Var.h = gq6Var.s;
                rj4Var.o = true;
                rj4Var.c();
                rj4Var.i = gq6Var.t;
                rj4Var.o = true;
                rj4Var.c();
                rj4Var.j = gq6Var.u;
                rj4Var.o = true;
                rj4Var.c();
                rj4Var.k = gq6Var.v;
                rj4Var.p = true;
                rj4Var.c();
                rj4Var.l = gq6Var.w;
                rj4Var.p = true;
                rj4Var.c();
                rj4Var.m = gq6Var.x;
                rj4Var.p = true;
                rj4Var.c();
                ed2Var.e(i, rj4Var);
            } else if (eq6Var instanceof cq6) {
                ed2 ed2Var2 = new ed2();
                cq6 cq6Var2 = (cq6) eq6Var;
                ed2Var2.k = cq6Var2.k;
                ed2Var2.c();
                ed2Var2.l = cq6Var2.l;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.o = cq6Var2.o;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.p = cq6Var2.p;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.q = cq6Var2.q;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.r = cq6Var2.r;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.m = cq6Var2.m;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.n = cq6Var2.n;
                ed2Var2.s = true;
                ed2Var2.c();
                ed2Var2.f = cq6Var2.s;
                ed2Var2.g = true;
                ed2Var2.c();
                a(ed2Var2, cq6Var2);
                ed2Var.e(i, ed2Var2);
            }
        }
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final fq6 c(hj2 hj2Var, z92 z92Var) {
        wc1 wc1Var = (wc1) z92Var.j(ay0.h);
        boolean zE = z92Var.e((((long) Float.floatToRawIntBits(wc1Var.a())) & 4294967295L) | (((long) Float.floatToRawIntBits(hj2Var.j)) << 32));
        Object objK = z92Var.K();
        if (zE || objK == dx0.a) {
            ed2 ed2Var = new ed2();
            a(ed2Var, hj2Var.f);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(wc1Var.m0(hj2Var.b))) << 32) | (((long) Float.floatToRawIntBits(wc1Var.m0(hj2Var.c))) & 4294967295L);
            float fIntBitsToFloat = hj2Var.d;
            float fIntBitsToFloat2 = hj2Var.e;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
            fq6 fq6Var = new fq6(ed2Var);
            String str = hj2Var.a;
            long j = hj2Var.g;
            g50 g50Var = j != 16 ? new g50(j, hj2Var.h) : null;
            boolean z = hj2Var.i;
            fq6Var.p.setValue(new kt5(jFloatToRawIntBits));
            fq6Var.q.setValue(Boolean.valueOf(z));
            bq6 bq6Var = fq6Var.r;
            bq6Var.g.setValue(g50Var);
            bq6Var.i.setValue(new kt5(jFloatToRawIntBits2));
            bq6Var.c = str;
            z92Var.g0(fq6Var);
            objK = fq6Var;
        }
        return (fq6) objK;
    }
}
