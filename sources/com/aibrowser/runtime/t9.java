package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t9 {
    public static final t9 k;
    public static final t9 l;
    public static final t9 m;
    public static final /* synthetic */ t9[] n;

    static {
        t9 t9Var = new t9("SYSTEM", 0);
        k = t9Var;
        t9 t9Var2 = new t9("USER", 1);
        l = t9Var2;
        t9 t9Var3 = new t9("ASSISTANT", 2);
        m = t9Var3;
        n = new t9[]{t9Var, t9Var2, t9Var3};
    }

    public static t9 valueOf(String str) {
        return (t9) Enum.valueOf(t9.class, str);
    }

    public static t9[] values() {
        return (t9[]) n.clone();
    }
}
