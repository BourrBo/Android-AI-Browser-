package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.google.ai.edge.litertlm.ReflectionTool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ov3 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ ov3(byte b) {
        this.k = b;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        i84 i84Var;
        z72 z72Var;
        String str;
        byte b = this.k;
        vp1Var = null;
        vp1 vp1Var = null;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                o31 o31Var = (o31) obj;
                o31Var.getClass();
                return new kc5(y75.v(o31Var));
            case 1:
                bw3 bw3Var = (bw3) obj;
                bw3Var.getClass();
                return Integer.valueOf(bw3Var.l.a);
            case 2:
                zw3 zw3Var = (zw3) obj;
                zw3Var.getClass();
                zw3Var.c = true;
                return nm6Var;
            case 3:
                bw3 bw3Var2 = (bw3) obj;
                bw3Var2.getClass();
                fw3 fw3Var = bw3Var2.m;
                if (fw3Var == null || fw3Var.p.c != bw3Var2.l.a) {
                    return null;
                }
                return fw3Var;
            case 4:
                bw3 bw3Var3 = (bw3) obj;
                bw3Var3.getClass();
                fw3 fw3Var2 = bw3Var3.m;
                if (fw3Var2 == null || fw3Var2.p.c != bw3Var3.l.a) {
                    return null;
                }
                return fw3Var2;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                bw3 bw3Var4 = (bw3) obj;
                bw3Var4.getClass();
                if (!(bw3Var4 instanceof fw3)) {
                    return null;
                }
                iw3 iw3Var = ((fw3) bw3Var4).p;
                return iw3Var.a(iw3Var.c);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                bw3 bw3Var5 = ((pv3) ((rl) obj).c()).l;
                bw3Var5.getClass();
                int i = bw3.o;
                for (bw3 bw3Var6 : hw2.l((jw0) bw3Var5)) {
                }
                return null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((pv3) obj).p;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                zw3 zw3Var2 = (zw3) obj;
                zw3Var2.getClass();
                zw3Var2.b = true;
                return nm6Var;
            case lo8.a /* 9 */:
                ((Long) obj).getClass();
                return nm6Var;
            case lo8.b /* 10 */:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("SELECT * FROM offline_pages ORDER BY createdAt DESC");
                try {
                    int iA = or7.a(ab5VarD0, "id");
                    int iA2 = or7.a(ab5VarD0, "url");
                    int iA3 = or7.a(ab5VarD0, "title");
                    int iA4 = or7.a(ab5VarD0, "archivePath");
                    int iA5 = or7.a(ab5VarD0, "sizeBytes");
                    int iA6 = or7.a(ab5VarD0, "createdAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(new q24(ab5VarD0.F(iA), ab5VarD0.F(iA2), ab5VarD0.F(iA3), ab5VarD0.F(iA4), ab5VarD0.getLong(iA5), ab5VarD0.getLong(iA6)));
                    }
                    ab5VarD0.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD0.close();
                    throw th;
                }
            case 11:
                j84 j84Var = (j84) obj;
                j84Var.getClass();
                i84 i84Var2 = j84Var.l;
                if (i84Var2 != null) {
                    i84 i84Var3 = i84Var2.b ? i84Var2 : null;
                    if (i84Var3 != null) {
                        i84Var3.g = true;
                    }
                }
                return nm6Var;
            case lo8.c /* 12 */:
                j84 j84Var2 = (j84) obj;
                j84Var2.getClass();
                i84 i84Var4 = j84Var2.l;
                if (i84Var4 != null) {
                    if (!i84Var4.b || !i84Var4.g) {
                        i84Var4 = null;
                    }
                    if (i84Var4 != null) {
                        j84Var2.a(i84Var4, new si2((byte) 25));
                    }
                }
                if (j84Var2.k.o && (i84Var = j84Var2.l) != null && (z72Var = i84Var.d) != null) {
                    j84Var2.l = null;
                    j84.j(i84Var);
                    z72Var.a();
                }
                return nm6Var;
            case 13:
                ((x4) obj).getClass();
                return nm6Var;
            case 14:
                z72 z72Var2 = (z72) obj;
                z72Var2.getClass();
                z72Var2.a();
                return nm6Var;
            case xb8.e /* 15 */:
                li4 li4Var = (li4) obj;
                li4Var.getClass();
                StringBuilder sb = new StringBuilder("position ");
                sb.append(li4Var.a);
                sb.append(": '");
                return l8.j(sb, (String) li4Var.b.a(), '\'');
            case 16:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("SELECT * FROM passwords ORDER BY origin, username");
                try {
                    int iA7 = or7.a(ab5VarD1, "id");
                    int iA8 = or7.a(ab5VarD1, "origin");
                    int iA9 = or7.a(ab5VarD1, "username");
                    int iA10 = or7.a(ab5VarD1, "ciphertext");
                    int iA11 = or7.a(ab5VarD1, "initializationVector");
                    int iA12 = or7.a(ab5VarD1, "createdAt");
                    int iA13 = or7.a(ab5VarD1, "updatedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ab5VarD1.Y()) {
                        arrayList2.add(new dj4(ab5VarD1.getLong(iA7), ab5VarD1.F(iA8), ab5VarD1.F(iA9), ab5VarD1.getBlob(iA10), ab5VarD1.getBlob(iA11), ab5VarD1.getLong(iA12), ab5VarD1.getLong(iA13)));
                    }
                    ab5VarD1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ab5VarD1.close();
                    throw th2;
                }
            case 17:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 18:
                cq4 cq4Var = (cq4) obj;
                if (cq4Var.isAttachedToWindow()) {
                    cq4Var.r();
                }
                return nm6Var;
            case 19:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList3 = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i2);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList3.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList3.add(resolveInfo);
                        }
                    }
                }
                return arrayList3;
            case 20:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT * FROM recently_closed_tabs ORDER BY closedAt DESC LIMIT 1");
                try {
                    int iA14 = or7.a(ab5VarD2, "id");
                    int iA15 = or7.a(ab5VarD2, "url");
                    int iA16 = or7.a(ab5VarD2, "title");
                    int iA17 = or7.a(ab5VarD2, "groupName");
                    return ab5VarD2.Y() ? new q05(ab5VarD2.getLong(iA14), ab5VarD2.F(iA15), ab5VarD2.F(iA16), ab5VarD2.isNull(iA17) ? null : ab5VarD2.F(iA17), ab5VarD2.getLong(or7.a(ab5VarD2, "closedAt"))) : null;
                } finally {
                    ab5VarD2.close();
                }
            case 21:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ab5 ab5VarD3 = va5Var4.d0("DELETE FROM recently_closed_tabs WHERE id NOT IN (SELECT id FROM recently_closed_tabs ORDER BY closedAt DESC LIMIT 20)");
                try {
                    ab5VarD3.Y();
                    return nm6Var;
                } finally {
                    ab5VarD3.close();
                }
            case 22:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ab5 ab5VarD4 = va5Var5.d0("SELECT * FROM recently_closed_tabs ORDER BY closedAt DESC LIMIT 20");
                try {
                    int iA18 = or7.a(ab5VarD4, "id");
                    int iA19 = or7.a(ab5VarD4, "url");
                    int iA20 = or7.a(ab5VarD4, "title");
                    int iA21 = or7.a(ab5VarD4, "groupName");
                    int iA22 = or7.a(ab5VarD4, "closedAt");
                    ArrayList arrayList4 = new ArrayList();
                    while (ab5VarD4.Y()) {
                        arrayList4.add(new q05(ab5VarD4.getLong(iA18), ab5VarD4.F(iA19), ab5VarD4.F(iA20), ab5VarD4.isNull(iA21) ? null : ab5VarD4.F(iA21), ab5VarD4.getLong(iA22)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    ab5VarD4.close();
                }
            case 23:
                return ReflectionTool.getTypeJsonSchema$lambda$0((gy2) obj);
            case 24:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b2}, 1));
            case 25:
                tt2 tt2Var = (tt2) obj;
                tt2Var.getClass();
                tt2Var.b = true;
                return nm6Var;
            case 26:
                dz6 dz6Var = (dz6) obj;
                dz6Var.getClass();
                pj4 pj4Var = j55.p;
                return Boolean.valueOf(mn7.g(dz6Var.a));
            case 27:
                ((ab5) obj).getClass();
                return nm6Var;
            case 28:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                Object obj3 = list.get(1);
                boolean zO = qp2.o(obj3, Boolean.FALSE);
                gm2 gm2Var = ss7.b;
                if (!zO && obj3 != null) {
                    vp1Var = (vp1) ((k82) gm2Var.l).A(obj3);
                }
                vp1Var.getClass();
                return new xn4(vp1Var.a, zBooleanValue);
            default:
                obj.getClass();
                return new vp1(((Integer) obj).intValue());
        }
    }
}
