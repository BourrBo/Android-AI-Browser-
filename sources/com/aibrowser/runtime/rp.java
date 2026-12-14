package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rp implements Window.Callback {
    public final Window.Callback k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final /* synthetic */ wp o;

    public rp(wp wpVar, Window.Callback callback) {
        this.o = wpVar;
        if (callback != null) {
            this.k = callback;
        } else {
            lw.n("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.l = true;
            callback.onContentChanged();
        } finally {
            this.l = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.k.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.k.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        this.k.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.k.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.m;
        Window.Callback callback = this.k;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.o.v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        vp vpVar;
        boolean zH;
        gn3 gn3Var;
        boolean zPerformShortcut;
        if (!this.k.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            wp wpVar = this.o;
            wpVar.B();
            gv6 gv6Var = wpVar.x;
            if (gv6Var == null) {
                vpVar = wpVar.U;
                if (vpVar != null || !wpVar.H(vpVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (wpVar.U == null) {
                        vp vpVarA = wpVar.A(0);
                        wpVar.I(vpVarA, keyEvent);
                        zH = wpVar.H(vpVarA, keyEvent.getKeyCode(), keyEvent);
                        vpVarA.k = false;
                        if (zH) {
                        }
                    }
                    return false;
                }
                vp vpVar2 = wpVar.U;
                if (vpVar2 != null) {
                    vpVar2.l = true;
                    return true;
                }
            } else {
                fv6 fv6Var = gv6Var.i;
                if (fv6Var == null || (gn3Var = fv6Var.o) == null) {
                    zPerformShortcut = false;
                } else {
                    gn3Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = gn3Var.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    vpVar = wpVar.U;
                    if (vpVar != null) {
                        if (wpVar.U == null) {
                            vp vpVarA2 = wpVar.A(0);
                            wpVar.I(vpVarA2, keyEvent);
                            zH = wpVar.H(vpVarA2, keyEvent.getKeyCode(), keyEvent);
                            vpVarA2.k = false;
                            if (zH) {
                            }
                        }
                        return false;
                    }
                    if (wpVar.U == null) {
                        vp vpVarA3 = wpVar.A(0);
                        wpVar.I(vpVarA3, keyEvent);
                        zH = wpVar.H(vpVarA3, keyEvent.getKeyCode(), keyEvent);
                        vpVarA3.k = false;
                        if (zH) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.k.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.k.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.k.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.k.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.k.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.k.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.l) {
            this.k.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof gn3)) {
            return this.k.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.k.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.k.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.k.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            wp wpVar = this.o;
            wpVar.B();
            gv6 gv6Var = wpVar.x;
            if (gv6Var != null) {
                ArrayList arrayList = gv6Var.m;
                if (true != gv6Var.l) {
                    gv6Var.l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        zu3.c();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.n) {
            this.k.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        wp wpVar = this.o;
        if (i != 108) {
            if (i == 0) {
                vp vpVarA = wpVar.A(i);
                if (vpVarA.m) {
                    wpVar.t(vpVarA, false);
                    return;
                }
                return;
            }
            return;
        }
        wpVar.B();
        gv6 gv6Var = wpVar.x;
        if (gv6Var != null) {
            ArrayList arrayList = gv6Var.m;
            if (gv6Var.l) {
                gv6Var.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                zu3.c();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        this.k.onPointerCaptureChanged(z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        gn3 gn3Var = menu instanceof gn3 ? (gn3) menu : null;
        if (i == 0 && gn3Var == null) {
            return false;
        }
        if (gn3Var != null) {
            gn3Var.x = true;
        }
        boolean zOnPreparePanel = this.k.onPreparePanel(i, view, menu);
        if (gn3Var != null) {
            gn3Var.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        gn3 gn3Var = this.o.A(0).h;
        if (gn3Var != null) {
            d(list, gn3Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.k.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.k.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.k.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        wp wpVar = this.o;
        Context context = wpVar.u;
        if (i != 0) {
            return this.k.onWindowStartingActionMode(callback, i);
        }
        o oVar = new o(context, callback);
        p4 p4Var = wpVar.D;
        if (p4Var != null) {
            p4Var.b();
        }
        eh0 eh0Var = new eh0(wpVar, oVar);
        wpVar.B();
        gv6 gv6Var = wpVar.x;
        if (gv6Var != null) {
            fv6 fv6Var = gv6Var.i;
            if (fv6Var != null) {
                fv6Var.b();
            }
            gv6Var.c.setHideOnContentScrollEnabled(false);
            gv6Var.f.e();
            fv6 fv6Var2 = new fv6(gv6Var, gv6Var.f.getContext(), eh0Var);
            gn3 gn3Var = fv6Var2.o;
            gn3Var.w();
            try {
                boolean zE = ((o) fv6Var2.p.l).E(fv6Var2, gn3Var);
                gn3Var.v();
                if (zE) {
                    gv6Var.i = fv6Var2;
                    fv6Var2.j();
                    gv6Var.f.c(fv6Var2);
                    gv6Var.a(true);
                } else {
                    fv6Var2 = null;
                }
                wpVar.D = fv6Var2;
            } catch (Throwable th) {
                gn3Var.v();
                throw th;
            }
        }
        if (wpVar.D == null) {
            rs6 rs6Var = wpVar.H;
            if (rs6Var != null) {
                rs6Var.b();
            }
            p4 p4Var2 = wpVar.D;
            if (p4Var2 != null) {
                p4Var2.b();
            }
            if (wpVar.E == null) {
                if (wpVar.Q) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        f11 f11Var = new f11(context, 0);
                        f11Var.getTheme().setTo(themeNewTheme);
                        context = f11Var;
                    }
                    wpVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    wpVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    wpVar.F.setContentView(wpVar.E);
                    wpVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    wpVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    wpVar.F.setHeight(-2);
                    wpVar.G = new np(wpVar, (byte) 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) wpVar.J.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        wpVar.B();
                        gv6 gv6Var2 = wpVar.x;
                        Context contextB = gv6Var2 != null ? gv6Var2.b() : null;
                        if (contextB != null) {
                            context = contextB;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        wpVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (wpVar.E != null) {
                rs6 rs6Var2 = wpVar.H;
                if (rs6Var2 != null) {
                    rs6Var2.b();
                }
                wpVar.E.e();
                Context context2 = wpVar.E.getContext();
                ActionBarContextView actionBarContextView = wpVar.E;
                ux5 ux5Var = new ux5();
                ux5Var.n = context2;
                ux5Var.o = actionBarContextView;
                ux5Var.p = eh0Var;
                gn3 gn3Var2 = new gn3(actionBarContextView.getContext());
                gn3Var2.l = true;
                ux5Var.s = gn3Var2;
                gn3Var2.e = ux5Var;
                if (((o) eh0Var.l).E(ux5Var, gn3Var2)) {
                    ux5Var.j();
                    wpVar.E.c(ux5Var);
                    wpVar.D = ux5Var;
                    boolean z = wpVar.I && (viewGroup = wpVar.J) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = wpVar.E;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        rs6 rs6VarA = xr6.a(wpVar.E);
                        rs6VarA.a(1.0f);
                        wpVar.H = rs6VarA;
                        rs6VarA.d(new qp(wpVar, (byte) 1));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        wpVar.E.setVisibility(0);
                        if (wpVar.E.getParent() instanceof View) {
                            View view = (View) wpVar.E.getParent();
                            WeakHashMap weakHashMap = xr6.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (wpVar.F != null) {
                        wpVar.v.getDecorView().post(wpVar.G);
                    }
                } else {
                    wpVar.D = null;
                }
            }
            wpVar.K();
            wpVar.D = wpVar.D;
        }
        wpVar.K();
        p4 p4Var3 = wpVar.D;
        if (p4Var3 != null) {
            return oVar.v(p4Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.k.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
