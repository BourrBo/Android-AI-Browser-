package com.aibrowser.runtime;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk5 extends xf0 {
    public final transient byte[][] o;
    public final transient int[] p;

    public bk5(byte[][] bArr, int[] iArr) {
        super(xf0.n.k);
        this.o = bArr;
        this.p = iArr;
    }

    @Override // com.aibrowser.runtime.xf0
    public final String a() {
        return u().a();
    }

    @Override // com.aibrowser.runtime.xf0
    public final xf0 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.o;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.p;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new xf0(bArrDigest);
    }

    @Override // com.aibrowser.runtime.xf0
    public final int d() {
        return this.p[this.o.length - 1];
    }

    @Override // com.aibrowser.runtime.xf0
    public final String e() {
        return u().e();
    }

    @Override // com.aibrowser.runtime.xf0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xf0) {
            xf0 xf0Var = (xf0) obj;
            if (xf0Var.d() == d() && m(0, xf0Var, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xf0
    public final int f(int i, byte[] bArr) {
        bArr.getClass();
        return u().f(i, bArr);
    }

    @Override // com.aibrowser.runtime.xf0
    public final byte[] h() {
        return r();
    }

    @Override // com.aibrowser.runtime.xf0
    public final int hashCode() {
        int i = this.l;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.o;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.p;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.l = i3;
        return i3;
    }

    @Override // com.aibrowser.runtime.xf0
    public final byte i(int i) {
        byte[][] bArr = this.o;
        int length = bArr.length - 1;
        int[] iArr = this.p;
        hw7.b(iArr[length], i, 1L);
        int iA = ew7.a(this, i);
        return bArr[iA][(i - (iA == 0 ? 0 : iArr[iA - 1])) + iArr[bArr.length + iA]];
    }

    @Override // com.aibrowser.runtime.xf0
    public final int j(int i, byte[] bArr) {
        bArr.getClass();
        return u().j(i, bArr);
    }

    @Override // com.aibrowser.runtime.xf0
    public final boolean l(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= d() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iA = ew7.a(this, i);
            while (i < i4) {
                int[] iArr = this.p;
                int i5 = iA == 0 ? 0 : iArr[iA - 1];
                int i6 = iArr[iA] - i5;
                byte[][] bArr2 = this.o;
                int i7 = iArr[bArr2.length + iA];
                int iMin = Math.min(i4, i6 + i5) - i;
                if (hw7.a((i - i5) + i7, i2, iMin, bArr2[iA], bArr)) {
                    i2 += iMin;
                    i += iMin;
                    iA++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xf0
    public final boolean m(int i, xf0 xf0Var, int i2) {
        xf0Var.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iA = ew7.a(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.p;
                int i5 = iA == 0 ? 0 : iArr[iA - 1];
                int i6 = iArr[iA] - i5;
                byte[][] bArr = this.o;
                int i7 = iArr[bArr.length + iA];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (xf0Var.l(i4, (i - i5) + i7, iMin, bArr[iA])) {
                    i4 += iMin;
                    i += iMin;
                    iA++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xf0
    public final String n(Charset charset) {
        charset.getClass();
        return u().n(charset);
    }

    @Override // com.aibrowser.runtime.xf0
    public final xf0 o(int i, int i2) {
        if (i < 0) {
            lw.e(ps4.i("beginIndex=", i, " < 0"));
            return null;
        }
        if (i2 > d()) {
            StringBuilder sbP = ps4.p("endIndex=", i2, " > length(");
            sbP.append(d());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            lw.e(ps4.g(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return xf0.n;
        }
        int iA = ew7.a(this, i);
        int iA2 = ew7.a(this, i2 - 1);
        byte[][] bArr = this.o;
        byte[][] bArr2 = (byte[][]) ix.C0(bArr, iA, iA2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.p;
        if (iA <= iA2) {
            int i4 = iA;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iA2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iA != 0 ? iArr2[iA - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new bk5(bArr2, iArr);
    }

    @Override // com.aibrowser.runtime.xf0
    public final xf0 q() {
        return u().q();
    }

    @Override // com.aibrowser.runtime.xf0
    public final byte[] r() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.o;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.p;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            ix.u0(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // com.aibrowser.runtime.xf0
    public final void t(id0 id0Var, int i) {
        int iA = ew7.a(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.p;
            int i3 = iA == 0 ? 0 : iArr[iA - 1];
            int i4 = iArr[iA] - i3;
            byte[][] bArr = this.o;
            int i5 = iArr[bArr.length + iA];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            xj5 xj5Var = new xj5(bArr[iA], i6, i6 + iMin, true);
            xj5 xj5Var2 = id0Var.k;
            if (xj5Var2 == null) {
                xj5Var.g = xj5Var;
                xj5Var.f = xj5Var;
                id0Var.k = xj5Var;
            } else {
                xj5 xj5Var3 = xj5Var2.g;
                xj5Var3.getClass();
                xj5Var3.b(xj5Var);
            }
            i2 += iMin;
            iA++;
        }
        id0Var.l += (long) i;
    }

    @Override // com.aibrowser.runtime.xf0
    public final String toString() {
        return u().toString();
    }

    public final xf0 u() {
        return new xf0(r());
    }
}
