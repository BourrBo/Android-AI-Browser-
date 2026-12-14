package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xj5 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public xj5 f;
    public xj5 g;

    public xj5(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final xj5 a() {
        xj5 xj5Var = this.f;
        if (xj5Var == this) {
            xj5Var = null;
        }
        xj5 xj5Var2 = this.g;
        xj5Var2.getClass();
        xj5Var2.f = this.f;
        xj5 xj5Var3 = this.f;
        xj5Var3.getClass();
        xj5Var3.g = this.g;
        this.f = null;
        this.g = null;
        return xj5Var;
    }

    public final void b(xj5 xj5Var) {
        xj5Var.getClass();
        xj5Var.g = this;
        xj5Var.f = this.f;
        xj5 xj5Var2 = this.f;
        xj5Var2.getClass();
        xj5Var2.g = xj5Var;
        this.f = xj5Var;
    }

    public final xj5 c() {
        this.d = true;
        return new xj5(this.a, this.b, this.c, true);
    }

    public final void d(xj5 xj5Var, int i) {
        xj5Var.getClass();
        byte[] bArr = xj5Var.a;
        if (!xj5Var.e) {
            lw.r("only owner can write");
            return;
        }
        int i2 = xj5Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (xj5Var.d) {
                zu3.m();
                return;
            }
            int i4 = xj5Var.b;
            if (i3 - i4 > 8192) {
                zu3.m();
                return;
            }
            ix.u0(0, i4, i2, bArr, bArr);
            i2 = xj5Var.c - xj5Var.b;
            xj5Var.c = i2;
            xj5Var.b = 0;
        }
        int i5 = this.b;
        ix.u0(i2, i5, i5 + i, this.a, bArr);
        xj5Var.c += i;
        this.b += i;
    }

    public xj5() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
