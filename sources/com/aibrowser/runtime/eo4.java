package com.aibrowser.runtime;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eo4 extends x26 implements o82 {
    public bv3 k;
    public fo4 l;
    public long m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ CharSequence p;
    public final /* synthetic */ long q;
    public final /* synthetic */ fo4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo4(long j, g11 g11Var, fo4 fo4Var, CharSequence charSequence) {
        super(2, g11Var);
        this.p = charSequence;
        this.q = j;
        this.r = fo4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        eo4 eo4Var = new eo4(this.q, g11Var, this.r, this.p);
        eo4Var.o = obj;
        return eo4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((eo4) create((TextClassifier) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        long j;
        j66 j66Var;
        fo4 fo4Var;
        bv3 bv3Var;
        byte b = this.n;
        if (b == 0) {
            et2.M(obj);
            TextClassifier textClassifier = (TextClassifier) this.o;
            long j2 = this.q;
            int iG = zb6.g(j2);
            int iF = zb6.f(j2);
            CharSequence charSequence = this.p;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence, iG, iF);
            fo4 fo4Var2 = this.r;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(fo4Var2.c());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jD = fo2.d(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            e31 e31Var = e31.k;
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.m = jD;
                this.n = (byte) 2;
                if (fo4Var2.a(this.p, jD, textClassifier, this) != e31Var) {
                    j = jD;
                }
            } else {
                TextClassification textClassification = textSelectionSuggestSelection.getTextClassification();
                textClassification.getClass();
                j66 j66VarB = fo4Var2.b(charSequence, jD, textClassification);
                bv3 bv3Var2 = fo4Var2.e;
                this.o = j66VarB;
                this.k = bv3Var2;
                this.l = fo4Var2;
                this.m = jD;
                this.n = (byte) 1;
                if (bv3Var2.a(this) != e31Var) {
                    j66Var = j66VarB;
                    fo4Var = fo4Var2;
                    bv3Var = bv3Var2;
                    j = jD;
                    fo4Var.g.setValue(j66Var);
                }
            }
            return e31Var;
        }
        if (b == 1) {
            j = this.m;
            fo4Var = this.l;
            bv3Var = this.k;
            j66Var = (j66) this.o;
            et2.M(obj);
            try {
                fo4Var.g.setValue(j66Var);
            } finally {
                bv3Var.b(null);
            }
        } else {
            if (b != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.m;
            et2.M(obj);
        }
        return new zb6(j);
    }
}
