package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class bt {
    public static final at Companion;
    public static final b73 k;
    public static final bt l;
    public static final bt m;
    public static final bt n;
    public static final /* synthetic */ bt[] o;

    static {
        bt btVar = new bt("DISABLED", 0);
        l = btVar;
        bt btVar2 = new bt("MASTER_PASSWORD", 1);
        m = btVar2;
        bt btVar3 = new bt("LEGACY_PLATFORM_ONLY", 2);
        n = btVar3;
        o = new bt[]{btVar, btVar2, btVar3};
        Companion = new at();
        k = hw2.t(fc3.k, new t6((byte) 12));
    }

    public static bt valueOf(String str) {
        return (bt) Enum.valueOf(bt.class, str);
    }

    public static bt[] values() {
        return (bt[]) o.clone();
    }
}
