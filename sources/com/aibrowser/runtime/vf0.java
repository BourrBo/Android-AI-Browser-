package com.aibrowser.runtime;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vf0 extends OutputStream {
    public static final byte[] o = new byte[0];
    public int l;
    public int n;
    public final ArrayList k = new ArrayList();
    public byte[] m = new byte[128];

    public final void a(int i) {
        this.k.add(new eg3(this.m));
        int length = this.l + this.m.length;
        this.l = length;
        this.m = new byte[Math.max(128, Math.max(i, length >>> 1))];
        this.n = 0;
    }

    public final void b() {
        int i = this.n;
        byte[] bArr = this.m;
        int length = bArr.length;
        ArrayList arrayList = this.k;
        if (i >= length) {
            arrayList.add(new eg3(bArr));
            this.m = o;
        } else if (i > 0) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i));
            arrayList.add(new eg3(bArr2));
        }
        this.l += this.n;
        this.n = 0;
    }

    public final synchronized wf0 d() {
        ArrayList arrayList;
        b();
        arrayList = this.k;
        return arrayList.isEmpty() ? wf0.k : wf0.a(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.l + this.n;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        try {
            byte[] bArr2 = this.m;
            int length = bArr2.length;
            int i3 = this.n;
            if (i2 <= length - i3) {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.n += i2;
            } else {
                int length2 = bArr2.length - i3;
                System.arraycopy(bArr, i, bArr2, i3, length2);
                int i4 = i2 - length2;
                a(i4);
                System.arraycopy(bArr, i + length2, this.m, 0, i4);
                this.n = i4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        try {
            if (this.n == this.m.length) {
                a(1);
            }
            byte[] bArr = this.m;
            int i2 = this.n;
            this.n = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }
}
