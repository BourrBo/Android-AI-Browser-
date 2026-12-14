package com.aibrowser.runtime;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import com.aibrowser.app.AiBrowserApplication;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t6 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ t6(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Class<?> returnType;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                int i = AiBrowserApplication.q;
                return new vi0();
            case 1:
                ue4 ue4Var = ya.a;
                return y91.a;
            case 2:
                return UUID.randomUUID();
            case 3:
                return UUID.randomUUID();
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                zn1 zn1Var = xo.a;
                return ib1.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                zn1 zn1Var2 = xo.a;
                return qe0.o;
            case lo8.a /* 9 */:
                mr[] mrVarArrValues = mr.values();
                mrVarArrValues.getClass();
                return new au1("com.aibrowser.core.security.AppLanguagePreference", mrVarArrValues);
            case lo8.b /* 10 */:
                return bt.Companion.serializer();
            case 11:
                return xu.Companion.serializer();
            case lo8.c /* 12 */:
                bt[] btVarArrValues = bt.values();
                btVarArrValues.getClass();
                return new au1("com.aibrowser.core.security.AppLockMode", btVarArrValues);
            case 13:
                xu[] xuVarArrValues = xu.values();
                xuVarArrValues.getClass();
                return new au1("com.aibrowser.core.security.AppLockTimeout", xuVarArrValues);
            case 14:
            case xb8.e /* 15 */:
                return null;
            case 16:
                return new ga0();
            case 17:
            case 18:
                return nm6Var;
            case 19:
                return null;
            case 20:
                g35 g35Var = f35.a;
                return new kf5("kotlinx.datetime.DateTimeUnit.DateBased", g35Var.b(k81.class), new gy2[]{g35Var.b(m81.class), g35Var.b(o81.class)}, new zz2[]{t81.a, er3.a});
            case 21:
                g35 g35Var2 = f35.a;
                return new kf5("kotlinx.datetime.DateTimeUnit", g35Var2.b(r81.class), new gy2[]{g35Var2.b(m81.class), g35Var2.b(o81.class), g35Var2.b(q81.class)}, new zz2[]{t81.a, er3.a, qd6.a});
            case 22:
                nn5[] nn5VarArr = new nn5[0];
                if (j06.o0("kotlinx.datetime.DayBased")) {
                    lw.n("Blank serial names are prohibited");
                    return null;
                }
                hq0 hq0Var = new hq0("kotlinx.datetime.DayBased");
                co2 co2Var = co2.a;
                hq0Var.a("days", co2.b);
                return new pn5("kotlinx.datetime.DayBased", s06.b, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
            case 23:
                return Float.valueOf(1.0f);
            case 24:
                return nm6Var;
            case 25:
                return new Handler(Looper.getMainLooper());
            case 26:
                return new x14("com.aibrowser.core.navigation.ExtensionsDestination", rw1.INSTANCE, new Annotation[0]);
            case 27:
                return Boolean.FALSE;
            case 28:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            default:
                try {
                    Method method = (Method) o72.m.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
        }
    }
}
