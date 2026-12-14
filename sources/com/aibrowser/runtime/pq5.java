package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pq5 {
    public static final pq5 k;
    public static final pq5 l;
    public static final pq5 m;
    public static final /* synthetic */ pq5[] n;

    static {
        pq5 pq5Var = new pq5("START", 0);
        k = pq5Var;
        pq5 pq5Var2 = new pq5("STOP", 1);
        l = pq5Var2;
        pq5 pq5Var3 = new pq5("STOP_AND_RESET_REPLAY_CACHE", 2);
        m = pq5Var3;
        n = new pq5[]{pq5Var, pq5Var2, pq5Var3};
    }

    public static pq5 valueOf(String str) {
        return (pq5) Enum.valueOf(pq5.class, str);
    }

    public static pq5[] values() {
        return (pq5[]) n.clone();
    }
}
