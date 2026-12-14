package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class od2 extends w21 implements fc1 {
    public final Handler m;
    public final String n;
    public final boolean o;
    public final od2 p;

    public od2(Handler handler, String str, boolean z) {
        this.m = handler;
        this.n = str;
        this.o = z;
        this.p = z ? this : new od2(handler, str, true);
    }

    @Override // com.aibrowser.runtime.fc1
    public final void H(long j, jl0 jl0Var) {
        ou0 ou0Var = new ou0(jl0Var, this, (byte) 1);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.m.postDelayed(ou0Var, j)) {
            jl0Var.v(new i50((Object) this, (Object) ou0Var, (byte) 3));
        } else {
            i0(jl0Var.o, ou0Var);
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        if (this.m.post(runnable)) {
            return;
        }
        i0(u21Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) obj;
        return od2Var.m == this.m && od2Var.o == this.o;
    }

    @Override // com.aibrowser.runtime.w21
    public final boolean g0(u21 u21Var) {
        return (this.o && qp2.o(Looper.myLooper(), this.m.getLooper())) ? false : true;
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        ip2.k(i);
        return this;
    }

    public final int hashCode() {
        return (this.o ? 1231 : 1237) ^ System.identityHashCode(this.m);
    }

    public final void i0(u21 u21Var, Runnable runnable) {
        et2.k(u21Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        za1 za1Var = ui1.a;
        qa1.m.c0(u21Var, runnable);
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        od2 od2Var;
        String str;
        za1 za1Var = ui1.a;
        od2 od2Var2 = mk3.a;
        if (this == od2Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                od2Var = od2Var2.p;
            } catch (UnsupportedOperationException unused) {
                od2Var = null;
            }
            str = this == od2Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.n;
        if (string == null) {
            string = this.m.toString();
        }
        if (!this.o) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // com.aibrowser.runtime.fc1
    public final gj1 w(long j, final Runnable runnable, u21 u21Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.m.postDelayed(runnable, j)) {
            return new gj1() { // from class: com.aibrowser.runtime.nd2
                @Override // com.aibrowser.runtime.gj1
                public final void a() {
                    this.k.m.removeCallbacks(runnable);
                }
            };
        }
        i0(u21Var, runnable);
        return yz3.k;
    }

    public od2(Handler handler) {
        this(handler, null, false);
    }
}
