package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pg0 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;

    public pg0(int i, int i2) {
        this.a = (byte) 1;
        this.b = i;
        this.c = i2;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(pg0.class.getName());
                sb.append("[code=");
                sb.append(this.b);
                sb.append(", sid=");
                return gt2.k(sb, this.c, "]");
            default:
                return super.toString();
        }
    }
}
