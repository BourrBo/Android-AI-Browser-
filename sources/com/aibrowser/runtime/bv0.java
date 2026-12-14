package com.aibrowser.runtime;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class bv0 extends Dialog implements od3, g44, hx3, jc5 {
    public rd3 k;
    public final gm2 l;
    public final o36 m;
    public final o36 n;

    public bv0(Context context, int i) {
        super(context, i);
        this.l = new gm2(new ic5(this, new ai(this, (byte) 29)));
        final byte b = 0;
        this.m = new o36(new z72(this) { // from class: com.aibrowser.runtime.av0
            public final /* synthetic */ bv0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                bv0 bv0Var = this.l;
                switch (b2) {
                    case 0:
                        yh1 yh1Var = new yh1();
                        bv0Var.b().j(yh1Var);
                        return yh1Var;
                    default:
                        return new f44(new aj(bv0Var, (byte) 1));
                }
            }
        });
        final byte b2 = 1;
        this.n = new o36(new z72(this) { // from class: com.aibrowser.runtime.av0
            public final /* synthetic */ bv0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                bv0 bv0Var = this.l;
                switch (b3) {
                    case 0:
                        yh1 yh1Var = new yh1();
                        bv0Var.b().j(yh1Var);
                        return yh1Var;
                    default:
                        return new f44(new aj(bv0Var, (byte) 1));
                }
            }
        });
    }

    public static final void e(bv0 bv0Var) {
        super.onBackPressed();
    }

    @Override // com.aibrowser.runtime.g44
    public final f44 a() {
        return (f44) this.n.getValue();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        d();
        super.addContentView(view, layoutParams);
    }

    @Override // com.aibrowser.runtime.hx3
    public final u51 b() {
        return a().b().c;
    }

    public final rd3 c() {
        rd3 rd3Var = this.k;
        if (rd3Var != null) {
            return rd3Var;
        }
        rd3 rd3Var2 = new rd3(this, true);
        this.k = rd3Var2;
        return rd3Var2;
    }

    public final void d() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        return (gm2) this.l.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return c();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((yh1) this.m.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            f44 f44VarA = a();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            f44VarA.c(onBackInvokedDispatcher);
        }
        this.l.G(bundle);
        c().d(bd3.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.l.H(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        c().d(bd3.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        c().d(bd3.ON_DESTROY);
        this.k = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        d();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        d();
        super.setContentView(view, layoutParams);
    }
}
