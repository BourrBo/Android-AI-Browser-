package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tl7 extends z07 {
    public final /* synthetic */ com.google.android.gms.common.internal.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl7(com.google.android.gms.common.internal.a aVar, Looper looper) {
        super(looper, (byte) 2);
        this.a = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        int i = this.a.v.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if (i3 == 2 || i3 == 1 || i3 == 7) {
                ej7 ej7Var = (ej7) message.obj;
                ej7Var.getClass();
                ej7Var.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !this.a.d()) {
            ej7 ej7Var2 = (ej7) message.obj;
            ej7Var2.getClass();
            ej7Var2.c();
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            com.google.android.gms.common.internal.a aVar = this.a;
            aVar.s = new uy0(message.arg2);
            if (!aVar.t && !TextUtils.isEmpty(aVar.r()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.r());
                    com.google.android.gms.common.internal.a aVar2 = this.a;
                    if (!aVar2.t) {
                        aVar2.v(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            com.google.android.gms.common.internal.a aVar3 = this.a;
            uy0 uy0Var = aVar3.s;
            if (uy0Var == null) {
                uy0Var = new uy0(8);
            }
            aVar3.i.k(uy0Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            com.google.android.gms.common.internal.a aVar4 = this.a;
            uy0 uy0Var2 = aVar4.s;
            if (uy0Var2 == null) {
                uy0Var2 = new uy0(8);
            }
            aVar4.i.k(uy0Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            this.a.i.k(new uy0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            this.a.v(5, null);
            ln3 ln3Var = this.a.n;
            if (ln3Var != null) {
                ((lc2) ln3Var.l).c(message.arg2);
            }
            System.currentTimeMillis();
            com.google.android.gms.common.internal.a.u(this.a, 5, 1, null);
            return;
        }
        if (i4 == 2 && !this.a.f()) {
            ej7 ej7Var3 = (ej7) message.obj;
            ej7Var3.getClass();
            ej7Var3.c();
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", ps4.h(i5, "Don't know how to handle message: "), new Exception());
            return;
        }
        ej7 ej7Var4 = (ej7) message.obj;
        synchronized (ej7Var4) {
            try {
                bool = ej7Var4.a;
                if (ej7Var4.b) {
                    Log.w("GmsClient", "Callback proxy " + ej7Var4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            com.google.android.gms.common.internal.a aVar5 = ej7Var4.f;
            int i6 = ej7Var4.d;
            if (i6 != 0) {
                aVar5.v(1, null);
                Bundle bundle = ej7Var4.e;
                ej7Var4.a(new uy0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!ej7Var4.b()) {
                aVar5.v(1, null);
                ej7Var4.a(new uy0(8, null));
            }
        }
        synchronized (ej7Var4) {
            ej7Var4.b = true;
        }
        ej7Var4.c();
    }
}
