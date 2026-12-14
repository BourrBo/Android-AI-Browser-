package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class za2 {
    public static final za2 g;
    public final int[] a;
    public final int[] b;
    public final ab2 c;
    public final short d;
    public final short e;
    public final boolean f;

    static {
        new za2(4201, 4096, 1);
        new za2(1033, 1024, 1);
        new za2(67, 64, 1);
        new za2(19, 16, 1);
        g = new za2(285, 256, 0);
        new za2(301, 256, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public za2(int i, int i2, int i3) {
        this.e = i;
        this.d = i2;
        this.f = i3;
        this.a = new int[i2];
        this.b = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.a[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i ? 1 : 0) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.b[this.a[i6]] = i6;
        }
        this.c = new ab2(this, new int[]{0});
    }

    public final int a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i] + iArr[i2]) % (this.d - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.e) + ',' + ((int) this.d) + ')';
    }
}
