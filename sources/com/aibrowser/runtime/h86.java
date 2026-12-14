package com.aibrowser.runtime;

import android.content.ClipData;
import android.view.DragEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h86 implements hl1 {
    public final /* synthetic */ x76 k;
    public final /* synthetic */ y76 l;
    public final /* synthetic */ x76 m;
    public final /* synthetic */ x76 n;
    public final /* synthetic */ x76 o;
    public final /* synthetic */ x76 p;

    public h86(x76 x76Var, y76 y76Var, x76 x76Var2, x76 x76Var3, x76 x76Var4, x76 x76Var5) {
        this.k = x76Var;
        this.l = y76Var;
        this.m = x76Var2;
        this.n = x76Var3;
        this.o = x76Var4;
        this.p = x76Var5;
    }

    @Override // com.aibrowser.runtime.hl1
    public final void E0(al1 al1Var) {
        this.p.A(al1Var);
    }

    @Override // com.aibrowser.runtime.hl1
    public final void P0(al1 al1Var) {
        DragEvent dragEvent = al1Var.a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
        d86 d86Var = this.n.l;
        o53 o53VarB = d86Var.B.b();
        if (o53VarB != null && o53VarB.s()) {
            jFloatToRawIntBits = o53VarB.H(jFloatToRawIntBits);
        }
        int iD = d86Var.B.d(jFloatToRawIntBits, true);
        if (iD >= 0) {
            d86Var.A.j(fo2.d(iD, iD));
        }
        d86Var.C.C(kd2.k, jFloatToRawIntBits);
    }

    @Override // com.aibrowser.runtime.hl1
    public final void W(al1 al1Var) {
        this.o.A(al1Var);
    }

    @Override // com.aibrowser.runtime.hl1
    public final boolean s0(al1 al1Var) {
        String string;
        this.k.A(al1Var);
        DragEvent dragEvent = al1Var.a;
        ClipData clipData = dragEvent.getClipData();
        dragEvent.getClipDescription();
        d86 d86Var = this.l.l;
        d86Var.i1();
        d86Var.C.b();
        int itemCount = clipData.getItemCount();
        boolean z = false;
        for (int i = 0; i < itemCount; i++) {
            z = z || clipData.getItemAt(i).getText() != null;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            int itemCount2 = clipData.getItemCount();
            boolean z2 = false;
            for (int i2 = 0; i2 < itemCount2; i2++) {
                CharSequence text = clipData.getItemAt(i2).getText();
                if (text != null) {
                    if (z2) {
                        sb.append("\n");
                    }
                    sb.append(text);
                    z2 = true;
                }
            }
            string = sb.toString();
        } else {
            string = null;
        }
        ms7.a(d86Var);
        if (string != null) {
            bg6.h(d86Var.A, string, false, false, 30);
        }
        return true;
    }

    @Override // com.aibrowser.runtime.hl1
    public final void w(al1 al1Var) {
        this.m.A(al1Var);
    }

    @Override // com.aibrowser.runtime.hl1
    public final void L(al1 al1Var) {
    }
}
