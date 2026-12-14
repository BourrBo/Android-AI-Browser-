package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tj7 {
    public final Object a;
    public final Object b;
    public final Object c;

    public tj7(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.c);
        StringBuilder sbR = ps4.r("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and ");
        sbR.append(strValueOf3);
        sbR.append("=");
        sbR.append(strValueOf4);
        return new IllegalArgumentException(sbR.toString());
    }
}
