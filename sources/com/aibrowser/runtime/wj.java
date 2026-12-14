package com.aibrowser.runtime;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wj implements as6 {
    public final ViewConfiguration a;

    public wj(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // com.aibrowser.runtime.as6
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // com.aibrowser.runtime.as6
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // com.aibrowser.runtime.as6
    public final float c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return k78.b(this.a);
        }
        return 2.0f;
    }

    @Override // com.aibrowser.runtime.as6
    public final float e() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // com.aibrowser.runtime.as6
    public final float f() {
        return this.a.getScaledTouchSlop();
    }

    @Override // com.aibrowser.runtime.as6
    public final float g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return k78.a(this.a);
        }
        return 16.0f;
    }
}
