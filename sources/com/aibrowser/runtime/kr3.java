package com.aibrowser.runtime;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kr3 implements jr3 {
    public final Context k;
    public e11 l;
    public final di4 m = new di4(1.0f);
    public vx5 n;

    public kr3(Context context) {
        this.k = context;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        return t60.H(this, t21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        return t60.z(this, t21Var);
    }

    @Override // com.aibrowser.runtime.jr3
    public final float x() {
        vy5 vy5Var;
        if (this.n == null) {
            Context context = this.k;
            du3 du3Var = hx6.a;
            synchronized (du3Var) {
                try {
                    Object objG = du3Var.g(context);
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        rd0 rd0VarH = qp2.h(-1, 6, null);
                        d45 d45Var = new d45(new fx6(contentResolver, uriFor, new gx6(rd0VarH, Handler.createAsync(Looper.getMainLooper())), rd0VarH, context, null), (byte) 26);
                        y16 y16VarB = vp2.b();
                        za1 za1Var = ui1.a;
                        objG = qp2.i0(d45Var, new e11(t60.L(y16VarB, mk3.a)), new qy5(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        du3Var.n(context, objG);
                    }
                    vy5Var = (vy5) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.m.h(((Number) vy5Var.getValue()).floatValue());
            e11 e11Var = this.l;
            if (e11Var == null) {
                lw.r("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.n = qp2.U(e11Var, null, null, new gn0(vy5Var, this, null, (byte) 5), 3);
        }
        return this.m.g();
    }
}
