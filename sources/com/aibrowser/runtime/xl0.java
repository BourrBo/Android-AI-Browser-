package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xl0 {
    public static final List a(gy2 gy2Var) {
        gy2Var.getClass();
        return hn5.Q(new i02(hn5.L(gy2Var, th.w), th.x, kn5.r));
    }

    public static void b(long j, id0 id0Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            lw.n("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((xf0) arrayList4.get(i8)).d() < i7) {
                lw.n("Failed requirement.");
                return;
            }
        }
        xf0 xf0Var = (xf0) arrayList.get(i2);
        xf0 xf0Var2 = (xf0) arrayList4.get(i3 - 1);
        if (i7 == xf0Var.d()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            xf0 xf0Var3 = (xf0) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            xf0Var = xf0Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (xf0Var.i(i7) == xf0Var2.i(i7)) {
            int iMin = Math.min(xf0Var.d(), xf0Var2.d());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && xf0Var.i(i11) == xf0Var2.i(i11); i11++) {
                i10++;
            }
            long j3 = (id0Var.l / 4) + j + 2 + ((long) i10) + 1;
            id0Var.o0(-i10);
            id0Var.o0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                id0Var.o0(xf0Var.i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((xf0) arrayList4.get(i4)).d()) {
                    id0Var.o0(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    lw.r("Check failed.");
                    return;
                }
            }
            id0 id0Var2 = new id0();
            id0Var.o0(((int) ((id0Var2.l / 4) + j3)) * (-1));
            b(j3, id0Var2, i12, arrayList4, i4, i3, arrayList5);
            id0Var.E(id0Var2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((xf0) arrayList4.get(i14 - 1)).i(i7) != ((xf0) arrayList4.get(i14)).i(i7)) {
                i13++;
            }
        }
        long j4 = (id0Var.l / 4) + j + 2 + ((long) (i13 * 2));
        id0Var.o0(i13);
        id0Var.o0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int i16 = ((xf0) arrayList4.get(i15)).i(i7);
            if (i15 == i4 || i16 != ((xf0) arrayList4.get(i15 - 1)).i(i7)) {
                id0Var.o0(i16 & 255);
            }
        }
        id0 id0Var3 = new id0();
        int i17 = i4;
        while (i17 < i3) {
            byte bI = ((xf0) arrayList4.get(i17)).i(i7);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i3) {
                    i19 = i3;
                    break;
                } else if (bI != ((xf0) arrayList4.get(i19)).i(i7)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i7 + 1 == ((xf0) arrayList4.get(i17)).d()) {
                id0Var.o0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
            } else {
                id0Var.o0(((int) ((id0Var3.l / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
                b(j2, id0Var3, i7 + 1, arrayList, i17, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i17 = i6;
            arrayList5 = arrayList3;
        }
        id0Var.E(id0Var3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(z72 z72Var, o82 o82Var, h11 h11Var) {
        pb pbVar;
        if (h11Var instanceof pb) {
            pbVar = (pb) h11Var;
            int i = pbVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                pbVar.l = i - Integer.MIN_VALUE;
            } else {
                pbVar = new pb(h11Var);
            }
        } else {
            pbVar = new pb(h11Var);
        }
        Object obj = pbVar.k;
        int i2 = pbVar.l;
        g11 g11Var = null;
        try {
            if (i2 == 0) {
                et2.M(obj);
                y yVar = new y(z72Var, o82Var, g11Var, (byte) 3);
                pbVar.l = 1;
                Object objE = qp2.E(yVar, pbVar);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
        } catch (mb unused) {
        }
        return nm6.a;
    }
}
