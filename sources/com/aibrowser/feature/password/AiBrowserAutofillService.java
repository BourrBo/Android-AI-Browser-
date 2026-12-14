package com.aibrowser.feature.password;

import android.R;
import android.app.assist.AssistStructure;
import android.os.CancellationSignal;
import android.service.autofill.AutofillService;
import android.service.autofill.Dataset;
import android.service.autofill.FillCallback;
import android.service.autofill.FillContext;
import android.service.autofill.FillRequest;
import android.service.autofill.FillResponse;
import android.service.autofill.SaveCallback;
import android.service.autofill.SaveInfo;
import android.service.autofill.SaveRequest;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.widget.RemoteViews;
import com.aibrowser.core.database.AiBrowserDatabase;
import com.aibrowser.runtime.a65;
import com.aibrowser.runtime.a7;
import com.aibrowser.runtime.ao5;
import com.aibrowser.runtime.b7;
import com.aibrowser.runtime.ba1;
import com.aibrowser.runtime.c7;
import com.aibrowser.runtime.cj4;
import com.aibrowser.runtime.dj4;
import com.aibrowser.runtime.e11;
import com.aibrowser.runtime.e31;
import com.aibrowser.runtime.et2;
import com.aibrowser.runtime.fr2;
import com.aibrowser.runtime.g11;
import com.aibrowser.runtime.gl1;
import com.aibrowser.runtime.h11;
import com.aibrowser.runtime.ha2;
import com.aibrowser.runtime.hg;
import com.aibrowser.runtime.hw2;
import com.aibrowser.runtime.is0;
import com.aibrowser.runtime.ix;
import com.aibrowser.runtime.j06;
import com.aibrowser.runtime.le8;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.nm6;
import com.aibrowser.runtime.q5;
import com.aibrowser.runtime.qa1;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.sr1;
import com.aibrowser.runtime.t60;
import com.aibrowser.runtime.ui1;
import com.aibrowser.runtime.v6;
import com.aibrowser.runtime.vp2;
import com.aibrowser.runtime.w6;
import com.aibrowser.runtime.x41;
import com.aibrowser.runtime.x6;
import com.aibrowser.runtime.y16;
import com.aibrowser.runtime.y6;
import com.aibrowser.runtime.z41;
import com.aibrowser.runtime.z6;
import com.aibrowser.runtime.za1;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class AiBrowserAutofillService extends AutofillService implements ha2 {
    public static final Set q = ix.f1(new String[]{"username", "emailAddress"});
    public static final Set r = hw2.w("password");
    public static final Set s = ix.f1(new String[]{"user", "email", "login"});
    public static final Set t = ix.f1(new String[]{"pass", "pwd"});
    public volatile ao5 k;
    public final Object l = new Object();
    public boolean m = false;
    public fr2 n;
    public hg o;
    public final e11 p;

    public AiBrowserAutofillService() {
        y16 y16VarB = vp2.b();
        za1 za1Var = ui1.a;
        this.p = qp2.j(t60.L(y16VarB, qa1.m));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:3: B:35:0x008c->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:4: B:46:0x00b7->B:80:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:5: B:26:0x006c->B:83:?, LOOP_END, SYNTHETIC] */
    public static void b(AssistStructure.ViewNode viewNode, ArrayList arrayList) {
        Set set;
        Iterator it;
        Set set2;
        Iterator it2;
        x6 x6Var;
        Iterator it3;
        CharSequence textValue;
        String[] autofillHints = viewNode.getAutofillHints();
        if (autofillHints == null) {
            autofillHints = new String[0];
        }
        ArrayList arrayList2 = new ArrayList(autofillHints.length);
        for (String str : autofillHints) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList2.add(lowerCase);
        }
        String idEntry = viewNode.getIdEntry();
        if (idEntry == null) {
            idEntry = "";
        }
        String lowerCase2 = idEntry.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        String string = null;
        if (arrayList2.isEmpty()) {
            set = s;
            if ((set instanceof Collection) || !set.isEmpty()) {
                it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (j06.f0(lowerCase2, (CharSequence) it.next(), false)) {
                            x6Var = x6.k;
                        }
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                set2 = t;
                if ((set2 instanceof Collection) || !set2.isEmpty()) {
                    it2 = set2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                x6Var = x6.l;
                            }
                        }
                    }
                }
                x6Var = null;
            } else {
                it3 = arrayList2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        set2 = t;
                        if (set2 instanceof Collection) {
                            it2 = set2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                    }
                                }
                            }
                        } else {
                            it2 = set2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                    }
                                }
                            }
                        }
                        x6Var = null;
                    } else if (r.contains((String) it3.next())) {
                    }
                    x6Var = x6.l;
                }
            }
        } else {
            Iterator it4 = arrayList2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    set = s;
                    if (set instanceof Collection) {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (j06.f0(lowerCase2, (CharSequence) it.next(), false)) {
                                }
                            }
                        }
                    } else {
                        it = set.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (j06.f0(lowerCase2, (CharSequence) it.next(), false)) {
                                }
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        set2 = t;
                        if (set2 instanceof Collection) {
                            it2 = set2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                        x6Var = x6.l;
                                    }
                                }
                            }
                        } else {
                            it2 = set2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                        x6Var = x6.l;
                                    }
                                }
                            }
                        }
                        x6Var = null;
                    } else {
                        it3 = arrayList2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                set2 = t;
                                if (set2 instanceof Collection) {
                                    it2 = set2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = set2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (j06.f0(lowerCase2, (CharSequence) it2.next(), false)) {
                                            }
                                        }
                                    }
                                }
                                x6Var = null;
                            } else if (r.contains((String) it3.next())) {
                            }
                            x6Var = x6.l;
                        }
                    }
                } else if (q.contains((String) it4.next())) {
                }
                x6Var = x6.k;
            }
        }
        AutofillId autofillId = viewNode.getAutofillId();
        if (x6Var != null && autofillId != null) {
            AutofillValue autofillValue = viewNode.getAutofillValue();
            if (autofillValue != null) {
                if (!autofillValue.isText()) {
                    autofillValue = null;
                }
                if (autofillValue != null && (textValue = autofillValue.getTextValue()) != null) {
                    string = textValue.toString();
                }
            }
            arrayList.add(new v6(autofillId, x6Var, string, viewNode.getWebDomain()));
        }
        int childCount = viewNode.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AssistStructure.ViewNode childAt = viewNode.getChildAt(i);
            childAt.getClass();
            b(childAt, arrayList);
        }
    }

    public static w6 e(FillContext fillContext) {
        String str;
        Object a65Var;
        String str2;
        Object next;
        Object next2;
        ArrayList arrayList = new ArrayList();
        int windowNodeCount = fillContext.getStructure().getWindowNodeCount();
        for (int i = 0; i < windowNodeCount; i++) {
            AssistStructure.ViewNode rootViewNode = fillContext.getStructure().getWindowNodeAt(i).getRootViewNode();
            rootViewNode.getClass();
            b(rootViewNode, arrayList);
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = ((v6) it.next()).d;
        } while (str == null);
        if (str != null) {
            try {
                if (!j06.f0(str, "://", false)) {
                    str = "https://" + str;
                }
                String host = new URI(str).getHost();
                if (host != null) {
                    a65Var = host.toLowerCase(Locale.ROOT);
                    a65Var.getClass();
                } else {
                    a65Var = null;
                }
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            str2 = (String) a65Var;
        } else {
            str2 = null;
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((v6) next).b != x6.k);
        v6 v6Var = (v6) next;
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((v6) next2).b != x6.l);
        v6 v6Var2 = (v6) next2;
        if (str2 == null || v6Var == null || v6Var2 == null) {
            return null;
        }
        return new w6("https://".concat(str2), v6Var.a, v6Var2.a, v6Var.c, v6Var2.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(w6 w6Var, h11 h11Var) {
        y6 y6Var;
        if (h11Var instanceof y6) {
            y6Var = (y6) h11Var;
            int i = y6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                y6Var.n = i - Integer.MIN_VALUE;
            } else {
                y6Var = new y6(this, h11Var);
            }
        } else {
            y6Var = new y6(this, h11Var);
        }
        Object objU = y6Var.l;
        int i2 = y6Var.n;
        if (i2 == 0) {
            et2.M(objU);
            fr2 fr2Var = this.n;
            if (fr2Var == null) {
                qp2.m0("repository");
                throw null;
            }
            String str = w6Var.a;
            y6Var.k = w6Var;
            y6Var.n = 1;
            objU = fr2Var.u(str, y6Var);
            Object obj = e31.k;
            if (objU == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w6Var = y6Var.k;
            et2.M(objU);
        }
        FillResponse.Builder builder = new FillResponse.Builder();
        for (sr1 sr1Var : (List) objU) {
            hg hgVar = this.o;
            if (hgVar == null) {
                qp2.m0("cipher");
                throw null;
            }
            byte[] bArr = sr1Var.d;
            String str2 = sr1Var.c;
            char[] cArrA = hgVar.a(bArr, sr1Var.e);
            try {
                RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.simple_list_item_1);
                remoteViews.setTextViewText(R.id.text1, str2 + " · " + sr1Var.b);
                Dataset datasetBuild = new Dataset.Builder(remoteViews).setValue(w6Var.b, AutofillValue.forText(str2)).setValue(w6Var.c, AutofillValue.forText(new String(cArrA))).build();
                datasetBuild.getClass();
                Arrays.fill(cArrA, 0, cArrA.length, (char) 0);
                builder.addDataset(datasetBuild);
            } catch (Throwable th) {
                Arrays.fill(cArrA, 0, cArrA.length, (char) 0);
                throw th;
            }
        }
        builder.setSaveInfo(new SaveInfo.Builder(9, new AutofillId[]{w6Var.b, w6Var.c}).build());
        FillResponse fillResponseBuild = builder.build();
        fillResponseBuild.getClass();
        return fillResponseBuild;
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        if (this.k == null) {
            synchronized (this.l) {
                try {
                    if (this.k == null) {
                        this.k = new ao5(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.k.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(String str, String str2, String str3, h11 h11Var) {
        b7 b7Var;
        String str4;
        String str5;
        String str6;
        Object next;
        if (h11Var instanceof b7) {
            b7Var = (b7) h11Var;
            int i = b7Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7Var.p = i - Integer.MIN_VALUE;
            } else {
                b7Var = new b7(this, h11Var);
            }
        } else {
            b7Var = new b7(this, h11Var);
        }
        Object objU = b7Var.n;
        int i2 = b7Var.p;
        Object obj = e31.k;
        nm6 nm6Var = nm6.a;
        if (i2 == 0) {
            et2.M(objU);
            fr2 fr2Var = this.n;
            if (fr2Var == null) {
                qp2.m0("repository");
                throw null;
            }
            b7Var.k = str;
            str4 = str2;
            b7Var.l = str4;
            str5 = str3;
            b7Var.m = str5;
            b7Var.p = 1;
            objU = fr2Var.u(str, b7Var);
            if (objU != obj) {
                str6 = str;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objU);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str7 = b7Var.m;
        str4 = b7Var.l;
        String str8 = b7Var.k;
        et2.M(objU);
        str6 = str8;
        str5 = str7;
        Iterator it = ((Iterable) objU).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!qp2.o(((sr1) next).c, str4));
        sr1 sr1Var = (sr1) next;
        hg hgVar = this.o;
        if (hgVar == null) {
            qp2.m0("cipher");
            throw null;
        }
        char[] charArray = str5.toCharArray();
        charArray.getClass();
        ba1 ba1VarB = hgVar.b(charArray);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fr2 fr2Var2 = this.n;
        if (fr2Var2 == null) {
            qp2.m0("repository");
            throw null;
        }
        long j = sr1Var != null ? sr1Var.a : 0L;
        String strJ0 = j06.J0(320, str4);
        byte[] bArr = (byte[]) ba1VarB.l;
        byte[] bArr2 = (byte[]) ba1VarB.m;
        long j2 = sr1Var != null ? sr1Var.f : jCurrentTimeMillis;
        str6.getClass();
        b7Var.k = null;
        b7Var.l = null;
        b7Var.m = null;
        b7Var.p = 2;
        cj4 cj4Var = (cj4) fr2Var2.l;
        Object objC = le8.c(b7Var, new gl1((Object) cj4Var, (Object) new dj4(j, str6, strJ0, Arrays.copyOf(bArr, bArr.length), Arrays.copyOf(bArr2, bArr2.length), j2, jCurrentTimeMillis), (byte) 18), cj4Var.a, false, true);
        if (objC != obj) {
            objC = nm6Var;
        }
        if (objC != obj) {
            objC = nm6Var;
        }
        return objC == obj ? obj : nm6Var;
    }

    @Override // android.service.autofill.AutofillService, android.app.Service
    public final void onCreate() {
        if (!this.m) {
            this.m = true;
            z41 z41Var = ((x41) ((c7) c())).a;
            this.n = new fr2((Object) q5.m((AiBrowserDatabase) z41Var.m.get()), (byte) 19);
            this.o = (hg) z41Var.D.get();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        qp2.u(this.p, null);
        super.onDestroy();
    }

    @Override // android.service.autofill.AutofillService
    public final void onFillRequest(FillRequest fillRequest, CancellationSignal cancellationSignal, FillCallback fillCallback) {
        fillRequest.getClass();
        cancellationSignal.getClass();
        fillCallback.getClass();
        List<FillContext> fillContexts = fillRequest.getFillContexts();
        fillContexts.getClass();
        FillContext fillContext = (FillContext) is0.O0(fillContexts);
        w6 w6VarE = fillContext != null ? e(fillContext) : null;
        if (w6VarE == null || cancellationSignal.isCanceled()) {
            fillCallback.onSuccess(null);
        } else {
            qp2.U(this.p, null, null, new z6(cancellationSignal, fillCallback, this, w6VarE, null), 3);
        }
    }

    @Override // android.service.autofill.AutofillService
    public final void onSaveRequest(SaveRequest saveRequest, SaveCallback saveCallback) {
        saveRequest.getClass();
        saveCallback.getClass();
        List<FillContext> fillContexts = saveRequest.getFillContexts();
        fillContexts.getClass();
        FillContext fillContext = (FillContext) is0.O0(fillContexts);
        w6 w6VarE = fillContext != null ? e(fillContext) : null;
        String str = w6VarE != null ? w6VarE.d : null;
        String str2 = w6VarE != null ? w6VarE.e : null;
        if (w6VarE == null || str == null || j06.o0(str) || str2 == null || str2.length() == 0) {
            saveCallback.onFailure("No complete web credential was provided.");
        } else {
            qp2.U(this.p, null, null, new a7(this, w6VarE, str, str2, saveCallback, (g11) null), 3);
        }
    }
}
