package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class co0 {
    public int[] a;

    public co0(int i) {
        this.a = new int[]{i};
    }

    public final boolean equals(Object obj) {
        if (obj instanceof co0) {
            co0 co0Var = (co0) obj;
            int[] iArr = this.a;
            int i = iArr[0];
            if (i == 12) {
                int[] iArr2 = co0Var.a;
                if (iArr2[0] == 12) {
                    if (iArr.length <= 1 || iArr2.length <= 1) {
                        return iArr.length == iArr2.length;
                    }
                    return iArr[1] == iArr2[1];
                }
            }
            if (i == co0Var.a[0]) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i = iArr[0];
        return (i != 12 || iArr.length <= 1) ? i : iArr[1] ^ i;
    }

    public final String toString() {
        return Arrays.toString(this.a);
    }

    public co0(int i, int i2) {
        this.a = new int[]{i, i2};
    }
}
