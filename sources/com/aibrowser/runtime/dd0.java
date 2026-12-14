package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dd0 {
    public static final dd0 k;
    public static final dd0 l;
    public static final /* synthetic */ dd0[] m;

    static {
        dd0 dd0Var = new dd0("STANDARD", 0);
        k = dd0Var;
        dd0 dd0Var2 = new dd0("INCOGNITO", 1);
        l = dd0Var2;
        m = new dd0[]{dd0Var, dd0Var2};
    }

    public static dd0 valueOf(String str) {
        return (dd0) Enum.valueOf(dd0.class, str);
    }

    public static dd0[] values() {
        return (dd0[]) m.clone();
    }
}
