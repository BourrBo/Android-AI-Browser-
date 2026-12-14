package com.aibrowser.runtime;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewStructure;
import com.aibrowser.core.database.AiBrowserDatabase;
import com.google.mlkit.vision.codescanner.internal.GmsBarcodeScanningDelegateActivity;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ln3 implements h44, ex3, bj1, k33, e12, o4, um, n36, a45, y4 {
    public static ln3 m;
    public final /* synthetic */ byte k;
    public Object l;

    public ln3(byte b) {
        this.k = b;
        switch (b) {
            case 11:
                os5 os5Var = new os5();
                os5Var.a = this;
                os5Var.b = new bv3();
                this.l = os5Var;
                break;
            case 26:
                this.l = new pt8();
                break;
            default:
                this.l = new Stack();
                break;
        }
    }

    public void A(int i, Object obj, jh7 jh7Var) {
        wf7 wf7Var = (wf7) this.l;
        wf7Var.n(i, 3);
        jh7Var.i((nf7) obj, wf7Var.a);
        wf7Var.n(i, 4);
    }

    public void C(int i, Object obj, jh7 jh7Var) {
        nf7 nf7Var = (nf7) obj;
        wf7 wf7Var = (wf7) this.l;
        wf7Var.p((i << 3) | 2);
        wf7Var.p(nf7Var.a(jh7Var));
        jh7Var.i(nf7Var, wf7Var.a);
    }

    @Override // com.aibrowser.runtime.h44
    public void a(pt8 pt8Var) {
        pt8Var.getClass();
        ((jk8) this.l).close();
    }

    @Override // com.aibrowser.runtime.a45
    public void accept(Object obj, Object obj2) {
        switch (this.k) {
            case 22:
                x07 x07Var = new x07((l56) obj2, (byte) 0);
                k07 k07Var = (k07) ((b17) obj).q();
                so soVar = (so) this.l;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(k07Var.e);
                int i = a07.a;
                parcelObtain.writeStrongBinder(x07Var);
                a07.c(parcelObtain, soVar);
                k07Var.a(parcelObtain, 1);
                return;
            default:
                l56 l56Var = (l56) obj2;
                r07 r07Var = (r07) ((w07) obj).q();
                t56 t56Var = (t56) this.l;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(r07Var.e);
                a07.c(parcelObtain2, t56Var);
                try {
                    r07Var.d.transact(1, parcelObtain2, null, 1);
                    parcelObtain2.recycle();
                    l56Var.a.g(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    throw th;
                }
        }
    }

    @Override // com.aibrowser.runtime.y4
    public void c(Object obj) {
        GmsBarcodeScanningDelegateActivity gmsBarcodeScanningDelegateActivity = (GmsBarcodeScanningDelegateActivity) this.l;
        x4 x4Var = (x4) obj;
        Intent intent = x4Var.l;
        if (x4Var.k == -1 && intent != null && intent.hasExtra("extra_barcode_result")) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("extra_barcode_result");
            ip2.i(byteArrayExtra);
            Parcelable.Creator<pn8> creator = pn8.CREATOR;
            ip2.i(creator);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            pn8 pn8VarCreateFromParcel = creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            ut7.c(new n10(new ln3((Object) pn8VarCreateFromParcel, (byte) 25)), 0);
        } else {
            ut7.c(null, intent != null ? intent.getIntExtra("extra_error_code", 13) : 13);
        }
        gmsBarcodeScanningDelegateActivity.finish();
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        o oVar = (o) this.l;
        SQLiteDatabase sQLiteDatabaseA = ((za5) oVar.m).a();
        sQLiteDatabaseA.beginTransaction();
        try {
            List list = (List) za5.t(sQLiteDatabaseA.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), pc2.t);
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((oz5) oVar.n).G((h00) it.next(), 1, false);
            }
            return null;
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.bj1
    public vb1 d() {
        return (wb1) this.l;
    }

    @Override // com.aibrowser.runtime.k33
    public k33 f(aq0 aq0Var, cv3 cv3Var) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        ny5 ny5Var;
        if (g11Var instanceof ny5) {
            ny5Var = (ny5) g11Var;
            int i = ny5Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ny5Var.l = i - Integer.MIN_VALUE;
            } else {
                ny5Var = new ny5(this, g11Var);
            }
        } else {
            ny5Var = new ny5(this, g11Var);
        }
        Object obj = ny5Var.k;
        int i2 = ny5Var.l;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            bv1.t();
            return null;
        }
        et2.M(obj);
        i15 i15Var = new i15();
        p16 p16Var = (p16) this.l;
        c9 c9Var = new c9(i15Var, f12Var, (byte) 11);
        ny5Var.l = 1;
        p16Var.f0(c9Var, ny5Var);
        return e31.k;
    }

    public void g(String str) {
        ps6 ps6Var = (ps6) ((o36) ((os5) this.l).c).getValue();
        os6 os6Var = (os6) ps6Var.b.g(str);
        if (os6Var == null) {
            return;
        }
        os6Var.c = true;
        os6 os6Var2 = (os6) ps6Var.b.l(str);
        if (os6Var2 != null) {
            os6Var2.b.a();
        }
    }

    @Override // com.aibrowser.runtime.um
    public u02 get(int i) {
        return ((a12[]) this.l)[i];
    }

    @Override // com.aibrowser.runtime.k33
    public void h(cv3 cv3Var, Object obj) {
        dz4 dz4Var = (dz4) this.l;
        String strB = cv3Var.b();
        if ("version".equals(strB)) {
            if (obj instanceof int[]) {
                dz4Var.k = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strB)) {
            dz4Var.l = obj instanceof String ? (String) obj : null;
        }
    }

    public void i(wf0 wf0Var) {
        if (!wf0Var.g()) {
            if (!(wf0Var instanceof x95)) {
                String strValueOf = String.valueOf(wf0Var.getClass());
                lw.n(ps4.n(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                return;
            } else {
                x95 x95Var = (x95) wf0Var;
                i(x95Var.m);
                i(x95Var.n);
                return;
            }
        }
        int size = wf0Var.size();
        int[] iArr = x95.r;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.l;
        if (stack.isEmpty() || ((wf0) stack.peek()).size() >= i) {
            stack.push(wf0Var);
            return;
        }
        int i2 = iArr[iBinarySearch];
        wf0 x95Var2 = (wf0) stack.pop();
        while (!stack.isEmpty() && ((wf0) stack.peek()).size() < i2) {
            x95Var2 = new x95((wf0) stack.pop(), x95Var2);
        }
        x95 x95Var3 = new x95(x95Var2, wf0Var);
        while (!stack.isEmpty()) {
            int[] iArr2 = x95.r;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, x95Var3.l);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((wf0) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                x95Var3 = new x95((wf0) stack.pop(), x95Var3);
            }
        }
        stack.push(x95Var3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(String str, h11 h11Var) {
        h85 h85Var;
        if (h11Var instanceof h85) {
            h85Var = (h85) h11Var;
            int i = h85Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                h85Var.m = i - Integer.MIN_VALUE;
            } else {
                h85Var = new h85(this, h11Var);
            }
        } else {
            h85Var = new h85(this, h11Var);
        }
        Object objC = h85Var.k;
        int i2 = h85Var.m;
        if (i2 == 0) {
            et2.M(objC);
            m24 m24Var = (m24) this.l;
            h85Var.m = 1;
            objC = le8.c(h85Var, new h30(str, (byte) 11), m24Var.a, true, false);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objC);
        }
        q24 q24Var = (q24) objC;
        if (q24Var != null) {
            return new l24(q24Var.a, q24Var.b, q24Var.c, q24Var.d, q24Var.e, q24Var.f);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.k33
    public l33 l(cv3 cv3Var) {
        String strB = cv3Var.b();
        if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
            return new cz4(this, (byte) 0);
        }
        if ("strings".equals(strB)) {
            return new cz4(this, (byte) 1);
        }
        return null;
    }

    public ms6 m(String str) {
        du3 du3Var = ((ps6) ((o36) ((os5) this.l).c).getValue()).b;
        Object objG = du3Var.g(str);
        if (objG == null) {
            objG = new os6(str);
            du3Var.n(str, objG);
        }
        return ((os6) objG).b;
    }

    public Bundle o() {
        return ((ViewStructure) this.l).getExtras();
    }

    public Object p(qq4 qq4Var, qr1 qr1Var) {
        int i;
        Set set = rq4.a;
        qq4Var.getClass();
        List<mr4> list = qq4Var.g;
        List<dr4> list2 = qq4Var.f;
        List list3 = qq4Var.e;
        List<uq4> list4 = qq4Var.b;
        List<jr4> list5 = qq4Var.c;
        List<gr4> list6 = qq4Var.d;
        List<mq4> list7 = qq4Var.a;
        if (list7.size() > 20000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list4.size() > 100000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list5.size() > 1000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list6.size() > 10000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list3.size() > 20000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list2.size() > 5000) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list.size() > 1000) {
            lw.n("Failed requirement.");
            return null;
        }
        for (mq4 mq4Var : list7) {
            rq4.d(mq4Var.a);
            rq4.a(mq4Var.b);
        }
        for (uq4 uq4Var : list4) {
            rq4.d(uq4Var.a);
            rq4.a(uq4Var.b);
            int i2 = uq4Var.d;
            if (1 > i2 || i2 >= 1000001) {
                lw.n("Failed requirement.");
                return null;
            }
        }
        ArrayList arrayList = new ArrayList(js0.p0(list5, 10));
        for (jr4 jr4Var : list5) {
            rq4.c(128, jr4Var.a);
            rq4.c(128, jr4Var.b);
            arrayList.add(jr4Var.a);
        }
        Set setN1 = is0.n1(arrayList);
        if (setN1.size() != list5.size()) {
            lw.n("Failed requirement.");
            return null;
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(list6, 10));
        for (gr4 gr4Var : list6) {
            rq4.c(128, gr4Var.a);
            String str = gr4Var.b;
            if (!qp2.o(str, "about:blank")) {
                rq4.d(str);
            }
            rq4.a(gr4Var.c);
            String str2 = gr4Var.e;
            if (str2 != null && !setN1.contains(str2)) {
                lw.n("Failed requirement.");
                return null;
            }
            arrayList2.add(gr4Var.a);
        }
        if (is0.n1(arrayList2).size() != list6.size()) {
            lw.n("Failed requirement.");
            return null;
        }
        if (list6.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list6.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((gr4) it.next()).g && (i = i + 1) < 0) {
                    qp2.k0();
                    throw null;
                }
            }
        }
        if (i > 1) {
            lw.n("Failed requirement.");
            return null;
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            rq4.c(4096, ((ar4) it2.next()).a);
        }
        for (dr4 dr4Var : list2) {
            rq4.c(128, dr4Var.a);
            rq4.c(256, dr4Var.b);
            rq4.c(4096, dr4Var.c);
            rq4.c(128, dr4Var.d);
            rq4.c(128, dr4Var.e);
            rq4.c(128, dr4Var.f);
            String str3 = dr4Var.g;
            if (str3 != null) {
                rq4.c(253, str3);
            }
        }
        for (mr4 mr4Var : list) {
            String str4 = mr4Var.a;
            String str5 = mr4Var.d;
            String str6 = mr4Var.c;
            String str7 = mr4Var.b;
            rq4.c(128, str4);
            rq4.b(str7);
            rq4.b(str6);
            rq4.b(str5);
            rq4.c(1024, mr4Var.e);
            rq4.c(1024, mr4Var.f);
            rq4.c(128, mr4Var.g);
            URI uri = new URI(str7);
            URI uri2 = new URI(str6);
            URI uri3 = new URI(str5);
            if (!q06.V(uri.getHost(), uri2.getHost(), true) || uri.getPort() != uri2.getPort()) {
                lw.n("Failed requirement.");
                return null;
            }
            if (!q06.V(uri3.getHost(), uri2.getHost(), true) || uri3.getPort() != uri2.getPort()) {
                lw.n("Failed requirement.");
                return null;
            }
            String path = uri2.getPath();
            if (path == null) {
                path = "";
            }
            String path2 = uri3.getPath();
            if (!q06.c0(path, path2 != null ? path2 : "", false)) {
                lw.n("Failed requirement.");
                return null;
            }
        }
        Object objR = y75.R(qr1Var, new h61(this, qq4Var, null), (AiBrowserDatabase) this.l);
        return objR == e31.k ? objR : nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aibrowser.runtime.ln3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public Object q(ub ubVar, h11 h11Var) {
        ps5 ps5Var;
        if (h11Var instanceof ps5) {
            ps5Var = (ps5) h11Var;
            int i = ps5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps5Var.m = i - Integer.MIN_VALUE;
            } else {
                ps5Var = new ps5(this, h11Var);
            }
        } else {
            ps5Var = new ps5(this, h11Var);
        }
        Object obj = ps5Var.k;
        int i2 = ps5Var.m;
        g11 g11Var = null;
        try {
            if (i2 == 0) {
                et2.M(obj);
                b0 b0Var = new b0(this, ubVar, g11Var, (byte) 8);
                ps5Var.m = 1;
                Object objE = qp2.E(b0Var, ps5Var);
                e31 e31Var = e31.k;
                this = objE;
                if (objE == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this = this;
            }
        } catch (ls5 e) {
            if (e.k != this) {
                throw e;
            }
        }
        return nm6.a;
    }

    public void r(String str) {
        ((ViewStructure) this.l).setClassName(str);
    }

    public void s(String str) {
        ((ViewStructure) this.l).setContentDescription(str);
    }

    public void t(int i, int i2, int i3, int i4) {
        ((ViewStructure) this.l).setDimens(i, i2, 0, 0, i3, i4);
    }

    public String toString() {
        switch (this.k) {
            case 2:
                return "NavControllerViewModel(provider=" + ((os5) this.l) + ")";
            default:
                return super.toString();
        }
    }

    public void u(int i, String str) {
        ((ViewStructure) this.l).setId(i, null, null, str);
    }

    public void v(CharSequence charSequence) {
        ((ViewStructure) this.l).setText(charSequence);
    }

    public void w(float f) {
        ((ViewStructure) this.l).setTextStyle(f, 0, 0, 0);
    }

    public ViewStructure y() {
        return (ViewStructure) this.l;
    }

    public Object z(l24 l24Var, u24 u24Var) {
        m24 m24Var = (m24) this.l;
        Object objC = le8.c(u24Var, new gl1((Object) m24Var, (Object) new q24(l24Var.a, l24Var.b, l24Var.c, l24Var.d, l24Var.e, l24Var.f), (byte) 15), m24Var.a, false, true);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objC != e31Var) {
            objC = nm6Var;
        }
        return objC == e31Var ? objC : nm6Var;
    }

    @Override // com.aibrowser.runtime.k33
    public void b() {
    }

    public /* synthetic */ ln3(u07 u07Var, so soVar) {
        this.k = (byte) 22;
        this.l = soVar;
    }

    public /* synthetic */ ln3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public ln3(wf7 wf7Var) {
        this.k = (byte) 24;
        Charset charset = rg7.a;
        this.l = wf7Var;
        wf7Var.a = this;
    }

    public ln3(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.k = (byte) 5;
        new HashMap();
        this.l = profileStoreBoundaryInterface;
    }

    public ln3(AiBrowserDatabase aiBrowserDatabase) {
        this.k = (byte) 9;
        aiBrowserDatabase.getClass();
        this.l = aiBrowserDatabase;
    }

    public /* synthetic */ ln3(byte b, boolean z) {
        this.k = b;
    }

    public ln3(float f, float f2, tm tmVar) {
        this.k = (byte) 17;
        int iB = tmVar.b();
        a12[] a12VarArr = new a12[iB];
        for (int i = 0; i < iB; i++) {
            a12VarArr[i] = new a12(f, f2, tmVar.a(i));
        }
        this.l = a12VarArr;
    }

    @Override // com.aibrowser.runtime.k33
    public void k(cv3 cv3Var, dq0 dq0Var) {
    }

    @Override // com.aibrowser.runtime.k33
    public void n(cv3 cv3Var, aq0 aq0Var, cv3 cv3Var2) {
    }
}
