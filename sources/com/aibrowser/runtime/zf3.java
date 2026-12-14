package com.aibrowser.runtime;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zf3 implements View.OnTouchListener {
    public final /* synthetic */ ag3 k;

    public zf3(ag3 ag3Var) {
        this.k = ag3Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ag3 ag3Var = this.k;
        wf3 wf3Var = ag3Var.A;
        Handler handler = ag3Var.E;
        fq fqVar = ag3Var.I;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && fqVar != null && fqVar.isShowing() && x >= 0 && x < fqVar.getWidth() && y >= 0 && y < fqVar.getHeight()) {
            handler.postDelayed(wf3Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(wf3Var);
        return false;
    }
}
