package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class vv {
    public static final uv Companion;
    public static final b73 k;
    public static final vv l;
    public static final /* synthetic */ vv[] m;
    public static final /* synthetic */ wt1 n;

    static {
        vv vvVar = new vv("SYSTEM", 0);
        l = vvVar;
        vv[] vvVarArr = {vvVar, new vv("LIGHT", 1), new vv("DARK", 2)};
        m = vvVarArr;
        n = new wt1(vvVarArr);
        Companion = new uv();
        k = hw2.t(fc3.k, new i5((byte) 10));
    }

    public static vv valueOf(String str) {
        return (vv) Enum.valueOf(vv.class, str);
    }

    public static vv[] values() {
        return (vv[]) m.clone();
    }
}
