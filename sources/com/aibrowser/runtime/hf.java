package com.aibrowser.runtime;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hf implements View.OnDragListener, dl1 {
    public final fl1 a = new fl1(null, 3);
    public final gx b = new gx(0);
    public final gf c = new gf(this);

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        al1 al1Var = new al1(dragEvent);
        int action = dragEvent.getAction();
        gx gxVar = this.b;
        fl1 fl1Var = this.a;
        switch (action) {
            case 1:
                i15 i15Var = new i15();
                gg8.c(fl1Var, new p6((Object) al1Var, (Object) fl1Var, (Object) i15Var, (byte) 15));
                boolean z = i15Var.k;
                xw xwVar = new xw(gxVar);
                while (xwVar.hasNext()) {
                    ((hl1) xwVar.next()).L(al1Var);
                }
                return z;
            case 2:
                fl1Var.P0(al1Var);
                return false;
            case 3:
                return fl1Var.s0(al1Var);
            case 4:
                fl1Var.E0(al1Var);
                gxVar.clear();
                return false;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                fl1Var.w(al1Var);
                return false;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                fl1Var.W(al1Var);
                return false;
            default:
                return false;
        }
    }
}
