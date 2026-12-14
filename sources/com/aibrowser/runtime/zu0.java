package com.aibrowser.runtime;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.ai.edge.litertlm.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zu0 extends yu0 implements ns6, yd2, jc5, g44, hx3, y72 {
    public boolean A;
    public boolean B;
    public final o36 C;
    public final o36 D;
    public final o36 E;
    public final w01 l = new w01();
    public final kr m = new kr(new nu0(this, (byte) 1));
    public final gm2 n;
    public ms6 o;
    public final vu0 p;
    public final o36 q;
    public final AtomicInteger r;
    public final xu0 s;
    public final CopyOnWriteArrayList t;
    public final CopyOnWriteArrayList u;
    public final CopyOnWriteArrayList v;
    public final CopyOnWriteArrayList w;
    public final CopyOnWriteArrayList x;
    public final CopyOnWriteArrayList y;
    public final CopyOnWriteArrayList z;

    public zu0() {
        final byte b = 1;
        ic5 ic5Var = new ic5(this, new ai(this, (byte) 29));
        gm2 gm2Var = new gm2(ic5Var);
        this.n = gm2Var;
        this.p = new vu0(this);
        this.q = new o36(new pu0(this, b));
        this.r = new AtomicInteger();
        this.s = new xu0(this);
        this.t = new CopyOnWriteArrayList();
        this.u = new CopyOnWriteArrayList();
        this.v = new CopyOnWriteArrayList();
        this.w = new CopyOnWriteArrayList();
        this.x = new CopyOnWriteArrayList();
        this.y = new CopyOnWriteArrayList();
        this.z = new CopyOnWriteArrayList();
        this.C = new o36(new pu0(this, (byte) 2));
        rd3 rd3Var = this.k;
        if (rd3Var == null) {
            lw.r("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final byte b2 = 0;
        rd3Var.a(new ld3(this) { // from class: com.aibrowser.runtime.ru0
            public final /* synthetic */ zu0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.ld3
            public final void b(od3 od3Var, bd3 bd3Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                zu0 zu0Var = this.l;
                switch (b3) {
                    case 0:
                        if (bd3Var == bd3.ON_STOP && (window = zu0Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (bd3Var == bd3.ON_DESTROY) {
                            zu0Var.l.b = null;
                            if (!zu0Var.isChangingConfigurations()) {
                                zu0Var.f().a();
                            }
                            vu0 vu0Var = zu0Var.p;
                            zu0 zu0Var2 = vu0Var.n;
                            zu0Var2.getWindow().getDecorView().removeCallbacks(vu0Var);
                            zu0Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(vu0Var);
                        }
                        break;
                }
            }
        });
        this.k.a(new ld3(this) { // from class: com.aibrowser.runtime.ru0
            public final /* synthetic */ zu0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.ld3
            public final void b(od3 od3Var, bd3 bd3Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                zu0 zu0Var = this.l;
                switch (b3) {
                    case 0:
                        if (bd3Var == bd3.ON_STOP && (window = zu0Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (bd3Var == bd3.ON_DESTROY) {
                            zu0Var.l.b = null;
                            if (!zu0Var.isChangingConfigurations()) {
                                zu0Var.f().a();
                            }
                            vu0 vu0Var = zu0Var.p;
                            zu0 zu0Var2 = vu0Var.n;
                            zu0Var2.getWindow().getDecorView().removeCallbacks(vu0Var);
                            zu0Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(vu0Var);
                        }
                        break;
                }
            }
        });
        this.k.a(new b15(this, b));
        ic5Var.a();
        y75.w(this);
        ((gm2) gm2Var.l).K("android:support:activity-result", new su0(this, b2));
        g(new tu0(this, b2));
        this.D = new o36(new pu0(this, (byte) 3));
        this.E = new o36(new pu0(this, (byte) 4));
    }

    public static final void i(zu0 zu0Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!qp2.o(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!qp2.o(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // com.aibrowser.runtime.g44
    public final f44 a() {
        return (f44) this.E.getValue();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.p.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // com.aibrowser.runtime.hx3
    public final u51 b() {
        return a().b().c;
    }

    public ks6 d() {
        return (ks6) this.D.getValue();
    }

    @Override // com.aibrowser.runtime.yd2
    public final bt3 e() {
        bt3 bt3Var = new bt3(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = bt3Var.a;
        if (application != null) {
            linkedHashMap.put(js6.d, getApplication());
        }
        linkedHashMap.put(y75.J, this);
        linkedHashMap.put(y75.K, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(y75.L, extras);
        }
        return bt3Var;
    }

    @Override // com.aibrowser.runtime.ns6
    public final ms6 f() {
        if (getApplication() == null) {
            lw.r("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ms6 ms6Var = this.o;
        if (ms6Var == null) {
            uu0 uu0Var = (uu0) getLastNonConfigurationInstance();
            if (uu0Var != null) {
                this.o = uu0Var.a;
            }
            ms6Var = this.o;
            if (ms6Var == null) {
                ms6Var = new ms6();
                this.o = ms6Var;
            }
        }
        ms6Var.getClass();
        return ms6Var;
    }

    public final void g(i44 i44Var) {
        w01 w01Var = this.l;
        w01Var.getClass();
        Context context = w01Var.b;
        if (context != null) {
            i44Var.a(context);
        }
        w01Var.a.add(i44Var);
    }

    public final void h() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        return (gm2) this.n.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.k;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.s.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((yh1) this.C.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.t.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(configuration);
        }
    }

    @Override // com.aibrowser.runtime.yu0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.n.G(bundle);
        w01 w01Var = this.l;
        w01Var.b = this;
        Iterator it = w01Var.a.iterator();
        while (it.hasNext()) {
            ((i44) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = r45.k;
        p45.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.m.n).iterator();
        while (it.hasNext()) {
            ((t62) it.next()).a.l();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.m.n).iterator();
            while (it.hasNext()) {
                if (((t62) it.next()).a.q()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.A = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.A = false;
            Iterator it = this.w.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((a01) it.next()).accept(new rs3(z, configuration));
            }
        } catch (Throwable th) {
            this.A = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.v.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.m.n).iterator();
        while (it.hasNext()) {
            ((t62) it.next()).a.r();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.B = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.B = false;
            Iterator it = this.x.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((a01) it.next()).accept(new qm4(z, configuration));
            }
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        qe0 qe0VarA = kl7.a(pictureInPictureUiState);
        Iterator it = this.y.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(qe0VarA);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.m.n).iterator();
        while (it.hasNext()) {
            ((t62) it.next()).a.u();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.s.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        uu0 uu0Var;
        ms6 ms6Var = this.o;
        if (ms6Var == null && (uu0Var = (uu0) getLastNonConfigurationInstance()) != null) {
            ms6Var = uu0Var.a;
        }
        if (ms6Var == null) {
            return null;
        }
        uu0 uu0Var2 = new uu0();
        uu0Var2.a = ms6Var;
        return uu0Var2;
    }

    @Override // com.aibrowser.runtime.yu0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        rd3 rd3Var = this.k;
        if (rd3Var != null) {
            rd3Var.g(cd3.m);
        }
        super.onSaveInstanceState(bundle);
        this.n.H(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.u.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.z.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                et2.j("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ((x72) this.q.getValue()).a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.p.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.p.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.p.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.A) {
            return;
        }
        Iterator it = this.w.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(new rs3(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.B) {
            return;
        }
        Iterator it = this.x.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((a01) it.next()).accept(new qm4(z));
        }
    }
}
