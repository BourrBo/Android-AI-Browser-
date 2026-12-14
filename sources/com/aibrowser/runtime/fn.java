package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn {
    public static final fn k;
    public static final fn l;
    public static final /* synthetic */ fn[] m;

    static {
        fn fnVar = new fn("CALL_BY_NAME", 0);
        k = fnVar;
        fn fnVar2 = new fn("POSITIONAL_CALL", 1);
        l = fnVar2;
        m = new fn[]{fnVar, fnVar2};
    }

    public static fn valueOf(String str) {
        return (fn) Enum.valueOf(fn.class, str);
    }

    public static fn[] values() {
        return (fn[]) m.clone();
    }
}
