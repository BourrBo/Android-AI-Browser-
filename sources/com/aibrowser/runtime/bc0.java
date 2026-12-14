package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bc0 implements k82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ x90 l;
    public final /* synthetic */ Activity m;

    public /* synthetic */ bc0(Activity activity, x90 x90Var) {
        this.m = activity;
        this.l = x90Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        Activity activity = this.m;
        x90 x90Var = this.l;
        switch (b) {
            case 0:
                ((ej1) obj).getClass();
                Window window = activity != null ? activity.getWindow() : null;
                nv5 nv5Var = window != null ? new nv5(window, window.getDecorView()) : null;
                if (nv5Var != null) {
                    ((vp2) nv5Var.l).x();
                }
                if (nv5Var != null) {
                    ((vp2) nv5Var.l).m();
                }
                return new jl(activity, nv5Var, x90Var, (byte) 4);
            default:
                ((Context) obj).getClass();
                View view = x90Var.b;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new oc0(activity));
                } else if (activity != null) {
                    activity.setPictureInPictureParams(uc0.S(view));
                }
                return view;
        }
    }

    public /* synthetic */ bc0(x90 x90Var, Activity activity) {
        this.l = x90Var;
        this.m = activity;
    }
}
