package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d88 {
    public static boolean a(int i, int i2) {
        if (i + 1 != i2) {
            return false;
        }
        return ((i >> 8) & 255) == ((i2 >> 8) & 255) && (i & 255) < (i2 & 255);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:30:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0009 A[SYNTHETIC] */
    public static boolean b(char[] cArr) {
        boolean zIsLowSurrogate;
        cArr.getClass();
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            zIsLowSurrogate = true;
            while (true) {
                if (i >= length || !zIsLowSurrogate) {
                    break loop0;
                }
                int i3 = i + 1;
                char c = cArr[i];
                if (Character.isHighSurrogate(c)) {
                    if (i3 != length) {
                        i += 2;
                        zIsLowSurrogate = Character.isLowSurrogate(cArr[i3]);
                    }
                    if (zIsLowSurrogate) {
                        i2++;
                        if (i2 <= 128) {
                            break;
                        }
                        zIsLowSurrogate = false;
                    }
                } else {
                    if (Character.isLowSurrogate(c)) {
                    }
                    i = i3;
                    if (zIsLowSurrogate) {
                        i2++;
                        if (i2 <= 128) {
                            break;
                        }
                        zIsLowSurrogate = false;
                    }
                }
                zIsLowSurrogate = false;
                i = i3;
                if (zIsLowSurrogate) {
                    i2++;
                    if (i2 <= 128) {
                        break;
                    }
                    zIsLowSurrogate = false;
                }
            }
        }
        return zIsLowSurrogate && 12 <= i2 && i2 < 129;
    }
}
