package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vf7 implements Iterable, Serializable {
    public static final uf7 l = new uf7(rg7.b);
    public int k;

    static {
        int i = pf7.a;
    }

    public static int e(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            lw.f(ps4.i("Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            lw.f(ps4.g(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        lw.f(ps4.g(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static uf7 f(byte[] bArr, int i, int i2) {
        e(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new uf7(bArr2);
    }

    public abstract byte a(int i);

    public abstract byte b(int i);

    public abstract int c();

    public final int hashCode() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        int iC = c();
        uf7 uf7Var = (uf7) this;
        int i2 = iC;
        for (int i3 = 0; i3 < iC; i3++) {
            i2 = (i2 * 31) + uf7Var.m[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.k = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new rf0(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iC = c();
        if (c() <= 50) {
            strConcat = dd8.b(this);
        } else {
            uf7 uf7Var = (uf7) this;
            int iE = e(0, 47, uf7Var.c());
            strConcat = dd8.b(iE == 0 ? l : new sf7(iE, uf7Var.m)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iC);
        sb.append(" contents=\"");
        return ps4.n(sb, strConcat, "\">");
    }
}
