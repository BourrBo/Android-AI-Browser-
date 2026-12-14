package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xf6 {
    public final int[] a;
    public final List b;
    public final int c;

    public xf6(int[] iArr, List list, int i) {
        iArr.getClass();
        list.getClass();
        this.a = iArr;
        this.b = list;
        this.c = i;
        if (iArr.length != 0) {
            return;
        }
        lw.n("originalPageOffsets cannot be empty when constructing TransformablePage");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xf6.class != obj.getClass()) {
            return false;
        }
        xf6 xf6Var = (xf6) obj;
        return Arrays.equals(this.a, xf6Var.a) && qp2.o(this.b, xf6Var.b) && this.c == xf6Var.c;
    }

    public final int hashCode() {
        return (gt2.e(Arrays.hashCode(this.a) * 31, 31, this.b) + this.c) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformablePage(originalPageOffsets=");
        sb.append(Arrays.toString(this.a));
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", hintOriginalPageOffset=");
        return gt2.k(sb, this.c, ", hintOriginalIndices=null)");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xf6(int i, List list) {
        this(new int[]{i}, list, i);
        list.getClass();
    }
}
