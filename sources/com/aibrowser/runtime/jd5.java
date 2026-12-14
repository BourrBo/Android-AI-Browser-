package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jd5 {
    public static final jd5 k;
    public static final jd5 l;
    public static final jd5 m;
    public static final /* synthetic */ jd5[] n;

    static {
        jd5 jd5Var = new jd5("NETWORK_UNMETERED", 0);
        k = jd5Var;
        jd5 jd5Var2 = new jd5("DEVICE_IDLE", 1);
        l = jd5Var2;
        jd5 jd5Var3 = new jd5("DEVICE_CHARGING", 2);
        m = jd5Var3;
        n = new jd5[]{jd5Var, jd5Var2, jd5Var3};
    }

    public static jd5 valueOf(String str) {
        return (jd5) Enum.valueOf(jd5.class, str);
    }

    public static jd5[] values() {
        return (jd5[]) n.clone();
    }
}
