package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class le6 {
    public final String a;
    public final byte[] b;
    public final int c;

    public le6(char c, int i) {
        this.a = Character.toString(c);
        this.c = i;
    }

    public final int a() {
        return (int) Float.parseFloat(this.a);
    }

    public final String toString() {
        int i = this.c;
        if (i == 13) {
            return gt2.k(new StringBuilder("Token[kind=CHARSTRING, data="), this.b.length, " bytes]");
        }
        StringBuilder sb = new StringBuilder("Token[kind=");
        sb.append(gt2.C(i));
        sb.append(", text=");
        return ps4.n(sb, this.a, "]");
    }

    public le6(int i, String str) {
        this.a = str;
        this.c = i;
    }

    public le6(byte[] bArr) {
        this.b = bArr;
        this.c = 13;
    }
}
