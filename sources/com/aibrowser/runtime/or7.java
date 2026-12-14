package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class or7 {
    public static final vs0 a = vs0.n;
    public static final dq5 b = dq5.m;
    public static final vs0 c = vs0.l;
    public static final al6 d = al6.m;

    public static final int a(ab5 ab5Var, String str) throws IOException {
        ab5Var.getClass();
        int iA = rr7.a(ab5Var, str);
        if (iA >= 0) {
            return iA;
        }
        int columnCount = ab5Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(ab5Var.getColumnName(i));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + is0.L0(arrayList, null, null, null, null, 63) + ']');
    }
}
