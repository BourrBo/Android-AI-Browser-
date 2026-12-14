package com.aibrowser.runtime;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp8 implements Handler.Callback {
    public final /* synthetic */ xq8 a;

    public /* synthetic */ yp8(xq8 xq8Var) {
        this.a = xq8Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.a) {
                try {
                    em8 em8Var = (em8) message.obj;
                    un8 un8Var = (un8) this.a.a.get(em8Var);
                    if (un8Var != null && un8Var.a.isEmpty()) {
                        if (un8Var.c) {
                            un8Var.g.c.removeMessages(1, un8Var.e);
                            xq8 xq8Var = un8Var.g;
                            xq8Var.d.t(xq8Var.b, un8Var);
                            un8Var.c = false;
                            un8Var.b = (byte) 2;
                        }
                        this.a.a.remove(em8Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.a) {
            try {
                em8 em8Var2 = (em8) message.obj;
                un8 un8Var2 = (un8) this.a.a.get(em8Var2);
                if (un8Var2 != null && un8Var2.b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(em8Var2)), new Exception());
                    ComponentName componentName = un8Var2.f;
                    if (componentName == null) {
                        em8Var2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        em8Var2.getClass();
                        componentName = new ComponentName("com.google.android.gms", "unknown");
                    }
                    un8Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
