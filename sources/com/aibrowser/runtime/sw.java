package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sw implements CharSequence {
    public final char[] k;
    public int l;

    public sw(char[] cArr) {
        this.k = cArr;
        this.l = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.k[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.l;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return q06.Q(this.k, i, Math.min(i2, this.l));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.l;
        return q06.Q(this.k, 0, Math.min(i, i));
    }
}
