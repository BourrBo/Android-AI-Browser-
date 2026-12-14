package com.aibrowser.runtime;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho4 {
    public static final zn1 a = new zn1(new ol3((byte) 8), (byte) 1);
    public static final go4 b = new go4();

    public static final void a(k66 k66Var, Context context, boolean z, CharSequence charSequence, zb6 zb6Var, fo4 fo4Var, k82 k82Var) {
        if (charSequence == null || zb6Var == null || fo4Var == null) {
            k82Var.A(k66Var);
            if (charSequence == null || zb6Var == null) {
                return;
            }
            cm7.a(k66Var, context, z, charSequence, zb6Var.a);
            return;
        }
        long j = zb6Var.a;
        Object obj = fo4Var.h;
        bv3 bv3Var = fo4Var.e;
        j66 j66Var = null;
        if (bv3Var.g()) {
            j66 j66Var2 = (j66) fo4Var.g.getValue();
            if (j66Var2 == null || !zb6.c(j, j66Var2.b()) || !qp2.o(charSequence, j66Var2.c())) {
                j66Var2 = null;
            }
            bv3Var.b(null);
            j66Var = j66Var2;
        }
        if (j66Var == null) {
            k82Var.A(k66Var);
        } else {
            TextClassification textClassificationD = j66Var.d();
            if (!textClassificationD.getActions().isEmpty()) {
                z58.c(k66Var, obj, textClassificationD, 0, (Drawable) ((ArrayList) j66Var.a()).get(0));
            } else if (v58.b(textClassificationD)) {
                z58.c(k66Var, obj, textClassificationD, -1, textClassificationD.getIcon());
            }
            k82Var.A(k66Var);
            List<RemoteAction> actions = textClassificationD.getActions();
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                actions.get(i);
                if (i > 0) {
                    z58.c(k66Var, obj, textClassificationD, i, (Drawable) ((ArrayList) j66Var.a()).get(i));
                }
            }
        }
        cm7.a(k66Var, context, z, charSequence, zb6Var.a);
    }

    public static final fo4 b(ok5 ok5Var, qh3 qh3Var, z92 z92Var, int i) {
        z92Var.W(430530635);
        Context context = (Context) z92Var.j(ie.b);
        u21 u21Var = (u21) z92Var.j(a);
        boolean zF = ((((i & 112) ^ 48) > 32 && z92Var.f(qh3Var)) || (i & 48) == 32) | z92Var.f(u21Var) | z92Var.f(context);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            b.getClass();
            objK = new fo4(u21Var, context, ok5Var, qh3Var);
            z92Var.g0(objK);
        }
        fo4 fo4Var = (fo4) objK;
        z92Var.p(false);
        return fo4Var;
    }
}
