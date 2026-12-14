package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u92 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public int d;
    public int e;

    public u92(char[] cArr, int i, int i2) {
        this.a = (byte) 0;
        this.b = cArr.length;
        this.c = cArr;
        this.d = i;
        this.e = i2;
    }

    public void a(StringBuilder sb) {
        sb.append((char[]) this.c, 0, this.d);
        char[] cArr = (char[]) this.c;
        int i = this.e;
        sb.append(cArr, i, this.b - i);
    }

    public int b() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                i = this.e;
                i2 = this.d;
                break;
            default:
                i = this.e;
                i2 = this.d;
                break;
        }
        return i - i2;
    }

    public char c(int i) {
        int i2 = this.d;
        char[] cArr = (char[]) this.c;
        return i < i2 ? cArr[i] : cArr[(i - i2) + this.e];
    }

    public int d() {
        return this.b - b();
    }

    public void e(int i, String str, int i2) {
        int length = str.length() - (i2 - i);
        if (length > b()) {
            int iB = length - b();
            int i3 = this.b;
            do {
                i3 *= 2;
            } while (i3 - this.b < iB);
            char[] cArr = new char[i3];
            ix.w0((char[]) this.c, cArr, 0, 0, this.d);
            int i4 = this.b;
            int i5 = this.e;
            int i6 = i4 - i5;
            int i7 = i3 - i6;
            ix.w0((char[]) this.c, cArr, i7, i5, i6 + i5);
            this.c = cArr;
            this.b = i3;
            this.e = i7;
        }
        int i8 = this.d;
        if (i < i8 && i2 <= i8) {
            int i9 = i8 - i2;
            char[] cArr2 = (char[]) this.c;
            ix.w0(cArr2, cArr2, this.e - i9, i2, i8);
            this.d = i;
            this.e -= i9;
        } else if (i >= i8 || i2 < i8) {
            int iB2 = b() + i;
            int iB3 = b() + i2;
            int i10 = this.e;
            char[] cArr3 = (char[]) this.c;
            ix.w0(cArr3, cArr3, this.d, i10, iB2);
            int i11 = this.d + (iB2 - i10);
            this.d = i11;
            this.e = iB3;
            i = i11;
        } else {
            this.e = b() + i2;
            this.d = i;
        }
        str.getChars(0, str.length(), (char[]) this.c, i);
        this.d = str.length() + this.d;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
            case 1:
                return "";
            default:
                return String.format("LookupTable[lookupType=%d,lookupFlag=%d,markFilteringSet=%d]", Integer.valueOf(this.b), Integer.valueOf(this.d), Integer.valueOf(this.e));
        }
    }
}
