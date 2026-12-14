package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class da2 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final et3 e;
    public final o36 f;

    public da2(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            ur4.a("Invalid start index");
        }
        this.d = new ArrayList();
        et3 et3Var = new et3();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            q03 q03Var = (q03) this.a.get(i3);
            int i4 = q03Var.c;
            int i5 = q03Var.d;
            et3Var.h(i4, new fd2(i3, i2, i5));
            i2 += i5;
        }
        this.e = et3Var;
        this.f = new o36(new ca2(this));
    }

    public final boolean a(int i, int i2) {
        fd2 fd2Var;
        int i3;
        int i4;
        et3 et3Var = this.e;
        fd2 fd2Var2 = (fd2) et3Var.b(i);
        if (fd2Var2 == null) {
            return false;
        }
        int i5 = fd2Var2.b;
        int i6 = i2 - fd2Var2.c;
        fd2Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = et3Var.c;
        long[] jArr = et3Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (fd2Var = (fd2) objArr[(i7 << 3) + i9]).b) >= i5 && fd2Var != fd2Var2 && (i4 = i3 + i6) >= 0) {
                        fd2Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
