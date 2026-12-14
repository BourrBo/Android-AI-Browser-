package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dr3 {
    public static final /* synthetic */ dr3[] k;
    public static final /* synthetic */ wt1 l;

    /* JADX INFO: Fake field, exist only in values array */
    dr3 EF5;

    static {
        dr3[] dr3VarArr = {new dr3("JANUARY", 0), new dr3("FEBRUARY", 1), new dr3("MARCH", 2), new dr3("APRIL", 3), new dr3("MAY", 4), new dr3("JUNE", 5), new dr3("JULY", 6), new dr3("AUGUST", 7), new dr3("SEPTEMBER", 8), new dr3("OCTOBER", 9), new dr3("NOVEMBER", 10), new dr3("DECEMBER", 11)};
        k = dr3VarArr;
        l = new wt1(dr3VarArr);
    }

    public static dr3 valueOf(String str) {
        return (dr3) Enum.valueOf(dr3.class, str);
    }

    public static dr3[] values() {
        return (dr3[]) k.clone();
    }
}
