package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ol4 extends x26 implements o82 {
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ wk4 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ pl4 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol4(wk4 wk4Var, int i, int i2, pl4 pl4Var, g11 g11Var) {
        super(2, g11Var);
        this.m = wk4Var;
        this.n = i;
        this.o = i2;
        this.p = pl4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ol4 ol4Var = new ol4(this.m, this.n, this.o, this.p, g11Var);
        ol4Var.l = obj;
        return ol4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ol4) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        Object value;
        ml4 ml4Var;
        String message;
        Map map;
        Object value2;
        Object objA;
        boolean z = this.k;
        int i = this.n;
        try {
            if (!z) {
                et2.M(obj);
                wk4 wk4Var = this.m;
                int i2 = this.o;
                this.l = null;
                this.k = true;
                objA = wk4Var.a(i, i2, this);
                e31 e31Var = e31.k;
                if (objA == e31Var) {
                    return e31Var;
                }
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                objA = obj;
            }
            a65Var = (Bitmap) objA;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        boolean z2 = a65Var instanceof a65;
        pl4 pl4Var = this.p;
        if (!z2) {
            Bitmap bitmap = (Bitmap) a65Var;
            nl4 nl4Var = pl4Var.f;
            xy5 xy5Var = pl4Var.e;
            nl4Var.put(new Integer(i), bitmap);
            Map map2 = ((ml4) xy5Var.getValue()).d;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (pl4Var.f.get(new Integer(((Number) entry.getKey()).intValue())) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Integer num = new Integer(i);
            if (linkedHashMap.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(num, bitmap);
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(num, bitmap);
                map = linkedHashMap2;
            }
            do {
                value2 = xy5Var.getValue();
            } while (!xy5Var.h(value2, ml4.a((ml4) value2, 0, map, null, false, null, false, false, null, 1015)));
        }
        Throwable thA = b65.a(a65Var);
        if (thA != null) {
            xy5 xy5Var2 = pl4Var.e;
            do {
                value = xy5Var2.getValue();
                ml4Var = (ml4) value;
                message = thA.getMessage();
                if (message == null) {
                    message = "This PDF page could not be rendered.";
                }
            } while (!xy5Var2.h(value, ml4.a(ml4Var, 0, null, null, false, null, false, false, message, 511)));
        }
        return nm6.a;
    }
}
