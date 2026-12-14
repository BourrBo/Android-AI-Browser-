package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ll7 {
    public static final mv0 a = new mv0(317880275, false, new nv0(12));
    public static final mv0 b = new mv0(1163948671, false, new nv0(13));
    public static final mv0 c = new mv0(532529664, false, new nv0(14));

    public static final void a(int i, int i2, nn5 nn5Var) {
        nn5Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(nn5Var.f(i4));
            }
            i3 >>>= 1;
        }
        String strA = nn5Var.a();
        strA.getClass();
        throw new ep3(arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + strA + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + strA + "', but they were missing", null, arrayList, strA);
    }
}
