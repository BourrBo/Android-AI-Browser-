package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class z07 extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z07(Looper looper, byte b) {
        super(looper);
        switch (b) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
