package com.aibrowser.runtime;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oo8 {
    public static KeyguardManager a(Context context) {
        return c13.a(context);
    }

    public static boolean b(Context context) {
        KeyguardManager keyguardManagerA = c13.a(context);
        if (keyguardManagerA == null) {
            return false;
        }
        return c13.b(keyguardManagerA);
    }
}
