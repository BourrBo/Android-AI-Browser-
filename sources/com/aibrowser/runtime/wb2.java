package com.aibrowser.runtime;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wb2 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public wb2(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        String str = this.c ? "onCurve" : "";
        String str2 = this.d ? "endOfContour" : "";
        StringBuilder sbQ = ps4.q("Point(", this.a, ",", this.b, ",");
        sbQ.append(str);
        sbQ.append(",");
        sbQ.append(str2);
        sbQ.append(")");
        return sbQ.toString();
    }
}
