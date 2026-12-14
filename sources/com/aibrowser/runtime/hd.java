package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hd implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ sd l;

    public /* synthetic */ hd(sd sdVar, byte b) {
        this.k = b;
        this.l = sdVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        sd sdVar = this.l;
        switch (b) {
            case 0:
                z72 z72Var = (z72) obj;
                Handler handler = sdVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    z72Var.a();
                } else {
                    Handler handler2 = sdVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new ed(z72Var, (byte) 0));
                    }
                }
                return nm6Var;
            case 1:
                ((k32) sdVar.getFocusOwner()).g(((x22) obj).d(), false);
                return nm6Var;
            case 2:
                return sdVar.getSavedStateRegistry();
            case 3:
                return Boolean.valueOf(sdVar.getScrollCaptureInProgress());
            case 4:
                return sdVar.getInputModeManager();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return sdVar.getTextInputService();
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return sdVar.getSoftwareKeyboardController();
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return sdVar.getTextToolbar();
            default:
                return sdVar.getPointerIconService();
        }
    }
}
