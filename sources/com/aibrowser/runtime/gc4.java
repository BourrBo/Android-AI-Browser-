package com.aibrowser.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gc4 {
    public static final gc4 k;
    public static final /* synthetic */ gc4[] l;

    /* JADX INFO: Fake field, exist only in values array */
    gc4 EF0;

    static {
        ConcurrentHashMap concurrentHashMap = ci0.m;
        gc4 gc4Var = new gc4("ON", 0);
        gc4 gc4Var2 = new gc4("OFF", 1);
        k = gc4Var2;
        l = new gc4[]{gc4Var, gc4Var2};
    }

    public static gc4 valueOf(String str) {
        return (gc4) Enum.valueOf(gc4.class, str);
    }

    public static gc4[] values() {
        return (gc4[]) l.clone();
    }
}
