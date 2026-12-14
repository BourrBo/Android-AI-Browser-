package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b45 {
    public static final b45 k;
    public static final /* synthetic */ b45[] l;

    static {
        b45 b45Var = new b45("LAUNCH_INITIAL_REFRESH", 0);
        k = b45Var;
        l = new b45[]{b45Var, new b45("SKIP_INITIAL_REFRESH", 1)};
    }

    public static b45 valueOf(String str) {
        return (b45) Enum.valueOf(b45.class, str);
    }

    public static b45[] values() {
        return (b45[]) l.clone();
    }
}
