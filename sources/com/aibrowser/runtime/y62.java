package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y62 implements x62 {
    public final int a;
    public final /* synthetic */ a72 b;

    public y62(a72 a72Var, int i) {
        this.b = a72Var;
        this.a = i;
    }

    @Override // com.aibrowser.runtime.x62
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        a72 a72Var = this.b;
        l62 l62Var = a72Var.z;
        int i = this.a;
        if (l62Var == null || i >= 0 || !l62Var.k().R(-1, 0)) {
            return a72Var.S(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
