package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l45 {
    public static final l45 k;
    public static final /* synthetic */ l45[] l;

    static {
        l45 l45Var = new l45("Restart", 0);
        k = l45Var;
        l = new l45[]{l45Var, new l45("Reverse", 1)};
    }

    public static l45 valueOf(String str) {
        return (l45) Enum.valueOf(l45.class, str);
    }

    public static l45[] values() {
        return (l45[]) l.clone();
    }
}
