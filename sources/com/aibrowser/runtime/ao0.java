package com.aibrowser.runtime;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ao0 implements CharacterIterator {
    public final CharSequence k;
    public final int l;
    public int m = 0;

    public ao0(int i, CharSequence charSequence) {
        this.k = charSequence;
        this.l = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.m;
        if (i == this.l) {
            return (char) 65535;
        }
        return this.k.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.m = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.l;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.m;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.l;
        if (i == 0) {
            this.m = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.m = i2;
        return this.k.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.m + 1;
        this.m = i;
        int i2 = this.l;
        if (i < i2) {
            return this.k.charAt(i);
        }
        this.m = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.m;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.m = i2;
        return this.k.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.l || i < 0) {
            lw.n("invalid position");
            return (char) 0;
        }
        this.m = i;
        return current();
    }
}
