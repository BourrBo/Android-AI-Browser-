package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uo3 extends y30 {
    public static final uo3 g;
    public static final uo3 h;
    public final boolean f;

    static {
        uo3 uo3Var = new uo3(new int[]{2, 4, 0}, false);
        g = uo3Var;
        int i = uo3Var.c;
        int i2 = uo3Var.b;
        h = (i2 == 1 && i == 9) ? new uo3(new int[]{2, 0, 0}, false) : new uo3(new int[]{i2, i + 1, 0}, false);
        new uo3(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo3(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f = z;
    }
}
