package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vb7 implements Iterator {
    public String k;
    public final CharSequence m;
    public byte l = 2;
    public int n = 0;
    public int o = Integer.MAX_VALUE;

    public vb7(ce5 ce5Var, CharSequence charSequence) {
        this.m = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        byte b = this.l;
        if (b == 4) {
            throw new IllegalStateException();
        }
        int i2 = b - 1;
        String string = null;
        if (b == 0) {
            throw null;
        }
        if (i2 == 0) {
            return true;
        }
        if (i2 != 2) {
            this.l = (byte) 4;
            int i3 = this.n;
            while (true) {
                int length = this.n;
                if (length == -1) {
                    this.l = (byte) 3;
                    break;
                }
                CharSequence charSequence = this.m;
                int length2 = charSequence.length() - 4;
                while (true) {
                    if (length > length2) {
                        length = -1;
                        break;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= 4) {
                            break;
                        }
                        if (charSequence.charAt(i4 + length) != "#vk ".charAt(i4)) {
                            break;
                        }
                        i4++;
                    }
                    length++;
                }
                if (length == -1) {
                    length = charSequence.length();
                    this.n = -1;
                    i = -1;
                } else {
                    i = length + 4;
                    this.n = i;
                }
                if (i != i3) {
                    if (i3 < length) {
                        charSequence.charAt(i3);
                    }
                    if (i3 < length) {
                        charSequence.charAt(length - 1);
                    }
                    int i5 = this.o;
                    if (i5 == 1) {
                        length = charSequence.length();
                        this.n = -1;
                        if (length > i3) {
                            charSequence.charAt(length - 1);
                        }
                    } else {
                        this.o = i5 - 1;
                    }
                    string = charSequence.subSequence(i3, length).toString();
                    break;
                }
                int i6 = i + 1;
                this.n = i6;
                if (i6 > charSequence.length()) {
                    this.n = -1;
                }
            }
            this.k = string;
            if (this.l != 3) {
                this.l = (byte) 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        this.l = (byte) 2;
        String str = this.k;
        this.k = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
