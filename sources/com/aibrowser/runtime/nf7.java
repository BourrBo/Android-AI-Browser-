package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nf7 {
    protected int zba;

    public abstract int a(jh7 jh7Var);

    public final byte[] b() {
        try {
            kg7 kg7Var = (kg7) this;
            int iJ = kg7Var.j();
            byte[] bArr = new byte[iJ];
            wf7 wf7Var = new wf7(iJ, bArr);
            kg7Var.h(wf7Var);
            if (iJ - wf7Var.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            zu3.l(ps4.l("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }
}
