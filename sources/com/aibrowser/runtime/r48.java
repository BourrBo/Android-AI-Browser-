package com.aibrowser.runtime;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r48 {
    public static final StringBuilder a(int i, StringBuilder sb) {
        return sb.appendCodePoint(i);
    }

    public static x2 b() {
        x2 x2Var = x2.e;
        if (x2Var != null) {
            return x2Var;
        }
        x2 x2Var2 = new x2((byte) 0);
        new Rect();
        x2.e = x2Var2;
        return x2Var2;
    }
}
