package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dh0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public dh0(int i, int i2, int i3) {
        this.a = i;
        this.b = i + i3;
        this.c = i2;
        this.d = i2 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(dh0.class.getName());
        sb.append("[start value=");
        sb.append(this.a);
        sb.append(", end value=");
        sb.append(this.b);
        sb.append(", start mapped-value=");
        sb.append(this.c);
        sb.append(", end mapped-value=");
        return gt2.k(sb, this.d, "]");
    }
}
