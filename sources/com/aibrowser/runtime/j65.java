package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j65 {
    public static final /* synthetic */ j65[] k;
    public static final /* synthetic */ wt1 l;

    /* JADX INFO: Fake field, exist only in values array */
    j65 EF5;

    static {
        j65[] j65VarArr = {new j65("UNSPECIFIED", 0), new j65("MUST_USE", 1), new j65("EXPLICITLY_IGNORABLE", 2)};
        k = j65VarArr;
        l = new wt1(j65VarArr);
    }

    public static j65 valueOf(String str) {
        return (j65) Enum.valueOf(j65.class, str);
    }

    public static j65[] values() {
        return (j65[]) k.clone();
    }
}
