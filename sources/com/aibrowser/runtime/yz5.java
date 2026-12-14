package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yz5 implements CharSequence {
    public char[] k;
    public String l;

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.k[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.k.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new String(this.k, i, i2 - i);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.l;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.k);
        this.l = str2;
        return str2;
    }
}
