package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hv5 {
    public static final hv5 k;
    public static final /* synthetic */ hv5[] l;

    static {
        hv5 hv5Var = new hv5("Dismissed", 0);
        k = hv5Var;
        l = new hv5[]{hv5Var, new hv5("ActionPerformed", 1)};
    }

    public static hv5 valueOf(String str) {
        return (hv5) Enum.valueOf(hv5.class, str);
    }

    public static hv5[] values() {
        return (hv5[]) l.clone();
    }
}
