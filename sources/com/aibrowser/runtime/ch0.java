package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ch0 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;

    public ch0(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(ch0.class.getName());
                sb.append("[first=");
                sb.append(this.b);
                sb.append(", fd=");
                return gt2.k(sb, this.c, "]");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ch0() {
    }
}
