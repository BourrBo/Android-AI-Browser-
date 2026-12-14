package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zp0 {
    public static final zp0 k;
    public static final zp0 l;
    public static final zp0 m;
    public static final /* synthetic */ zp0[] n;

    static {
        zp0 zp0Var = new zp0("NONE", 0);
        k = zp0Var;
        zp0 zp0Var2 = new zp0("ALL_JSON_OBJECTS", 1);
        l = zp0Var2;
        zp0 zp0Var3 = new zp0("POLYMORPHIC", 2);
        m = zp0Var3;
        n = new zp0[]{zp0Var, zp0Var2, zp0Var3};
    }

    public static zp0 valueOf(String str) {
        return (zp0) Enum.valueOf(zp0.class, str);
    }

    public static zp0[] values() {
        return (zp0[]) n.clone();
    }
}
