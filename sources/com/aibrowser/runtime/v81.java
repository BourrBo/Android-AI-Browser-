package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v81 {
    public static final /* synthetic */ v81[] k;
    public static final /* synthetic */ wt1 l;

    /* JADX INFO: Fake field, exist only in values array */
    v81 EF5;

    static {
        v81[] v81VarArr = {new v81("MONDAY", 0), new v81("TUESDAY", 1), new v81("WEDNESDAY", 2), new v81("THURSDAY", 3), new v81("FRIDAY", 4), new v81("SATURDAY", 5), new v81("SUNDAY", 6)};
        k = v81VarArr;
        l = new wt1(v81VarArr);
    }

    public static v81 valueOf(String str) {
        return (v81) Enum.valueOf(v81.class, str);
    }

    public static v81[] values() {
        return (v81[]) k.clone();
    }
}
