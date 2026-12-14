package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jr {
    public static final jr k;
    public static final jr l;
    public static final jr m;
    public static final jr n;
    public static final /* synthetic */ jr[] o;

    static {
        jr jrVar = new jr("Idle", 0);
        k = jrVar;
        jr jrVar2 = new jr("InProgress", 1);
        l = jrVar2;
        jr jrVar3 = new jr("Accepted", 2);
        m = jrVar3;
        jr jrVar4 = new jr("Failed", 3);
        n = jrVar4;
        o = new jr[]{jrVar, jrVar2, jrVar3, jrVar4};
    }

    public static jr valueOf(String str) {
        return (jr) Enum.valueOf(jr.class, str);
    }

    public static jr[] values() {
        return (jr[]) o.clone();
    }
}
