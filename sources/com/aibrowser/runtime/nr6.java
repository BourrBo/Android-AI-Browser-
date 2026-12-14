package com.aibrowser.runtime;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nr6 {
    public final int a;
    public final Class b;
    public final byte c;
    public final byte d;
    public final /* synthetic */ byte e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nr6(byte b) {
        this(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
        this.e = b;
        switch (b) {
            case 1:
                this(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
                break;
            case 2:
                this(R.id.tag_state_description, CharSequence.class, 64, 30);
                break;
            case 3:
                this(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
                break;
            default:
                break;
        }
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.c) {
            Object tag = view.getTag(this.a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (this.e) {
            case 0:
                return Boolean.valueOf(tr6.c(view));
            case 1:
                return tr6.a(view);
            case 2:
                return vr6.b(view);
            default:
                return Boolean.valueOf(tr6.b(view));
        }
    }

    public final void b(View view, CharSequence charSequence) {
        t2 t2Var;
        if (Build.VERSION.SDK_INT >= this.c) {
            tr6.d(view, charSequence);
            return;
        }
        if (TextUtils.equals((CharSequence) a(view), charSequence)) {
            return;
        }
        WeakHashMap weakHashMap = xr6.a;
        View.AccessibilityDelegate accessibilityDelegateA = ur6.a(view);
        if (accessibilityDelegateA == null) {
            t2Var = null;
        } else {
            t2Var = accessibilityDelegateA instanceof s2 ? ((s2) accessibilityDelegateA).a : new t2(accessibilityDelegateA);
        }
        if (t2Var == null) {
            t2Var = new t2();
        }
        xr6.e(view, t2Var);
        view.setTag(this.a, charSequence);
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = ((CharSequence) new nr6((byte) 1).a(view)) != null && view.isShown() && view.getWindowVisibility() == 0;
            int accessibilityLiveRegion = view.getAccessibilityLiveRegion();
            byte b = this.d;
            if (accessibilityLiveRegion != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(b);
                if (z) {
                    accessibilityEventObtain.getText().add((CharSequence) new nr6((byte) 1).a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (b != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, b);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(b);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add((CharSequence) new nr6((byte) 1).a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nr6(int i, Class cls, int i2, int i3) {
        this.a = i;
        this.b = cls;
        this.d = i2;
        this.c = i3;
    }
}
