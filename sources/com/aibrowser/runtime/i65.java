package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i65 {
    public static final i65 k;
    public static final /* synthetic */ i65[] l;

    static {
        i65 i65Var = new i65("MustUse", 0);
        k = i65Var;
        l = new i65[]{i65Var, new i65("ExplicitlyIgnorable", 1), new i65("Unspecified", 2)};
    }

    public static i65 valueOf(String str) {
        return (i65) Enum.valueOf(i65.class, str);
    }

    public static i65[] values() {
        return (i65[]) l.clone();
    }
}
