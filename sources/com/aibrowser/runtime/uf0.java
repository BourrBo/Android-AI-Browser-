package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class uf0 implements Iterable, Serializable {
    public static final uf0 m = new uf0(uo2.b);
    public static final tf0 n;
    public int k = 0;
    public final byte[] l;

    static {
        n = gc.a() ? new wz7((byte) 10) : new qe0((byte) 18);
    }

    public uf0(byte[] bArr) {
        bArr.getClass();
        this.l = bArr;
    }

    public static int b(int i, int i2, int i3) {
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

    public static uf0 c(byte[] bArr, int i, int i2) {
        b(i, i + i2, bArr.length);
        return new uf0(n.a(bArr, i, i2));
    }

    public byte a(int i) {
        return this.l[i];
    }

    public void e(int i, byte[] bArr) {
        System.arraycopy(this.l, 0, bArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uf0) || size() != ((uf0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof uf0)) {
            return obj.equals(this);
        }
        uf0 uf0Var = (uf0) obj;
        int i = this.k;
        int i2 = uf0Var.k;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > uf0Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > uf0Var.size()) {
            StringBuilder sbP = ps4.p("Ran off end of other: 0, ", size, ", ");
            sbP.append(uf0Var.size());
            throw new IllegalArgumentException(sbP.toString());
        }
        byte[] bArr = uf0Var.l;
        int iF = f() + size;
        int iF2 = f();
        int iF3 = uf0Var.f();
        while (iF2 < iF) {
            if (this.l[iF2] != bArr[iF3]) {
                return false;
            }
            iF2++;
            iF3++;
        }
        return true;
    }

    public int f() {
        return 0;
    }

    public byte g(int i) {
        return this.l[i];
    }

    public final int hashCode() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iF = f();
        int i2 = size;
        for (int i3 = iF; i3 < iF + size; i3++) {
            i2 = (i2 * 31) + this.l[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.k = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new rf0(this);
    }

    public int size() {
        return this.l.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = b78.b(this);
        } else {
            int iB = b(0, 47, size());
            strConcat = b78.b(iB == 0 ? m : new sf0(this.l, f(), iB)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return ps4.n(sb, strConcat, "\">");
    }
}
