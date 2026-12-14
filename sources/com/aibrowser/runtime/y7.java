package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y7 {
    public static final y7 k;
    public static final y7 l;
    public static final /* synthetic */ y7[] m;

    static {
        y7 y7Var = new y7("USER", 0);
        k = y7Var;
        y7 y7Var2 = new y7("ASSISTANT", 1);
        l = y7Var2;
        m = new y7[]{y7Var, y7Var2};
    }

    public static y7 valueOf(String str) {
        return (y7) Enum.valueOf(y7.class, str);
    }

    public static y7[] values() {
        return (y7[]) m.clone();
    }
}
