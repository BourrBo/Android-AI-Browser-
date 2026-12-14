package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ca2 implements z72 {
    public final /* synthetic */ da2 k;

    public ca2(da2 da2Var) {
        this.k = da2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aibrowser.runtime.q03, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aibrowser.runtime.tt3] */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.aibrowser.runtime.tt3] */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        ArrayList arrayList = this.k.a;
        du3 du3Var = new du3(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ?? r4 = (q03) arrayList.get(i);
            Object obj = r4.b;
            int i2 = r4.a;
            Object lt2Var = obj != null ? new lt2(Integer.valueOf(i2), r4.b) : Integer.valueOf(i2);
            int iF = du3Var.f(lt2Var);
            boolean z = iF < 0;
            Object obj2 = z ? null : du3Var.c[iF];
            if (obj2 != null) {
                if (obj2 instanceof tt3) {
                    ?? r8 = (tt3) obj2;
                    r8.a(r4);
                    r4 = r8;
                } else {
                    Object[] objArr = v14.a;
                    ?? tt3Var = new tt3(2);
                    tt3Var.a(obj2);
                    tt3Var.a(r4);
                    r4 = tt3Var;
                }
            }
            if (z) {
                int i3 = ~iF;
                du3Var.b[i3] = lt2Var;
                du3Var.c[i3] = r4;
            } else {
                du3Var.c[iF] = r4;
            }
        }
        return new ps3(du3Var);
    }
}
