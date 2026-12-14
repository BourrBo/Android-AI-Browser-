package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class py4 extends LinkedHashMap {
    public final /* synthetic */ qy4 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py4(qy4 qy4Var) {
        super(1000, 0.75f, true);
        this.k = qy4Var;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        int size = size();
        qy4 qy4Var = this.k;
        boolean z = size > qy4Var.m;
        if (z) {
            qy4Var.n = (byte[]) entry.getValue();
        }
        return z;
    }
}
