package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pn {
    public static final pn k;
    public static final pn l;
    public static final pn m;
    public static final pn n;
    public static final pn o;
    public static final pn p;
    public static final pn q;
    public static final /* synthetic */ pn[] r;

    static {
        pn pnVar = new pn("Paragraph", 0);
        k = pnVar;
        pn pnVar2 = new pn(hy5.F, 1);
        l = pnVar2;
        pn pnVar3 = new pn("VerbatimTts", 2);
        m = pnVar3;
        pn pnVar4 = new pn("Url", 3);
        n = pnVar4;
        pn pnVar5 = new pn(hy5.L, 4);
        o = pnVar5;
        pn pnVar6 = new pn("Clickable", 5);
        p = pnVar6;
        pn pnVar7 = new pn("String", 6);
        q = pnVar7;
        r = new pn[]{pnVar, pnVar2, pnVar3, pnVar4, pnVar5, pnVar6, pnVar7};
    }

    public static pn valueOf(String str) {
        return (pn) Enum.valueOf(pn.class, str);
    }

    public static pn[] values() {
        return (pn[]) r.clone();
    }
}
