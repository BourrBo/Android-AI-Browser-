package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yq5 {
    public static final yq5 k;
    public static final yq5 l;
    public static final yq5 m;
    public static final /* synthetic */ yq5[] n;

    static {
        yq5 yq5Var = new yq5(sb4.d0, 0);
        k = yq5Var;
        yq5 yq5Var2 = new yq5("Expanded", 1);
        l = yq5Var2;
        yq5 yq5Var3 = new yq5("PartiallyExpanded", 2);
        m = yq5Var3;
        n = new yq5[]{yq5Var, yq5Var2, yq5Var3};
    }

    public static yq5 valueOf(String str) {
        return (yq5) Enum.valueOf(yq5.class, str);
    }

    public static yq5[] values() {
        return (yq5[]) n.clone();
    }
}
