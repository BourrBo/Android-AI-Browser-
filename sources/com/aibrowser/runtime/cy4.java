package com.aibrowser.runtime;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy4 {
    public static final cy4 k;
    public static final /* synthetic */ cy4[] l;

    static {
        cy4 cy4Var = new cy4("DEFAULT", 0);
        k = cy4Var;
        cy4 cy4Var2 = new cy4("UNMETERED_ONLY", 1);
        cy4 cy4Var3 = new cy4("UNMETERED_OR_DAILY", 2);
        cy4 cy4Var4 = new cy4("FAST_IF_RADIO_AWAKE", 3);
        cy4 cy4Var5 = new cy4("NEVER", 4);
        cy4 cy4Var6 = new cy4("UNRECOGNIZED", 5);
        l = new cy4[]{cy4Var, cy4Var2, cy4Var3, cy4Var4, cy4Var5, cy4Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, cy4Var);
        sparseArray.put(1, cy4Var2);
        sparseArray.put(2, cy4Var3);
        sparseArray.put(3, cy4Var4);
        sparseArray.put(4, cy4Var5);
        sparseArray.put(-1, cy4Var6);
    }

    public static cy4 valueOf(String str) {
        return (cy4) Enum.valueOf(cy4.class, str);
    }

    public static cy4[] values() {
        return (cy4[]) l.clone();
    }
}
