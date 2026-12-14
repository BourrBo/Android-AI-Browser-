package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n64 extends et2 {
    public l64[] b;
    public int c;
    public int[] d;
    public int e;
    public Object[] f;
    public int g;

    public n64() {
        super((byte) 6);
        this.b = new l64[16];
        this.d = new int[16];
        this.f = new Object[16];
    }

    public final void S() {
        this.c = 0;
        this.e = 0;
        Arrays.fill(this.f, 0, this.g, (Object) null);
        this.g = 0;
    }

    public final void T(dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        if (this.c != 0) {
            zr0 zr0Var = new zr0(this);
            n64 n64Var = (n64) zr0Var.d;
            while (true) {
                l64 l64Var = n64Var.b[zr0Var.a];
                t92 t92VarB = l64Var.b(zr0Var);
                dw dwVar2 = dwVar;
                eu5 eu5Var2 = eu5Var;
                v35 v35Var2 = v35Var;
                m64 m64Var2 = m64Var;
                try {
                    l64Var.a(zr0Var, dwVar2, eu5Var2, v35Var2, m64Var2);
                    int i = zr0Var.a;
                    int i2 = n64Var.c;
                    if (i < i2) {
                        l64 l64Var2 = n64Var.b[i];
                        zr0Var.b += l64Var2.a;
                        zr0Var.c += l64Var2.b;
                        int i3 = i + 1;
                        zr0Var.a = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        dwVar = dwVar2;
                        eu5Var = eu5Var2;
                        v35Var = v35Var2;
                        m64Var = m64Var2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    be0.a(th, m64Var2, eu5Var2, t92VarB);
                    throw th;
                }
            }
        }
        S();
    }

    public final boolean U() {
        return this.c == 0;
    }

    public final void V(l64 l64Var) {
        int i = this.c;
        l64[] l64VarArr = this.b;
        if (i == l64VarArr.length) {
            l64[] l64VarArr2 = new l64[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(l64VarArr, 0, l64VarArr2, 0, i);
            this.b = l64VarArr2;
        }
        int i2 = this.e;
        int i3 = l64Var.a;
        int i4 = l64Var.b;
        int i5 = i2 + i3;
        int[] iArr = this.d;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            ix.v0(0, 0, length, iArr, iArr2);
            this.d = iArr2;
        }
        int i7 = this.g + i4;
        Object[] objArr = this.f;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f = objArr2;
        }
        l64[] l64VarArr3 = this.b;
        int i9 = this.c;
        this.c = i9 + 1;
        l64VarArr3[i9] = l64Var;
        this.e += l64Var.a;
        this.g += i4;
    }
}
