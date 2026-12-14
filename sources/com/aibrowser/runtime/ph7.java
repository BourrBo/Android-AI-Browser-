package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ph7 {
    public static final ph7 f = new ph7(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public ph7(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static ph7 b() {
        return new ph7(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iB;
        int iC;
        int iB2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        vf7 vf7Var = (vf7) this.c[i2];
                        int iB3 = wf7.b(i6);
                        int iC2 = vf7Var.c();
                        iD = gt2.d(iC2, iC2, iB3, iD);
                    } else if (i5 == 3) {
                        int iB4 = wf7.b(i4 << 3);
                        iB = iB4 + iB4;
                        iC = ((ph7) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(new sg7());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iB2 = wf7.b(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iB2 = wf7.b(i4 << 3) + 8;
                }
                iD = iB2 + iD;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iB = wf7.b(i7);
                iC = wf7.c(jLongValue);
            }
            iD = iC + iB + iD;
        }
        this.d = iD;
        return iD;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(ln3 ln3Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((wf7) ln3Var.l).q(((Long) obj).longValue(), i4);
                } else if (i3 == 1) {
                    ((wf7) ln3Var.l).i(((Long) obj).longValue(), i4);
                } else if (i3 == 2) {
                    wf7 wf7Var = (wf7) ln3Var.l;
                    wf7Var.p((i4 << 3) | 2);
                    wf7Var.f((vf7) obj);
                } else if (i3 == 3) {
                    ((wf7) ln3Var.l).n(i4, 3);
                    ((ph7) obj).d(ln3Var);
                    ((wf7) ln3Var.l).n(i4, 4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new sg7());
                    }
                    ((wf7) ln3Var.l).g(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ph7)) {
            ph7 ph7Var = (ph7) obj;
            int i = this.a;
            if (i == ph7Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = ph7Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = ph7Var.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
