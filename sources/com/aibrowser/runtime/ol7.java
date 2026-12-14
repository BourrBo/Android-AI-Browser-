package com.aibrowser.runtime;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ol7 {
    public static final mv0 a = new mv0(-1834043104, false, new nv0((byte) 15));
    public static final mv0 b = new mv0(1474315482, false, new nv0((byte) 16));

    public static final void a(to4 to4Var, long j, k82 k82Var, boolean z) {
        MotionEvent motionEventA = to4Var.a();
        if (motionEventA == null) {
            lw.n("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        k82Var.A(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventA.setAction(action);
    }
}
