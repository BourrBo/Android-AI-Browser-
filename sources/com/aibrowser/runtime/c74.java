package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c74 {
    public static final c74 k;
    public static final c74 l;
    public static final /* synthetic */ c74[] m;

    static {
        c74 c74Var = new c74("Vertical", 0);
        k = c74Var;
        c74 c74Var2 = new c74("Horizontal", 1);
        l = c74Var2;
        m = new c74[]{c74Var, c74Var2};
    }

    public static c74 valueOf(String str) {
        return (c74) Enum.valueOf(c74.class, str);
    }

    public static c74[] values() {
        return (c74[]) m.clone();
    }
}
