package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w73 {
    public final int a;
    public final v73[] b;
    public final ba1 c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public w73(int i, v73[] v73VarArr, ba1 ba1Var, List list, int i2) {
        this.a = i;
        this.b = v73VarArr;
        this.c = ba1Var;
        this.d = list;
        this.e = i2;
        int iMax = 0;
        for (v73 v73Var : v73VarArr) {
            iMax = Math.max(iMax, v73Var.k);
        }
        this.f = iMax;
        int i3 = iMax + this.e;
        this.g = i3 >= 0 ? i3 : 0;
    }

    public final v73[] a(int i, int i2, int i3) {
        v73[] v73VarArr = this.b;
        int length = v73VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            v73 v73Var = v73VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((bd2) this.d.get(i5)).a;
            v73Var.m(i, ((int[]) this.c.m)[i6], i2, i3, this.a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return v73VarArr;
    }
}
