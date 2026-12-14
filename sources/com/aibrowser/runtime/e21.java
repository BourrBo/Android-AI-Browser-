package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e21 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    public /* synthetic */ e21(boolean z, og ogVar) {
        this.k = (byte) 0;
        this.l = z;
        this.m = ogVar;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        hu3 hu3VarI;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                og ogVar = (og) obj;
                if (z && (hu3VarI = ogVar.i()) != null) {
                    ((lq5) hu3VarI).B(nm6Var);
                }
                break;
            case 1:
                View view = (View) obj;
                Context context = view.getContext();
                context.getClass();
                Window window = ((Activity) context).getWindow();
                nv5 nv5Var = new nv5(view);
                int i = Build.VERSION.SDK_INT;
                vp2 pw6Var = i >= 35 ? new pw6(window, nv5Var) : i >= 30 ? new ow6(window, nv5Var) : new nw6(window, nv5Var);
                boolean z2 = !z;
                pw6Var.w(z2);
                pw6Var.v(z2);
                break;
            default:
                ((k82) obj).A(Boolean.valueOf(!z));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ e21(Object obj, boolean z, byte b) {
        this.k = b;
        this.m = obj;
        this.l = z;
    }
}
