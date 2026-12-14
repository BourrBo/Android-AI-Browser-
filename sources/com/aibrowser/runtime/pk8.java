package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pk8 {
    public static he2 a(String... strArr) {
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length % 2 != 0) {
            lw.n("Expected alternating header names and values");
            return null;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        int length = strArr3.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr3[i2] == null) {
                lw.n("Headers cannot be null");
                return null;
            }
            strArr3[i2] = j06.K0(strArr2[i2]).toString();
        }
        int iJ = vp2.j(0, strArr3.length - 1, 2);
        if (iJ >= 0) {
            while (true) {
                String str = strArr3[i];
                String str2 = strArr3[i + 1];
                ki6.g(str);
                ki6.h(str2, str);
                if (i == iJ) {
                    break;
                }
                i += 2;
            }
        }
        return new he2(strArr3);
    }
}
