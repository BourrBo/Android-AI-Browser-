package com.aibrowser.runtime;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp1 extends cp1 implements Runnable {
    public final WeakReference k;

    public yp1(EditText editText) {
        this.k = new WeakReference(editText);
    }

    @Override // com.aibrowser.runtime.cp1
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.k.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zp1.a((EditText) this.k.get(), 1);
    }
}
