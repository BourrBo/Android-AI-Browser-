package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class aj3 implements Cloneable {
    public /* synthetic */ boolean k;
    public /* synthetic */ long[] l;
    public /* synthetic */ Object[] m;
    public /* synthetic */ int n;

    public aj3(int i) {
        if (i == 0) {
            this.l = rl3.c;
            this.m = rl3.d;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.l = new long[i5];
        this.m = new Object[i5];
    }

    public final void a() {
        int i = this.n;
        Object[] objArr = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.n = 0;
        this.k = false;
    }

    public final Object c(long j) {
        Object obj;
        int iS = rl3.s(this.l, this.n, j);
        if (iS < 0 || (obj = this.m[iS]) == y75.H) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        aj3 aj3Var = (aj3) objClone;
        aj3Var.l = (long[]) this.l.clone();
        aj3Var.m = (Object[]) this.m.clone();
        return aj3Var;
    }

    public final long d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.n)) {
            yn7.e("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.k) {
            long[] jArr = this.l;
            Object[] objArr = this.m;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != y75.H) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.k = false;
            this.n = i3;
        }
        return this.l[i];
    }

    public final void e(long j, Object obj) {
        Object obj2 = y75.H;
        int iS = rl3.s(this.l, this.n, j);
        if (iS >= 0) {
            this.m[iS] = obj;
            return;
        }
        int i = ~iS;
        int i2 = this.n;
        if (i < i2) {
            Object[] objArr = this.m;
            if (objArr[i] == obj2) {
                this.l[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.k) {
            long[] jArr = this.l;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.m;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.k = false;
                this.n = i3;
                i = ~rl3.s(this.l, i3, j);
            }
        }
        int i5 = this.n;
        if (i5 >= this.l.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.l = Arrays.copyOf(this.l, i9);
            this.m = Arrays.copyOf(this.m, i9);
        }
        int i10 = this.n;
        if (i10 - i != 0) {
            long[] jArr2 = this.l;
            int i11 = i + 1;
            ix.x0(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.m;
            ix.y0(objArr3, objArr3, i11, i, this.n);
        }
        this.l[i] = j;
        this.m[i] = obj;
        this.n++;
    }

    public final void f(long j) {
        int iS = rl3.s(this.l, this.n, j);
        if (iS >= 0) {
            Object[] objArr = this.m;
            Object obj = objArr[iS];
            Object obj2 = y75.H;
            if (obj != obj2) {
                objArr[iS] = obj2;
                this.k = true;
            }
        }
    }

    public final int g() {
        if (this.k) {
            int i = this.n;
            long[] jArr = this.l;
            Object[] objArr = this.m;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != y75.H) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.k = false;
            this.n = i2;
        }
        return this.n;
    }

    public final Object h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.n)) {
            yn7.e("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.k) {
            long[] jArr = this.l;
            Object[] objArr = this.m;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != y75.H) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.k = false;
            this.n = i3;
        }
        return this.m[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ aj3() {
        this(10);
    }
}
