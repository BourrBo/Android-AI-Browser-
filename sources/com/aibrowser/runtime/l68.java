package com.aibrowser.runtime;

import android.content.ClipboardManager;
import android.view.InputDevice;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l68 {
    public static final ClipboardManager a(fr0 fr0Var) {
        if (fr0Var instanceof yc) {
            return ((zc) ((yc) fr0Var)).a.a();
        }
        lw.e(ps4.k("Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received ", f35.a.b(fr0Var.getClass()).q()));
        return null;
    }

    public static final boolean b(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        return (device == null || device.isVirtual() || device.getKeyboardType() != 2 || (keyEvent.getFlags() & 2) == 2) ? false : true;
    }

    public static final boolean c(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }
}
