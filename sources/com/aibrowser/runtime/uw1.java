package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uw1 extends j92 implements o82 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw1(tv tvVar) {
        super(2, tvVar, tv.class, "verifyPassword", "verifyPassword([CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.r = (byte) 3;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        boolean zB;
        Object value;
        ml4 ml4Var;
        Map map;
        byte b = this.r;
        fa3 fa3Var = null;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                zw1 zw1Var = (zw1) obj3;
                zw1Var.getClass();
                ArrayList arrayList = zw1Var.b.c;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((r90) it.next()).a.equals(str)) {
                            qp2.U(b91.D(zw1Var), null, null, new vu(zw1Var, zBooleanValue, str, null, (byte) 1), 3);
                        }
                    }
                }
                return nm6Var;
            case 1:
                s32 s32Var = (s32) obj;
                s32 s32Var2 = (s32) obj2;
                u32 u32Var = (u32) obj3;
                if (u32Var.x && (zB = s32Var2.b()) != s32Var.b()) {
                    if (zB) {
                        m15 m15Var = new m15();
                        fo2.z(u32Var, new f8(m15Var, u32Var, (byte) 23));
                        fa3 fa3Var2 = (fa3) m15Var.k;
                        if (fa3Var2 != null) {
                            fa3Var2.a();
                            fa3Var = fa3Var2;
                        }
                        u32Var.B = fa3Var;
                    } else {
                        fa3 fa3Var3 = u32Var.B;
                        if (fa3Var3 != null) {
                            fa3Var3.b();
                        }
                        u32Var.B = null;
                    }
                }
                return nm6Var;
            case 2:
                nn5 nn5Var = (nn5) obj;
                int iIntValue = ((Number) obj2).intValue();
                nn5Var.getClass();
                hu2 hu2Var = (hu2) obj3;
                hu2Var.getClass();
                if (!nn5Var.k(iIntValue) && nn5Var.i(iIntValue).c()) {
                    z = true;
                }
                hu2Var.b = z;
                return Boolean.valueOf(z);
            case 3:
                return ((tv) obj3).k((char[]) obj, (g11) obj2);
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                pl4 pl4Var = (pl4) obj3;
                Bitmap bitmap = (Bitmap) pl4Var.f.get(Integer.valueOf(iIntValue2));
                if (bitmap != null) {
                    xy5 xy5Var = pl4Var.e;
                    do {
                        value = xy5Var.getValue();
                        ml4Var = (ml4) value;
                        Map map2 = ml4Var.d;
                        Integer numValueOf = Integer.valueOf(iIntValue2);
                        map2.getClass();
                        if (map2.isEmpty()) {
                            Map mapSingletonMap = Collections.singletonMap(numValueOf, bitmap);
                            mapSingletonMap.getClass();
                            map = mapSingletonMap;
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                            linkedHashMap.put(numValueOf, bitmap);
                            map = linkedHashMap;
                        }
                    } while (!xy5Var.h(value, ml4.a(ml4Var, 0, map, null, false, null, false, false, null, 1015)));
                } else {
                    wk4 wk4Var = pl4Var.g;
                    if (wk4Var != null) {
                        qp2.U(b91.D(pl4Var), null, null, new ol4(wk4Var, iIntValue2, iIntValue3, pl4Var, null), 3);
                    }
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return y75.r((g11) obj2, (k82) obj, (x75) obj3);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                s43 s43Var = (s43) obj;
                s43 s43Var2 = (s43) obj2;
                s43Var.getClass();
                s43Var2.getClass();
                ((oj6) obj3).getClass();
                az3.b.getClass();
                bz3 bz3Var = zy3.b;
                if (bz3Var.b(s43Var, s43Var2) && !bz3Var.b(s43Var2, s43Var)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                s43 s43Var3 = (s43) obj;
                s43 s43Var4 = (s43) obj2;
                s43Var3.getClass();
                s43Var4.getClass();
                return Boolean.valueOf(((bz3) obj3).a(s43Var3, s43Var4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw1(x75 x75Var) {
        super(2, x75Var, y75.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        this.r = (byte) 5;
    }
}
