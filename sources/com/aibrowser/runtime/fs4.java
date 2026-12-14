package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 {
    public static final fs4 k;
    public static final fs4 l;
    public static final /* synthetic */ fs4[] m;

    static {
        fs4 fs4Var = new fs4("VERIFIED", 0);
        k = fs4Var;
        fs4 fs4Var2 = new fs4("FAILED", 1);
        l = fs4Var2;
        m = new fs4[]{fs4Var, fs4Var2};
    }

    public static fs4 valueOf(String str) {
        return (fs4) Enum.valueOf(fs4.class, str);
    }

    public static fs4[] values() {
        return (fs4[]) m.clone();
    }
}
