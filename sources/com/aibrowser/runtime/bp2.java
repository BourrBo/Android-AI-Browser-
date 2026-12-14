package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bp2 {
    public final aj3 a;
    public final gm2 b;
    public boolean c;

    public bp2(aj3 aj3Var, gm2 gm2Var) {
        this.a = aj3Var;
        this.b = gm2Var;
    }

    public final boolean a(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) this.b.k;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (ao2.r(((cp4) obj).a, j)) {
                break;
            }
            i++;
        }
        cp4 cp4Var = (cp4) obj;
        if (cp4Var != null) {
            return cp4Var.h;
        }
        return false;
    }
}
