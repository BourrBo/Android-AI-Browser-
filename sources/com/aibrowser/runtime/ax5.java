package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ax5 implements Cloneable {
    public /* synthetic */ boolean k;
    public /* synthetic */ int[] l;
    public /* synthetic */ Object[] m;
    public /* synthetic */ int n;

    public ax5(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.l = new int[i5];
        this.m = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ax5 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ax5 ax5Var = (ax5) objClone;
        ax5Var.l = (int[]) this.l.clone();
        ax5Var.m = (Object[]) this.m.clone();
        return ax5Var;
    }

    public final int c(int i) {
        if (this.k) {
            qp2.M(this);
        }
        if (i >= this.n || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.l[i];
    }

    public final void d(int i, Object obj) {
        int iR = rl3.r(this.n, i, this.l);
        if (iR >= 0) {
            this.m[iR] = obj;
            return;
        }
        int i2 = ~iR;
        int i3 = this.n;
        if (i2 < i3) {
            Object[] objArr = this.m;
            if (objArr[i2] == qp2.g) {
                this.l[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.k && i3 >= this.l.length) {
            qp2.M(this);
            i2 = ~rl3.r(this.n, i, this.l);
        }
        int i4 = this.n;
        if (i4 >= this.l.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.l = Arrays.copyOf(this.l, i8);
            this.m = Arrays.copyOf(this.m, i8);
        }
        int i9 = this.n;
        if (i9 - i2 != 0) {
            int[] iArr = this.l;
            int i10 = i2 + 1;
            ix.v0(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.m;
            ix.y0(objArr2, objArr2, i10, i2, this.n);
        }
        this.l[i2] = i;
        this.m[i2] = obj;
        this.n++;
    }

    public final int e() {
        if (this.k) {
            qp2.M(this);
        }
        return this.n;
    }

    public final Object f(int i) {
        if (this.k) {
            qp2.M(this);
        }
        if (i >= this.n || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.m[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != this) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
