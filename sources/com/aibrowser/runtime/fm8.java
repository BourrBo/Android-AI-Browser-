package com.aibrowser.runtime;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm8 {
    public final u07 a;
    public final AtomicLong b;

    public fm8(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new u07(context, u07.i, new u56("mlkit:vision"), ic2.b);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new u07(context, u07.i, new u56("mlkit:vision"), ic2.b);
                break;
        }
    }
}
