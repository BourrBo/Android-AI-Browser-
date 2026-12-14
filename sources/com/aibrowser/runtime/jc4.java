package com.aibrowser.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jc4 {
    public static final jc4 k;
    public static final jc4 l;
    public static final /* synthetic */ jc4[] m;

    static {
        ConcurrentHashMap concurrentHashMap = ci0.m;
        jc4 jc4Var = new jc4("ON", 0);
        k = jc4Var;
        jc4 jc4Var2 = new jc4("OFF", 1);
        l = jc4Var2;
        m = new jc4[]{jc4Var, jc4Var2, new jc4("UNCHANGED", 2)};
    }

    public static jc4 valueOf(String str) {
        return (jc4) Enum.valueOf(jc4.class, str);
    }

    public static jc4[] values() {
        return (jc4[]) m.clone();
    }
}
