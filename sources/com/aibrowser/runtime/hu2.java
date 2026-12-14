package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hu2 {
    public final yo1 a;
    public boolean b;

    public hu2(nn5 nn5Var) {
        nn5Var.getClass();
        this.a = new yo1(nn5Var, new uw1(2, this, hu2.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0, (byte) 2));
    }

    public final boolean a() {
        return this.b;
    }

    public final void b(int i) {
        yo1 yo1Var = this.a;
        if (i < 64) {
            yo1Var.a = (1 << i) | yo1Var.a;
        } else {
            int i2 = (i >>> 6) - 1;
            long[] jArr = (long[]) yo1Var.d;
            jArr[i2] = (1 << (i & 63)) | jArr[i2];
        }
    }

    public final int c() {
        int iNumberOfTrailingZeros;
        yo1 yo1Var = this.a;
        uw1 uw1Var = (uw1) yo1Var.c;
        nn5 nn5Var = (nn5) yo1Var.b;
        int iE = nn5Var.e();
        do {
            long j = yo1Var.a;
            if (j == -1) {
                if (iE <= 64) {
                    return -1;
                }
                long[] jArr = (long[]) yo1Var.d;
                int length = jArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 * 64;
                    long j2 = jArr[i];
                    while (j2 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << iNumberOfTrailingZeros2;
                        int i4 = iNumberOfTrailingZeros2 + i3;
                        if (((Boolean) uw1Var.invoke(nn5Var, Integer.valueOf(i4))).booleanValue()) {
                            jArr[i] = j2;
                            return i4;
                        }
                    }
                    jArr[i] = j2;
                    i = i2;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            yo1Var.a |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) uw1Var.invoke(nn5Var, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
