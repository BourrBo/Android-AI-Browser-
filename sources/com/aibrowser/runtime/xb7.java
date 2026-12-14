package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xb7 {
    public Object[] a = new Object[4];
    public int b = 0;
    public boolean c;

    public final void a(t1 t1Var) {
        int i = this.b;
        int i2 = i + 1;
        Object[] objArrCopyOf = this.a;
        int length = objArrCopyOf.length;
        if (length < i2) {
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            this.a = objArrCopyOf;
            this.c = false;
        } else if (this.c) {
            objArrCopyOf = (Object[]) objArrCopyOf.clone();
            this.a = objArrCopyOf;
            this.c = false;
        }
        int i4 = this.b;
        this.b = i4 + 1;
        objArrCopyOf[i4] = t1Var;
    }

    public final ec7 b() {
        this.c = true;
        Object[] objArr = this.a;
        int i = this.b;
        yb7 yb7Var = ac7.l;
        return i == 0 ? ec7.o : new ec7(i, objArr);
    }
}
