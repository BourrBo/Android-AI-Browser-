package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class np2 {
    public static final np2 k;
    public static final np2 l;
    public static final /* synthetic */ np2[] m;

    static {
        np2 np2Var = new np2("Width", 0);
        k = np2Var;
        np2 np2Var2 = new np2("Height", 1);
        l = np2Var2;
        m = new np2[]{np2Var, np2Var2};
    }

    public static np2 valueOf(String str) {
        return (np2) Enum.valueOf(np2.class, str);
    }

    public static np2[] values() {
        return (np2[]) m.clone();
    }
}
