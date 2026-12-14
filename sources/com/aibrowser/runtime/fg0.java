package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg0 extends oa {
    public final int s() {
        int iN = n();
        if (iN >= 1 && iN <= 4) {
            return iN;
        }
        StringBuilder sbP = ps4.p("Illegal (< 1 or > 4) offSize value ", iN, " in CFF font at position ");
        sbP.append(this.l - 1);
        throw new IOException(sbP.toString());
    }
}
