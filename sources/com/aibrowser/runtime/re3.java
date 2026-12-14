package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class re3 implements Iterator, az2 {
    public final CharSequence k;
    public byte l;
    public int m;
    public int n;
    public int o;

    public re3(CharSequence charSequence) {
        this.k = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.l;
        if (b != 0) {
            return b == 1;
        }
        if (this.o < 0) {
            this.l = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.k;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.m; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.l = (byte) 1;
                this.o = i;
                this.n = length;
                return true;
            }
        }
        i = -1;
        this.l = (byte) 1;
        this.o = i;
        this.n = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        this.l = (byte) 0;
        int i = this.n;
        int i2 = this.m;
        this.m = this.o + i;
        return this.k.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
