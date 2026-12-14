package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ed8 {
    public static final List a(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return lq1.k;
        }
        if (size == 1) {
            return qp2.V(is0.D0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static boolean b(byte b) {
        return b > -65;
    }
}
