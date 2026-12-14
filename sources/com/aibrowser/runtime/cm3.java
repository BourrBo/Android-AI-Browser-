package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface cm3 extends jp2 {
    bm3 A(int i, int i2, Map map, k82 k82Var, k82 k82Var2);

    default bm3 Z(int i, int i2, Map map, k82 k82Var) {
        return A(i, i2, map, null, k82Var);
    }
}
