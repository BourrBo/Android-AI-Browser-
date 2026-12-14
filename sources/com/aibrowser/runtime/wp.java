package com.aibrowser.runtime;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wp extends mp implements en3, LayoutInflater.Factory2 {
    public static final tr5 p0 = new tr5(0);
    public static final int[] q0 = {R.attr.windowBackground};
    public static final boolean r0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarOverlayLayout A;
    public op B;
    public pp C;
    public p4 D;
    public ActionBarContextView E;
    public PopupWindow F;
    public np G;
    public boolean I;
    public ViewGroup J;
    public TextView K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public vp[] T;
    public vp U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public Configuration Z;
    public final int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public sp e0;
    public sp f0;
    public boolean g0;
    public int h0;
    public boolean j0;
    public Rect k0;
    public Rect l0;
    public ir m0;
    public OnBackInvokedDispatcher n0;
    public lo o0;
    public final Object t;
    public final Context u;
    public Window v;
    public rp w;
    public gv6 x;
    public d26 y;
    public CharSequence z;
    public rs6 H = null;
    public final np i0 = new np(this, (byte) 0);

    public wp(Context context, Window window, fp fpVar, Object obj) {
        ap apVar = null;
        this.a0 = -100;
        this.u = context;
        this.t = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof ap)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    apVar = (ap) context;
                    break;
                }
            }
            if (apVar != null) {
                this.a0 = ((wp) apVar.l()).a0;
            }
        }
        if (this.a0 == -100) {
            String name = this.t.getClass().getName();
            tr5 tr5Var = p0;
            Integer num = (Integer) tr5Var.get(name);
            if (num != null) {
                this.a0 = num.intValue();
                tr5Var.remove(this.t.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        yp.c();
    }

    public static rh3 q(Context context) {
        rh3 rh3Var;
        rh3 rh3Var2;
        if (Build.VERSION.SDK_INT >= 33 || (rh3Var = mp.m) == null) {
            return null;
        }
        rh3 rh3VarA = rh3.a(context.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags());
        if (rh3Var.a.a.isEmpty()) {
            rh3Var2 = rh3.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < rh3VarA.c() + rh3Var.c()) {
                Locale localeB = i < rh3Var.c() ? rh3Var.b(i) : rh3VarA.b(i - rh3Var.c());
                if (localeB != null) {
                    linkedHashSet.add(localeB);
                }
                i++;
            }
            rh3Var2 = new rh3(new sh3(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return rh3Var2.a.a.isEmpty() ? rh3VarA : rh3Var2;
    }

    public static Configuration u(Context context, int i, rh3 rh3Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (rh3Var != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(rh3Var.a.a.toLanguageTags()));
        }
        return configuration2;
    }

    public final vp A(int i) {
        vp[] vpVarArr = this.T;
        if (vpVarArr == null || vpVarArr.length <= i) {
            vp[] vpVarArr2 = new vp[i + 1];
            if (vpVarArr != null) {
                System.arraycopy(vpVarArr, 0, vpVarArr2, 0, vpVarArr.length);
            }
            this.T = vpVarArr2;
            vpVarArr = vpVarArr2;
        }
        vp vpVar = vpVarArr[i];
        if (vpVar != null) {
            return vpVar;
        }
        vp vpVar2 = new vp();
        vpVar2.a = i;
        vpVar2.n = false;
        vpVarArr[i] = vpVar2;
        return vpVar2;
    }

    public final void B() {
        gv6 gv6Var;
        x();
        if (this.N && (gv6Var = this.x) == null) {
            Object obj = this.t;
            if (obj instanceof Activity) {
                gv6Var = new gv6((Activity) obj, this.O);
                this.x = gv6Var;
            } else if (obj instanceof Dialog) {
                gv6Var = new gv6((Dialog) obj);
                this.x = gv6Var;
            }
            if (gv6Var != null) {
                gv6Var.d(this.j0);
            }
        }
    }

    public final void C(int i) {
        this.h0 = (1 << i) | this.h0;
        if (this.g0) {
            return;
        }
        View decorView = this.v.getDecorView();
        WeakHashMap weakHashMap = xr6.a;
        decorView.postOnAnimation(this.i0);
        this.g0 = true;
    }

    public final int D(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            lw.r("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        sp spVar = this.f0;
                        if (spVar == null) {
                            spVar = new sp(this, context);
                            this.f0 = spVar;
                        }
                        return spVar.g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return z(context).g();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean E() {
        v91 v91Var;
        oe6 oe6Var;
        boolean z = this.V;
        this.V = false;
        vp vpVarA = A(0);
        if (!vpVarA.m) {
            p4 p4Var = this.D;
            if (p4Var != null) {
                p4Var.b();
                return true;
            }
            B();
            gv6 gv6Var = this.x;
            if (gv6Var == null || (v91Var = gv6Var.e) == null || (oe6Var = ((ye6) v91Var).a.V) == null || oe6Var.l == null) {
                return false;
            }
            oe6 oe6Var2 = ((ye6) v91Var).a.V;
            mn3 mn3Var = oe6Var2 == null ? null : oe6Var2.l;
            if (mn3Var != null) {
                mn3Var.collapseActionView();
            }
        } else if (!z) {
            t(vpVarA, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // com.aibrowser.runtime.en3
    public final boolean F(gn3 gn3Var, MenuItem menuItem) {
        vp vpVar;
        Window.Callback callback = this.v.getCallback();
        if (callback != null && !this.Y) {
            gn3 gn3VarK = gn3Var.k();
            vp[] vpVarArr = this.T;
            int length = vpVarArr != null ? vpVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                vpVar = vpVarArr[i];
                if (vpVar != null && vpVar.h == gn3VarK) {
                    if (vpVar != null) {
                        return callback.onMenuItemSelected(vpVar.a, menuItem);
                    }
                }
            }
            vpVar = null;
            if (vpVar != null) {
                return callback.onMenuItemSelected(vpVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016f, code lost:
    
        if (r6.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(com.aibrowser.runtime.vp r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.wp.G(com.aibrowser.runtime.vp, android.view.KeyEvent):void");
    }

    public final boolean H(vp vpVar, int i, KeyEvent keyEvent) {
        gn3 gn3Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((vpVar.k || I(vpVar, keyEvent)) && (gn3Var = vpVar.h) != null) {
            return gn3Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ce A[PHI: r6
  0x00ce: PHI (r6v2 com.aibrowser.runtime.gn3) = (r6v1 com.aibrowser.runtime.gn3), (r6v8 com.aibrowser.runtime.gn3) binds: [B:31:0x004c, B:57:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0109  */
    public final boolean I(vp vpVar, KeyEvent keyEvent) {
        gn3 gn3Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        op opVar;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.Y) {
            boolean z = vpVar.k;
            int i = vpVar.a;
            if (z) {
                return true;
            }
            vp vpVar2 = this.U;
            if (vpVar2 != null && vpVar2 != vpVar) {
                t(vpVar2, false);
            }
            Window.Callback callback = this.v.getCallback();
            if (callback != null) {
                vpVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.A) != null) {
                actionBarOverlayLayout4.j();
                ((ye6) actionBarOverlayLayout4.o).l = true;
            }
            if (vpVar.g == null) {
                gn3 gn3Var2 = vpVar.h;
                if (gn3Var2 == null || vpVar.o) {
                    if (gn3Var2 == null) {
                        Context context = this.u;
                        if ((i == 0 || i == 108) && this.A != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.google.ai.edge.litertlm.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.google.ai.edge.litertlm.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.google.ai.edge.litertlm.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                f11 f11Var = new f11(context, 0);
                                f11Var.getTheme().setTo(themeNewTheme);
                                context = f11Var;
                            }
                        }
                        gn3 gn3Var3 = new gn3(context);
                        gn3Var3.e = this;
                        gn3 gn3Var4 = vpVar.h;
                        if (gn3Var3 != gn3Var4) {
                            if (gn3Var4 != null) {
                                gn3Var4.r(vpVar.i);
                            }
                            vpVar.h = gn3Var3;
                            uf3 uf3Var = vpVar.i;
                            if (uf3Var != null) {
                                gn3Var3.b(uf3Var, gn3Var3.a);
                            }
                        }
                        gn3Var2 = vpVar.h;
                        if (gn3Var2 != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.A) != null) {
                                opVar = this.B;
                                if (opVar == null) {
                                    opVar = new op(this);
                                    this.B = opVar;
                                }
                                actionBarOverlayLayout2.l(gn3Var2, opVar);
                            }
                            vpVar.h.w();
                            if (callback.onCreatePanelMenu(i, vpVar.h)) {
                                vpVar.o = false;
                            } else {
                                gn3Var = vpVar.h;
                                if (gn3Var != null) {
                                    if (gn3Var != null) {
                                        gn3Var.r(vpVar.i);
                                    }
                                    vpVar.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.A) != null) {
                                    actionBarOverlayLayout.l(null, this.B);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            opVar = this.B;
                            if (opVar == null) {
                                opVar = new op(this);
                                this.B = opVar;
                            }
                            actionBarOverlayLayout2.l(gn3Var2, opVar);
                        }
                        vpVar.h.w();
                        if (callback.onCreatePanelMenu(i, vpVar.h)) {
                            gn3Var = vpVar.h;
                            if (gn3Var != null) {
                                if (gn3Var != null) {
                                    gn3Var.r(vpVar.i);
                                }
                                vpVar.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.l(null, this.B);
                            }
                        } else {
                            vpVar.o = false;
                        }
                    }
                }
                vpVar.h.w();
                Bundle bundle = vpVar.p;
                if (bundle != null) {
                    vpVar.h.s(bundle);
                    vpVar.p = null;
                }
                if (!callback.onPreparePanel(0, vpVar.g, vpVar.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.A) != null) {
                        actionBarOverlayLayout3.l(null, this.B);
                    }
                    vpVar.h.v();
                    return false;
                }
                vpVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                vpVar.h.v();
            }
            vpVar.k = true;
            vpVar.l = false;
            this.U = vpVar;
            return true;
        }
        return false;
    }

    public final void J() {
        if (this.I) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void K() {
        lo loVar;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.n0 != null && (A(0).m || this.D != null)) {
                z = true;
            }
            if (z && this.o0 == null) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.n0;
                lo loVar2 = new lo(this, (byte) 1);
                b5.g(onBackInvokedDispatcher).registerOnBackInvokedCallback(1000000, loVar2);
                this.o0 = loVar2;
                return;
            }
            if (z || (loVar = this.o0) == null) {
                return;
            }
            b5.g(this.n0).unregisterOnBackInvokedCallback(b5.d(loVar));
            this.o0 = null;
        }
    }

    @Override // com.aibrowser.runtime.mp
    public final void c() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.u);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof wp) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // com.aibrowser.runtime.mp
    public final void e() {
        String strC;
        this.W = true;
        o(false, true);
        y();
        Object obj = this.t;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = zr8.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                gv6 gv6Var = this.x;
                if (gv6Var == null) {
                    this.j0 = true;
                } else {
                    gv6Var.d(true);
                }
            }
            synchronized (mp.r) {
                mp.g(this);
                mp.q.add(new WeakReference(this));
            }
        }
        this.Z = new Configuration(this.u.getResources().getConfiguration());
        this.X = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // com.aibrowser.runtime.mp
    public final void f() {
        if (this.t instanceof Activity) {
            synchronized (mp.r) {
                mp.g(this);
            }
        }
        if (this.g0) {
            this.v.getDecorView().removeCallbacks(this.i0);
        }
        this.Y = true;
        if (this.a0 != -100) {
            Object obj = this.t;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                p0.put(this.t.getClass().getName(), Integer.valueOf(this.a0));
            } else {
                p0.remove(this.t.getClass().getName());
            }
        } else {
            p0.remove(this.t.getClass().getName());
        }
        sp spVar = this.e0;
        if (spVar != null) {
            spVar.d();
        }
        sp spVar2 = this.f0;
        if (spVar2 != null) {
            spVar2.d();
        }
    }

    @Override // com.aibrowser.runtime.mp
    public final boolean h(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.R && i == 108) {
            return false;
        }
        if (this.N && i == 1) {
            this.N = false;
        }
        if (i == 1) {
            J();
            this.R = true;
            return true;
        }
        if (i == 2) {
            J();
            this.L = true;
            return true;
        }
        if (i == 5) {
            J();
            this.M = true;
            return true;
        }
        if (i == 10) {
            J();
            this.P = true;
            return true;
        }
        if (i == 108) {
            J();
            this.N = true;
            return true;
        }
        if (i != 109) {
            return this.v.requestFeature(i);
        }
        J();
        this.O = true;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.j() != false) goto L20;
     */
    @Override // com.aibrowser.runtime.en3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.aibrowser.runtime.gn3 r6) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.wp.i(com.aibrowser.runtime.gn3):void");
    }

    @Override // com.aibrowser.runtime.mp
    public final void j(int i) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.u).inflate(i, viewGroup);
        this.w.a(this.v.getCallback());
    }

    @Override // com.aibrowser.runtime.mp
    public final void k(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.w.a(this.v.getCallback());
    }

    @Override // com.aibrowser.runtime.mp
    public final void l(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.J.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.w.a(this.v.getCallback());
    }

    @Override // com.aibrowser.runtime.mp
    public final void m(CharSequence charSequence) {
        this.z = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.A;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        gv6 gv6Var = this.x;
        if (gv6Var == null) {
            TextView textView = this.K;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        ye6 ye6Var = (ye6) gv6Var.e;
        if (ye6Var.g) {
            return;
        }
        Toolbar toolbar = ye6Var.a;
        ye6Var.h = charSequence;
        if ((ye6Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (ye6Var.g) {
                xr6.f(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.Y) {
            return false;
        }
        int i2 = this.a0;
        if (i2 == -100) {
            i2 = mp.l;
        }
        Context context = this.u;
        int iD = D(context, i2);
        rh3 rh3VarQ = Build.VERSION.SDK_INT < 33 ? q(context) : null;
        if (!z2 && rh3VarQ != null) {
            rh3VarQ = rh3.a(context.getResources().getConfiguration().getLocales().toLanguageTags());
        }
        Configuration configurationU = u(context, iD, rh3VarQ, null, false);
        boolean z4 = this.d0;
        boolean z5 = true;
        Object obj = this.t;
        if (z4 || !(obj instanceof Activity)) {
            this.d0 = true;
            i = this.c0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.c0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.c0 = 0;
                }
                this.d0 = true;
                i = this.c0;
            }
        }
        Configuration configuration = this.Z;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationU.uiMode & 48;
        rh3 rh3VarA = rh3.a(configuration.getLocales().toLanguageTags());
        rh3 rh3VarA2 = rh3VarQ == null ? null : rh3.a(configurationU.getLocales().toLanguageTags());
        int i5 = i3 != i4 ? 512 : 0;
        if (rh3VarA2 != null && !rh3VarA.equals(rh3VarA2)) {
            i5 |= 8196;
        }
        if (((~i) & i5) != 0 && z && this.W && ((r0 || this.X) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i5 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationU.getLayoutDirection());
                }
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i5 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i5 & i) == i5;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
            if (rh3VarA2 != null) {
                configuration2.setLocales(LocaleList.forLanguageTags(rh3VarA2.a.a.toLanguageTags()));
            }
            resources.updateConfiguration(configuration2, null);
            int i6 = this.b0;
            if (i6 != 0) {
                context.setTheme(i6);
                context.getTheme().applyStyle(this.b0, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof od3) {
                    if (((od3) activity2).m().i.compareTo(cd3.m) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                        this.v.getDecorView().dispatchConfigurationChanged(configuration2);
                    }
                } else if (this.X && !this.Y) {
                    activity2.onConfigurationChanged(configuration2);
                    this.v.getDecorView().dispatchConfigurationChanged(configuration2);
                }
            }
        }
        if (rh3VarA2 != null) {
            LocaleList.setDefault(LocaleList.forLanguageTags(rh3.a(context.getResources().getConfiguration().getLocales().toLanguageTags()).a.a.toLanguageTags()));
        }
        if (i2 == 0) {
            z(context).n();
        } else {
            sp spVar = this.e0;
            if (spVar != null) {
                spVar.d();
            }
        }
        sp spVar2 = this.f0;
        if (i2 == 3) {
            if (spVar2 == null) {
                spVar2 = new sp(this, context);
                this.f0 = spVar2;
            }
            spVar2.n();
        } else if (spVar2 != null) {
            spVar2.d();
        }
        return z5;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View hqVar;
        ir irVar = this.m0;
        View view2 = null;
        if (irVar == null) {
            int[] iArr = jy4.j;
            Context context2 = this.u;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                irVar = new ir();
                this.m0 = irVar;
            } else {
                try {
                    irVar = (ir) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.m0 = irVar;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    irVar = new ir();
                    this.m0 = irVar;
                }
            }
        }
        irVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, jy4.x, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context f11Var = (resourceId == 0 || ((context instanceof f11) && ((f11) context).a == resourceId)) ? context : new f11(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                hqVar = new hq(f11Var, attributeSet);
                break;
            case 1:
                hqVar = new hp(f11Var, attributeSet);
                break;
            case 2:
                hqVar = new eq(f11Var, attributeSet);
                break;
            case 3:
                hqVar = new cr(f11Var, attributeSet);
                break;
            case 4:
                hqVar = new cq(f11Var, attributeSet, com.google.ai.edge.litertlm.R.attr.imageButtonStyle);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                hqVar = new iq(f11Var, attributeSet);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                hqVar = new tq(f11Var, attributeSet);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                hqVar = new gq(f11Var, attributeSet);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                hqVar = new gr(f11Var, attributeSet);
                break;
            case lo8.a /* 9 */:
                hqVar = new dq(f11Var, attributeSet, 0);
                break;
            case lo8.b /* 10 */:
                hqVar = new bp(f11Var, attributeSet);
                break;
            case 11:
                hqVar = new gp(f11Var, attributeSet);
                break;
            case lo8.c /* 12 */:
                hqVar = new aq(f11Var, attributeSet);
                break;
            case 13:
                hqVar = new ep(f11Var, attributeSet);
                break;
            default:
                hqVar = null;
                break;
        }
        if (hqVar == null && context != f11Var) {
            Object[] objArr = irVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = f11Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i = 0;
                    while (true) {
                        String[] strArr = ir.d;
                        if (i < 3) {
                            View viewA = irVar.a(f11Var, str, strArr[i]);
                            if (viewA != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewA;
                            } else {
                                i++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewA2 = irVar.a(f11Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewA2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            hqVar = view2;
        }
        if (hqVar != null) {
            Context context3 = hqVar.getContext();
            if ((context3 instanceof ContextWrapper) && hqVar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, ir.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    hqVar.setOnClickListener(new hr(hqVar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return hqVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    public final void p(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        lo loVar;
        int resourceId;
        if (this.v != null) {
            lw.r("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof rp) {
            lw.r("AppCompat has already installed itself into the Window");
            return;
        }
        rp rpVar = new rp(this, callback);
        this.w = rpVar;
        window.setCallback(rpVar);
        Context context = this.u;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, q0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            yp ypVarA = yp.a();
            synchronized (ypVarA) {
                drawableE = ypVarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.v = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.n0) != null) {
            return;
        }
        Object obj = this.t;
        if (onBackInvokedDispatcher != null && (loVar = this.o0) != null) {
            b5.g(onBackInvokedDispatcher).unregisterOnBackInvokedCallback(b5.d(loVar));
            this.o0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.n0 = activity.getOnBackInvokedDispatcher();
            } else {
                this.n0 = null;
            }
        } else {
            this.n0 = null;
        }
        K();
    }

    public final void r(int i, vp vpVar, gn3 gn3Var) {
        if (gn3Var == null) {
            if (vpVar == null && i >= 0) {
                vp[] vpVarArr = this.T;
                if (i < vpVarArr.length) {
                    vpVar = vpVarArr[i];
                }
            }
            if (vpVar != null) {
                gn3Var = vpVar.h;
            }
        }
        if ((vpVar == null || vpVar.m) && !this.Y) {
            rp rpVar = this.w;
            Window.Callback callback = this.v.getCallback();
            rpVar.getClass();
            try {
                rpVar.n = true;
                callback.onPanelClosed(i, gn3Var);
            } finally {
                rpVar.n = false;
            }
        }
    }

    public final void s(gn3 gn3Var) {
        l4 l4Var;
        if (this.S) {
            return;
        }
        this.S = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.A;
        actionBarOverlayLayout.j();
        ActionMenuView actionMenuView = ((ye6) actionBarOverlayLayout.o).a.k;
        if (actionMenuView != null && (l4Var = actionMenuView.D) != null) {
            l4Var.h();
            h4 h4Var = l4Var.D;
            if (h4Var != null && h4Var.b()) {
                h4Var.i.dismiss();
            }
        }
        Window.Callback callback = this.v.getCallback();
        if (callback != null && !this.Y) {
            callback.onPanelClosed(108, gn3Var);
        }
        this.S = false;
    }

    public final void t(vp vpVar, boolean z) {
        up upVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        l4 l4Var;
        if (z && vpVar.a == 0 && (actionBarOverlayLayout = this.A) != null) {
            actionBarOverlayLayout.j();
            ActionMenuView actionMenuView = ((ye6) actionBarOverlayLayout.o).a.k;
            if (actionMenuView != null && (l4Var = actionMenuView.D) != null && l4Var.j()) {
                s(vpVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.u.getSystemService("window");
        if (windowManager != null && vpVar.m && (upVar = vpVar.e) != null) {
            windowManager.removeView(upVar);
            if (z) {
                r(vpVar.a, vpVar, null);
            }
        }
        vpVar.k = false;
        vpVar.l = false;
        vpVar.m = false;
        vpVar.f = null;
        vpVar.n = true;
        if (this.U == vpVar) {
            this.U = null;
        }
        if (vpVar.a == 0) {
            K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public final boolean v(KeyEvent keyEvent) {
        int keyCode;
        vp vpVarA;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean z2;
        boolean zI;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        l4 l4Var;
        l4 l4Var2;
        l4 l4Var3;
        vp vpVarA2;
        Object obj = this.t;
        if (((obj instanceof p03) || (obj instanceof pa)) && this.v.getDecorView() != null) {
            WeakHashMap weakHashMap = xr6.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            rp rpVar = this.w;
            Window.Callback callback = this.v.getCallback();
            rpVar.getClass();
            try {
                rpVar.m = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                rpVar.m = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.V = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                vpVarA2 = A(0);
                                if (!vpVarA2.m) {
                                    I(vpVarA2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.D == null) {
                                vpVarA = A(0);
                                actionBarOverlayLayout = this.A;
                                context = this.u;
                                if (actionBarOverlayLayout != null) {
                                    actionBarOverlayLayout.j();
                                    toolbar = ((ye6) actionBarOverlayLayout.o).a;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.k) == null || !actionMenuView.C || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = vpVarA.m;
                                        if (!z || vpVarA.l) {
                                            t(vpVarA, true);
                                            z2 = z;
                                        } else {
                                            if (vpVarA.k) {
                                                if (vpVarA.o) {
                                                    vpVarA.k = false;
                                                    zI = I(vpVarA, keyEvent);
                                                } else {
                                                    zI = true;
                                                }
                                                if (zI) {
                                                    G(vpVarA, keyEvent);
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.A;
                                        actionBarOverlayLayout2.j();
                                        ActionMenuView actionMenuView2 = ((ye6) actionBarOverlayLayout2.o).a.k;
                                        if (actionMenuView2 == null || (l4Var2 = actionMenuView2.D) == null || !l4Var2.j()) {
                                            if (!this.Y && I(vpVarA, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.A;
                                                actionBarOverlayLayout3.j();
                                                ActionMenuView actionMenuView3 = ((ye6) actionBarOverlayLayout3.o).a.k;
                                                if (actionMenuView3 != null && (l4Var = actionMenuView3.D) != null && l4Var.l()) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = this.A;
                                            actionBarOverlayLayout4.j();
                                            ActionMenuView actionMenuView4 = ((ye6) actionBarOverlayLayout4.o).a.k;
                                            if (actionMenuView4 == null || (l4Var3 = actionMenuView4.D) == null || !l4Var3.h()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = vpVarA.m;
                                    if (z) {
                                    }
                                    t(vpVarA, true);
                                    z2 = z;
                                }
                                if (z2) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (E()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                rpVar.m = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.V = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        vpVarA2 = A(0);
                        if (!vpVarA2.m) {
                            I(vpVarA2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.D == null) {
                        vpVarA = A(0);
                        actionBarOverlayLayout = this.A;
                        context = this.u;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.j();
                            toolbar = ((ye6) actionBarOverlayLayout.o).a;
                            if (toolbar.getVisibility() == 0) {
                                z = vpVarA.m;
                                if (z) {
                                }
                                t(vpVarA, true);
                                z2 = z;
                            } else {
                                z = vpVarA.m;
                                if (z) {
                                }
                                t(vpVarA, true);
                                z2 = z;
                            }
                        } else {
                            z = vpVarA.m;
                            if (z) {
                            }
                            t(vpVarA, true);
                            z2 = z;
                        }
                        if (z2) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (E()) {
                return false;
            }
        }
        return true;
    }

    public final void w(int i) {
        vp vpVarA = A(i);
        if (vpVarA.h != null) {
            Bundle bundle = new Bundle();
            vpVarA.h.t(bundle);
            if (bundle.size() > 0) {
                vpVarA.p = bundle;
            }
            vpVarA.h.w();
            vpVarA.h.clear();
        }
        vpVarA.o = true;
        vpVarA.n = true;
        if ((i == 108 || i == 0) && this.A != null) {
            vp vpVarA2 = A(0);
            vpVarA2.k = false;
            I(vpVarA2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.I) {
            return;
        }
        Context context = this.u;
        int[] iArr = jy4.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            lw.r("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.Q = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.v.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.R) {
            viewGroup = this.P ? (ViewGroup) layoutInflaterFrom.inflate(com.google.ai.edge.litertlm.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.google.ai.edge.litertlm.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.Q) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.google.ai.edge.litertlm.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.O = false;
            this.N = false;
        } else if (this.N) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.google.ai.edge.litertlm.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new f11(context, typedValue.resourceId) : context).inflate(com.google.ai.edge.litertlm.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.google.ai.edge.litertlm.R.id.decor_content_parent);
            this.A = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.v.getCallback());
            if (this.O) {
                this.A.d(109);
            }
            if (this.L) {
                this.A.d(2);
            }
            if (this.M) {
                this.A.d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.N + ", windowActionBarOverlay: " + this.O + ", android:windowIsFloating: " + this.Q + ", windowActionModeOverlay: " + this.P + ", windowNoTitle: " + this.R + " }");
        }
        op opVar = new op(this);
        WeakHashMap weakHashMap = xr6.a;
        rr6.c(viewGroup, opVar);
        if (this.A == null) {
            this.K = (TextView) viewGroup.findViewById(com.google.ai.edge.litertlm.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.google.ai.edge.litertlm.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.v.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.v.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new pp(this));
        this.J = viewGroup;
        Object obj = this.t;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.z;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.A;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                gv6 gv6Var = this.x;
                if (gv6Var != null) {
                    ye6 ye6Var = (ye6) gv6Var.e;
                    if (!ye6Var.g) {
                        Toolbar toolbar = ye6Var.a;
                        ye6Var.h = title;
                        if ((ye6Var.b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (ye6Var.g) {
                                xr6.f(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.K;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.J.findViewById(R.id.content);
        View decorView = this.v.getDecorView();
        contentFrameLayout2.q.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.I = true;
        vp vpVarA = A(0);
        if (this.Y || vpVarA.h != null) {
            return;
        }
        C(108);
    }

    public final void y() {
        if (this.v == null) {
            Object obj = this.t;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.v != null) {
            return;
        }
        lw.r("We have not been given a Window");
    }

    public final v2 z(Context context) {
        sp spVar = this.e0;
        if (spVar == null) {
            os5 os5Var = os5.d;
            if (os5Var == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                os5Var = new os5();
                os5Var.c = new hi6();
                os5Var.a = applicationContext;
                os5Var.b = locationManager;
                os5.d = os5Var;
            }
            spVar = new sp(this, os5Var);
            this.e0 = spVar;
        }
        return spVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
