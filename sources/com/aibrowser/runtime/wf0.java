package com.aibrowser.runtime;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wf0 implements Iterable {
    public static final eg3 k = new eg3(new byte[0]);

    public static wf0 a(Iterator it, int i) {
        if (i == 1) {
            return (wf0) it.next();
        }
        int i2 = i >>> 1;
        return a(it, i2).b(a(it, i - i2));
    }

    public static vf0 i() {
        return new vf0();
    }

    public final wf0 b(wf0 wf0Var) {
        int size = size();
        int size2 = wf0Var.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append("+");
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = x95.r;
        x95 x95Var = this instanceof x95 ? (x95) this : null;
        if (wf0Var.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return wf0Var;
        }
        int size3 = wf0Var.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = wf0Var.size();
            byte[] bArr = new byte[size4 + size5];
            c(0, 0, size4, bArr);
            wf0Var.c(0, size4, size5, bArr);
            return new eg3(bArr);
        }
        if (x95Var != null) {
            wf0 wf0Var2 = x95Var.n;
            if (wf0Var.size() + wf0Var2.size() < 128) {
                int size6 = wf0Var2.size();
                int size7 = wf0Var.size();
                byte[] bArr2 = new byte[size6 + size7];
                wf0Var2.c(0, 0, size6, bArr2);
                wf0Var.c(0, size6, size7, bArr2);
                return new x95(x95Var.m, new eg3(bArr2));
            }
        }
        if (x95Var != null) {
            wf0 wf0Var3 = x95Var.n;
            wf0 wf0Var4 = x95Var.m;
            if (wf0Var4.f() > wf0Var3.f() && x95Var.p > wf0Var.f()) {
                return new x95(wf0Var4, new x95(wf0Var3, wf0Var));
            }
        }
        if (size3 >= x95.r[Math.max(f(), wf0Var.f()) + 1]) {
            return new x95(this, wf0Var);
        }
        ln3 ln3Var = new ln3((byte) 10);
        ln3Var.i(this);
        ln3Var.i(wf0Var);
        Stack stack = (Stack) ln3Var.l;
        wf0 x95Var2 = (wf0) stack.pop();
        while (!stack.isEmpty()) {
            x95Var2 = new x95((wf0) stack.pop(), x95Var2);
        }
        return x95Var2;
    }

    public final void c(int i, int i2, int i3, byte[] bArr) {
        if (i < 0) {
            bv1.d(30, i, "Source offset < 0: ");
            return;
        }
        if (i2 < 0) {
            bv1.d(30, i2, "Target offset < 0: ");
            return;
        }
        if (i3 < 0) {
            bv1.d(23, i3, "Length < 0: ");
            return;
        }
        int i4 = i + i3;
        if (i4 > size()) {
            bv1.d(34, i4, "Source end offset < 0: ");
            return;
        }
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            bv1.d(34, i5, "Target end offset < 0: ");
        } else if (i3 > 0) {
            e(i, i2, i3, bArr);
        }
    }

    public abstract void e(int i, int i2, int i3, byte[] bArr);

    public int f() {
        return 0;
    }

    public boolean g() {
        return true;
    }

    public abstract boolean h();

    public abstract int j(int i, int i2, int i3);

    public abstract int k(int i, int i2, int i3);

    public abstract int l();

    public final byte[] m() {
        int size = size();
        if (size == 0) {
            return to2.a;
        }
        byte[] bArr = new byte[size];
        e(0, 0, size, bArr);
        return bArr;
    }

    public String n() {
        return new String(m(), "UTF-8");
    }

    public final String o() {
        try {
            return n();
        } catch (UnsupportedEncodingException e) {
            zu3.l("UTF-8 not supported?", e);
            return null;
        }
    }

    public abstract void p(OutputStream outputStream, int i, int i2);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
