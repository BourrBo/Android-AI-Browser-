package com.aibrowser.runtime;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fo4 {
    public final u21 a;
    public final Context b;
    public final ok5 c;
    public final qh3 d;
    public TextClassifier f;
    public final bv3 e = new bv3();
    public final hi4 g = ip2.A(null);
    public final Object h = new Object();

    public fo4(u21 u21Var, Context context, ok5 ok5Var, qh3 qh3Var) {
        this.a = u21Var;
        this.b = context;
        this.c = ok5Var;
        this.d = qh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(CharSequence charSequence, long j, TextClassifier textClassifier, h11 h11Var) throws Throwable {
        do4 do4Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        bv3 bv3Var;
        Object obj;
        Object obj2;
        j66 j66VarB;
        Object obj3;
        yu3 yu3Var;
        if (h11Var instanceof do4) {
            do4Var = (do4) h11Var;
            int i = do4Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                do4Var.q = i - Integer.MIN_VALUE;
            } else {
                do4Var = new do4(this, h11Var);
            }
        } else {
            do4Var = new do4(this, h11Var);
        }
        Object obj4 = do4Var.o;
        int i2 = do4Var.q;
        hi4 hi4Var = this.g;
        nm6 nm6Var = nm6.a;
        bv3 bv3Var2 = this.e;
        e31 e31Var = e31.k;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j2 = do4Var.n;
                        bv3 bv3Var3 = do4Var.m;
                        textClassifier2 = (TextClassifier) do4Var.l;
                        charSequence2 = (CharSequence) do4Var.k;
                        et2.M(obj4);
                        bv3Var = bv3Var3;
                    } else {
                        if (i2 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yu3 yu3Var2 = (yu3) do4Var.l;
                        j66VarB = (j66) do4Var.k;
                        et2.M(obj4);
                        obj3 = null;
                        yu3Var = yu3Var2;
                    }
                    hi4Var.setValue(j66VarB);
                    return nm6Var;
                }
                et2.M(obj4);
                do4Var.k = charSequence;
                do4Var.l = textClassifier;
                do4Var.m = bv3Var2;
                j2 = j;
                do4Var.n = j2;
                do4Var.q = 1;
                if (bv3Var2.a(do4Var) == e31Var) {
                    return e31Var;
                }
                charSequence2 = charSequence;
                textClassifier2 = textClassifier;
                bv3Var = bv3Var2;
                hi4Var.setValue(j66VarB);
                return nm6Var;
            } finally {
                yu3Var.b(obj3);
            }
            j66 j66Var = (j66) hi4Var.getValue();
            if (j66Var != null) {
                try {
                    if (zb6.c(j2, j66Var.b()) && qp2.o(charSequence2, j66Var.c())) {
                        bv3Var.b(null);
                        return nm6Var;
                    }
                    obj2 = null;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    bv3Var.b(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            bv3Var.b(obj2);
            j66VarB = b(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, zb6.g(j2), zb6.f(j2)).setDefaultLocales(c()).build()));
            do4Var.k = j66VarB;
            do4Var.l = bv3Var2;
            obj3 = null;
            do4Var.m = null;
            do4Var.q = 2;
            Object objA = bv3Var2.a(do4Var);
            yu3Var = bv3Var2;
            if (objA == e31Var) {
                return e31Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final j66 b(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            RemoteAction remoteAction = textClassification.getActions().get(i);
            RemoteAction remoteAction2 = remoteAction;
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteAction2.shouldShowIcon()) {
                remoteAction = null;
            }
            RemoteAction remoteAction3 = remoteAction;
            if (remoteAction3 != null && (icon = remoteAction3.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new j66(charSequence, j, textClassification, arrayList);
    }

    public final LocaleList c() {
        qh3 qh3Var = this.d;
        return qh3Var != null ? v58.c(qh3Var) : new LocaleList(((ph3) vn4.a.w().k.get(0)).a);
    }

    public final Object d(CharSequence charSequence, long j, x26 x26Var) {
        if (charSequence.length() == 0 || zb6.d(j)) {
            return nm6.a;
        }
        return qp2.o0(this.a, new im1(this, new cf(j, (g11) null, this, charSequence), (g11) null), x26Var);
    }

    public final Object e(CharSequence charSequence, long j, x26 x26Var) {
        if (charSequence.length() == 0 || zb6.d(j)) {
            return null;
        }
        return qp2.o0(this.a, new im1(this, new eo4(j, null, this, charSequence), (g11) null), x26Var);
    }
}
