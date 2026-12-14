package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ot {
    public static final ot k;
    public static final ot l;
    public static final /* synthetic */ ot[] m;

    static {
        ot otVar = new ot("QUICK_UNLOCK", 0);
        k = otVar;
        ot otVar2 = new ot("LEGACY_UPGRADE", 1);
        l = otVar2;
        m = new ot[]{otVar, otVar2};
    }

    public static ot valueOf(String str) {
        return (ot) Enum.valueOf(ot.class, str);
    }

    public static ot[] values() {
        return (ot[]) m.clone();
    }
}
