package com.aibrowser.runtime;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xq8 {
    public static final Object g = new Object();
    public static xq8 h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile z07 c;
    public final vj8 d;
    public final short e;
    public final int f;

    public xq8(Context context, Looper looper) {
        yp8 yp8Var = new yp8(this);
        this.b = context.getApplicationContext();
        z07 z07Var = new z07(looper, yp8Var);
        Looper.getMainLooper();
        this.c = z07Var;
        if (vj8.p == null) {
            synchronized (vj8.o) {
                try {
                    if (vj8.p == null) {
                        vj8.p = new vj8();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        vj8 vj8Var = vj8.p;
        ip2.i(vj8Var);
        this.d = vj8Var;
        this.e = (short) 5000;
        this.f = 300000;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        em8 em8Var = new em8(str, z);
        ip2.j("ServiceConnection must not be null", serviceConnection);
        synchronized (this.a) {
            try {
                un8 un8Var = (un8) this.a.get(em8Var);
                if (un8Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(em8Var.toString()));
                }
                if (!un8Var.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(em8Var.toString()));
                }
                un8Var.a.remove(serviceConnection);
                if (un8Var.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, em8Var), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(em8 em8Var, vt7 vt7Var, String str) {
        boolean z;
        synchronized (this.a) {
            try {
                un8 un8Var = (un8) this.a.get(em8Var);
                if (un8Var == null) {
                    un8Var = new un8(this, em8Var);
                    un8Var.a.put(vt7Var, vt7Var);
                    un8Var.a(str, null);
                    this.a.put(em8Var, un8Var);
                } else {
                    this.c.removeMessages(0, em8Var);
                    if (un8Var.a.containsKey(vt7Var)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(em8Var.toString()));
                    }
                    un8Var.a.put(vt7Var, vt7Var);
                    byte b = un8Var.b;
                    if (b == 1) {
                        vt7Var.onServiceConnected(un8Var.f, un8Var.d);
                    } else if (b == 2) {
                        un8Var.a(str, null);
                    }
                }
                z = un8Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
