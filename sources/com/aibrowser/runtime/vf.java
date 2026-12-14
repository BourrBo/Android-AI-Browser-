package com.aibrowser.runtime;

import android.content.Context;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ vf(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.k) {
            case 0:
                wf wfVar = (wf) this.l;
                Context context = view.getContext();
                if (!wfVar.c) {
                    context.getApplicationContext().registerComponentCallbacks(wfVar.d);
                    wfVar.c = true;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                wf wfVar = (wf) obj;
                Context context = view.getContext();
                if (wfVar.c) {
                    context.getApplicationContext().unregisterComponentCallbacks(wfVar.d);
                    wfVar.c = false;
                }
                break;
            case 1:
                k0 k0Var = (k0) obj;
                for (Object obj2 : hb8.b(k0Var)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                k0Var.f();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((vx5) obj).a(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
