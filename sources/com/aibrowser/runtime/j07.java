package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j07 extends z07 {
    public final Context a;
    public final /* synthetic */ jc2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j07(jc2 jc2Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 0);
        this.b = jc2Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = kc2.a;
        jc2 jc2Var = this.b;
        Context context = this.a;
        int iD = jc2Var.d(context, i2);
        AtomicBoolean atomicBoolean = oc2.a;
        if (iD == 1 || iD == 2 || iD == 3 || iD == 9) {
            Intent intentB = jc2Var.b(iD, context, "n");
            jc2Var.h(context, iD, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
