package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui4 implements CharSequence {
    public CharSequence k;
    public u92 l;
    public int m;
    public int n;

    public final void a(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            ul2.a("start=" + i + " > end=" + i2);
        }
        if (i3 > i4) {
            ul2.a("textStart=" + i3 + " > textEnd=" + i4);
        }
        if (i < 0) {
            ul2.a("start must be non-negative, but was " + i);
        }
        if (i3 < 0) {
            ul2.a("textStart must be non-negative, but was " + i3);
        }
        u92 u92Var = this.l;
        int i5 = i4 - i3;
        if (u92Var == null) {
            int iMax = Math.max(255, i5 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(this.k.length() - i2, 64);
            int i6 = i - iMin;
            c88.d(this.k, cArr, 0, i6, i);
            int i7 = iMax - iMin2;
            int i8 = iMin2 + i2;
            c88.d(this.k, cArr, i7, i2, i8);
            c88.d(charSequence, cArr, iMin, i3, i4);
            u92 u92Var2 = new u92((byte) 1);
            u92Var2.b = iMax;
            u92Var2.c = cArr;
            u92Var2.d = iMin + i5;
            u92Var2.e = i7;
            this.l = u92Var2;
            this.m = i6;
            this.n = i8;
            return;
        }
        int i9 = this.m;
        int i10 = i - i9;
        int i11 = i2 - i9;
        if (i10 < 0 || i11 > u92Var.b - u92Var.b()) {
            this.k = toString();
            this.l = null;
            this.m = -1;
            this.n = -1;
            a(i, i2, charSequence, i3, i4);
            return;
        }
        int i12 = i5 - (i11 - i10);
        if (i12 > u92Var.b()) {
            int iB = i12 - u92Var.b();
            int i13 = u92Var.b;
            do {
                i13 *= 2;
            } while (i13 - u92Var.b < iB);
            char[] cArr2 = new char[i13];
            ix.w0((char[]) u92Var.c, cArr2, 0, 0, u92Var.d);
            int i14 = u92Var.b;
            int i15 = u92Var.e;
            int i16 = i14 - i15;
            int i17 = i13 - i16;
            ix.w0((char[]) u92Var.c, cArr2, i17, i15, i16 + i15);
            u92Var.c = cArr2;
            u92Var.b = i13;
            u92Var.e = i17;
        }
        int i18 = u92Var.d;
        if (i10 < i18 && i11 <= i18) {
            int i19 = i18 - i11;
            char[] cArr3 = (char[]) u92Var.c;
            ix.w0(cArr3, cArr3, u92Var.e - i19, i11, i18);
            u92Var.d = i10;
            u92Var.e -= i19;
        } else if (i10 >= i18 || i11 < i18) {
            int iB2 = u92Var.b() + i10;
            int iB3 = u92Var.b() + i11;
            int i20 = u92Var.e;
            char[] cArr4 = (char[]) u92Var.c;
            ix.w0(cArr4, cArr4, u92Var.d, i20, iB2);
            i10 = u92Var.d + (iB2 - i20);
            u92Var.d = i10;
            u92Var.e = iB3;
        } else {
            u92Var.e = u92Var.b() + i11;
            u92Var.d = i10;
        }
        c88.d(charSequence, (char[]) u92Var.c, i10, i3, i4);
        u92Var.d += i5;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        u92 u92Var = this.l;
        if (u92Var == null) {
            return this.k.charAt(i);
        }
        if (i < this.m) {
            return this.k.charAt(i);
        }
        int iB = u92Var.b - u92Var.b();
        int i2 = this.m;
        if (i >= iB + i2) {
            return this.k.charAt(i - ((iB - this.n) + i2));
        }
        int i3 = i - i2;
        int i4 = u92Var.d;
        char[] cArr = (char[]) u92Var.c;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + u92Var.e];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        u92 u92Var = this.l;
        CharSequence charSequence = this.k;
        if (u92Var == null) {
            return charSequence.length();
        }
        return (u92Var.b - u92Var.b()) + (charSequence.length() - (this.n - this.m));
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return toString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        u92 u92Var = this.l;
        if (u92Var == null) {
            return this.k.toString();
        }
        StringBuilder sb = new StringBuilder((this.k.length() + ((u92Var.b - u92Var.b()) + this.m)) - this.n);
        sb.append(this.k, 0, this.m);
        sb.append((char[]) u92Var.c, 0, u92Var.d);
        char[] cArr = (char[]) u92Var.c;
        int i = u92Var.e;
        sb.append(cArr, i, u92Var.b - i);
        CharSequence charSequence = this.k;
        sb.append(charSequence, this.n, charSequence.length());
        return sb.toString();
    }
}
