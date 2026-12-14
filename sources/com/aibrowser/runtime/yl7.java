package com.aibrowser.runtime;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yl7 {
    public static final mv0 a = new mv0(180173448, false, new nv0((byte) 28));
    public static final mv0 b = new mv0(1008564750, false, new xv0((byte) 7));

    public static OutputStream a(OutputStream outputStream, vh0 vh0Var) {
        int iR0 = vh0Var.r0(ci0.X3, null, -1);
        return iR0 > 1 ? new cs4(outputStream, iR0, Math.min(vh0Var.r0(ci0.G0, null, 1), 32), vh0Var.r0(ci0.V, null, 8), vh0Var.r0(ci0.I0, null, 1)) : outputStream;
    }
}
