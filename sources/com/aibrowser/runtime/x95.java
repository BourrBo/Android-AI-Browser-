package com.aibrowser.runtime;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x95 extends wf0 {
    public static final int[] r;
    public final int l;
    public final wf0 m;
    public final wf0 n;
    public final int o;
    public final int p;
    public int q = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 1;
        while (i > 0) {
            arrayList.add(Integer.valueOf(i));
            int i3 = i2 + i;
            i2 = i;
            i = i3;
        }
        arrayList.add(Integer.MAX_VALUE);
        r = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = r;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public x95(wf0 wf0Var, wf0 wf0Var2) {
        this.m = wf0Var;
        this.n = wf0Var2;
        int size = wf0Var.size();
        this.o = size;
        this.l = wf0Var2.size() + size;
        this.p = Math.max(wf0Var.f(), wf0Var2.f()) + 1;
    }

    @Override // com.aibrowser.runtime.wf0
    public final void e(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        wf0 wf0Var = this.m;
        int i5 = this.o;
        if (i4 <= i5) {
            wf0Var.e(i, i2, i3, bArr);
            return;
        }
        wf0 wf0Var2 = this.n;
        if (i >= i5) {
            wf0Var2.e(i - i5, i2, i3, bArr);
            return;
        }
        int i6 = i5 - i;
        wf0Var.e(i, i2, i6, bArr);
        wf0Var2.e(0, i2 + i6, i3 - i6, bArr);
    }

    public final boolean equals(Object obj) {
        int iL;
        if (obj == this) {
            return true;
        }
        if (obj instanceof wf0) {
            wf0 wf0Var = (wf0) obj;
            int size = wf0Var.size();
            int i = this.l;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                if (this.q == 0 || (iL = wf0Var.l()) == 0 || this.q == iL) {
                    wa4 wa4Var = new wa4(this);
                    eg3 eg3VarB = wa4Var.b();
                    wa4 wa4Var2 = new wa4(wf0Var);
                    eg3 eg3VarB2 = wa4Var2.b();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int length = eg3VarB.l.length - i2;
                        int length2 = eg3VarB2.l.length - i3;
                        int iMin = Math.min(length, length2);
                        if (!(i2 == 0 ? eg3VarB.q(eg3VarB2, i3, iMin) : eg3VarB2.q(eg3VarB, i2, iMin))) {
                            break;
                        }
                        i4 += iMin;
                        if (i4 >= i) {
                            if (i4 == i) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            eg3VarB = wa4Var.b();
                            i2 = 0;
                        } else {
                            i2 += iMin;
                        }
                        if (iMin == length2) {
                            eg3VarB2 = wa4Var2.b();
                            i3 = 0;
                        } else {
                            i3 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.wf0
    public final int f() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.wf0
    public final boolean g() {
        return this.l >= r[this.p];
    }

    @Override // com.aibrowser.runtime.wf0
    public final boolean h() {
        int iK = this.m.k(0, 0, this.o);
        wf0 wf0Var = this.n;
        return wf0Var.k(iK, 0, wf0Var.size()) == 0;
    }

    public final int hashCode() {
        int iJ = this.q;
        if (iJ == 0) {
            int i = this.l;
            iJ = j(i, 0, i);
            if (iJ == 0) {
                iJ = 1;
            }
            this.q = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new w95(this);
    }

    @Override // com.aibrowser.runtime.wf0
    public final int j(int i, int i2, int i3) {
        int i4 = i2 + i3;
        wf0 wf0Var = this.m;
        int i5 = this.o;
        if (i4 <= i5) {
            return wf0Var.j(i, i2, i3);
        }
        wf0 wf0Var2 = this.n;
        if (i2 >= i5) {
            return wf0Var2.j(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return wf0Var2.j(wf0Var.j(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.aibrowser.runtime.wf0
    public final int k(int i, int i2, int i3) {
        int i4 = i2 + i3;
        wf0 wf0Var = this.m;
        int i5 = this.o;
        if (i4 <= i5) {
            return wf0Var.k(i, i2, i3);
        }
        wf0 wf0Var2 = this.n;
        if (i2 >= i5) {
            return wf0Var2.k(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return wf0Var2.k(wf0Var.k(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.aibrowser.runtime.wf0
    public final int l() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.wf0
    public final void p(OutputStream outputStream, int i, int i2) {
        int i3 = i + i2;
        wf0 wf0Var = this.m;
        int i4 = this.o;
        if (i3 <= i4) {
            wf0Var.p(outputStream, i, i2);
            return;
        }
        wf0 wf0Var2 = this.n;
        if (i >= i4) {
            wf0Var2.p(outputStream, i - i4, i2);
            return;
        }
        int i5 = i4 - i;
        wf0Var.p(outputStream, i, i5);
        wf0Var2.p(outputStream, 0, i2 - i5);
    }

    @Override // com.aibrowser.runtime.wf0
    public final int size() {
        return this.l;
    }
}
