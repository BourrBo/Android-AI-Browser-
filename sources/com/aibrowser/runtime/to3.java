package com.aibrowser.runtime;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class to3 {
    public final SparseArray a;
    public rk6 b;

    public to3(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(rk6 rk6Var, int i, int i2) {
        int iA = rk6Var.a(i);
        SparseArray sparseArray = this.a;
        to3 to3Var = (to3) sparseArray.get(iA);
        if (to3Var == null) {
            to3Var = new to3(1);
            sparseArray.put(rk6Var.a(i), to3Var);
        }
        if (i2 > i) {
            to3Var.a(rk6Var, i + 1, i2);
        } else {
            to3Var.b = rk6Var;
        }
    }
}
