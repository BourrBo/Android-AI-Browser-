package com.aibrowser.runtime;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zj implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bs6 l;

    public /* synthetic */ zj(bs6 bs6Var, byte b) {
        this.k = b;
        this.l = bs6Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bs6 bs6Var = this.l;
        switch (b) {
            case 0:
                dk.o(bs6Var);
                return nm6Var;
            case 1:
                bs6Var.J.D();
                return nm6Var;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                bs6Var.L.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                bs6.p(bs6Var);
                return nm6Var;
            case 4:
                bs6Var.P.A(bs6Var.L);
                return nm6Var;
            default:
                bs6Var.O.A(bs6Var.L);
                return nm6Var;
        }
    }
}
