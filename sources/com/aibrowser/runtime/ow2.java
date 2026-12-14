package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ow2 extends cn8 {
    public final List a;

    public ow2(Class cls) {
        Object[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        j31 j31Var = new j31((byte) 14);
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            if (declaredMethods.length > 1) {
                Arrays.sort(declaredMethods, j31Var);
            }
        }
        List listAsList = Arrays.asList(declaredMethods);
        listAsList.getClass();
        this.a = listAsList;
    }

    @Override // com.aibrowser.runtime.cn8
    public final String a() {
        return is0.L0(this.a, "", "<init>(", ")V", lf1.z, 24);
    }
}
