package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bh0 extends mi8 {
    public int a;
    public int b;
    public ch0[] c;
    public int d;

    @Override // com.aibrowser.runtime.mi8
    public final int a(int i) {
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i2 >= i3) {
                return 0;
            }
            ch0[] ch0VarArr = this.c;
            ch0 ch0Var = ch0VarArr[i2];
            if (ch0Var.b <= i) {
                int i4 = i2 + 1;
                if (i4 >= i3) {
                    if (this.d > i) {
                        return ch0Var.c;
                    }
                    return -1;
                }
                if (ch0VarArr[i4].b > i) {
                    return ch0Var.c;
                }
            }
            i2++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(bh0.class.getName());
        sb.append("[format=");
        sb.append(this.a);
        sb.append(" nbRanges=");
        sb.append(this.b);
        sb.append(", range3=");
        sb.append(Arrays.toString(this.c));
        sb.append(" sentinel=");
        return gt2.k(sb, this.d, "]");
    }
}
