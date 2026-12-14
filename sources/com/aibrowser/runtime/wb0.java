package com.aibrowser.runtime;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import com.aibrowser.app.MainActivity;
import com.google.ai.edge.litertlm.R;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wb0 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ wb0(ArrayList arrayList, k15 k15Var, List list, int i, u73 u73Var) {
        this.k = (byte) 8;
        this.l = arrayList;
        this.m = k15Var;
        this.n = list;
        this.o = u73Var;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01b6  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Object a65Var;
        Object a65Var2;
        Object a65Var3;
        Object a65Var4;
        dk1 dk1Var;
        Object a65Var5;
        byte b = this.k;
        ik1 ik1Var = null;
        Object a65Var6 = nm6.a;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                uk ukVar = (uk) obj5;
                rd3 rd3Var = (rd3) obj4;
                Activity activity = (Activity) obj3;
                ga0 ga0Var = (ga0) obj2;
                ((ej1) obj).getClass();
                if (ukVar != null) {
                    u95 u95Var = new u95(ga0Var, (byte) 9);
                    oz5 oz5Var = ukVar.n;
                    if (ukVar.g) {
                        u95Var = null;
                    }
                    if (((u95) oz5Var.m) != u95Var) {
                        ti tiVar = (ti) oz5Var.n;
                        if (tiVar != null) {
                            tiVar.d(null, false);
                        }
                        oz5Var.m = u95Var;
                    }
                }
                vb0 vb0Var = new ld3() { // from class: com.aibrowser.runtime.vb0
                    public final /* synthetic */ Activity l;

                    public /* synthetic */ vb0() {
                        activity = activity;
                    }

                    @Override // com.aibrowser.runtime.ld3
                    public final void b(od3 od3Var, bd3 bd3Var) {
                        int i = rc0.a[bd3Var.ordinal()];
                        uk ukVar2 = ukVar;
                        if (i == 1) {
                            if (ukVar2 != null) {
                                ukVar2.o(activity);
                            }
                        } else if ((i == 2 || i == 3) && ukVar2 != null) {
                            ukVar2.o(null);
                        }
                    }
                };
                rd3Var.a(vb0Var);
                if (rd3Var.i.compareTo(cd3.n) >= 0 && ukVar != null) {
                    ukVar.o(activity);
                }
                return new jl(rd3Var, vb0Var, ukVar, (byte) 3);
            case 1:
                ku3 ku3Var = (ku3) obj5;
                Context context = (Context) obj4;
                ku3 ku3Var2 = (ku3) obj3;
                m15 m15Var = (m15) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                gh4 gh4Var = (gh4) ku3Var.getValue();
                if (gh4Var != null) {
                    if (zBooleanValue) {
                        try {
                            gh4 gh4VarR = uc0.R(context);
                            File file = (File) gh4VarR.k;
                            Uri uri = (Uri) gh4VarR.l;
                            ku3Var2.setValue(file);
                            Object obj6 = m15Var.k;
                            if (obj6 == null) {
                                qp2.m0("fileLaunchers");
                                throw null;
                            }
                            ((w90) obj6).b.a(uri);
                            a65Var2 = gh4VarR;
                            if (b65.a(a65Var2) != null) {
                                uc0.n(ku3Var, ku3Var2, gh4Var);
                            }
                        } catch (Throwable th) {
                            a65Var2 = new a65(th);
                        }
                    } else {
                        try {
                            Object obj7 = m15Var.k;
                            if (obj7 == null) {
                                qp2.m0("fileLaunchers");
                                throw null;
                            }
                            ((w90) obj7).a.a(((v90) gh4Var.l).b.toArray(new String[0]));
                            a65Var = a65Var6;
                            if (b65.a(a65Var) != null) {
                                uc0.n(ku3Var, ku3Var2, gh4Var);
                            }
                        } catch (Throwable th2) {
                            a65Var = new a65(th2);
                        }
                    }
                }
                return a65Var6;
            case 2:
                r46 r46Var = (r46) obj5;
                String str = (String) obj4;
                String str2 = (String) obj3;
                y80 y80Var = (y80) obj;
                y80Var.getClass();
                str.getClass();
                str2.getClass();
                qp2.U(b91.D(r46Var), null, null, new z6(r46Var, y80Var, str, str2, null, (byte) 9), 3);
                ((z72) obj2).a();
                return a65Var6;
            case 3:
                Context context2 = (Context) obj5;
                String str3 = (String) obj;
                str3.getClass();
                ((ClipboardManager) context2.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(context2.getString(R.string.browser_context_clipboard_label), str3));
                r46.k((r46) obj4, (String) obj3, null, 6);
                ((z72) obj2).a();
                return a65Var6;
            case 4:
                ej1 ej1Var = (ej1) obj;
                ej1Var.getClass();
                return new nc0((m15) obj4, (ku3) obj3, (ku3) obj2, (uk) obj5, ej1Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                j15 j15Var = (j15) obj5;
                la1 la1Var = (la1) obj2;
                mm mmVar = (mm) obj;
                float fFloatValue = ((Number) mmVar.e.getValue()).floatValue() - j15Var.k;
                float fA = ((ib3) obj4).a(fFloatValue);
                j15Var.k = ((Number) mmVar.e.getValue()).floatValue();
                ((j15) obj3).k = ((Number) mmVar.a.b.A(mmVar.f)).floatValue();
                if (Math.abs(fFloatValue - fA) > 0.5f) {
                    mmVar.a();
                }
                la1Var.getClass();
                return a65Var6;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                o82 o82Var = (o82) obj4;
                ku3 ku3Var3 = (ku3) obj3;
                g84 g84Var = (g84) obj2;
                jk1 jk1Var = (jk1) obj;
                jk1Var.getClass();
                String str4 = jk1Var.c;
                long j = jk1Var.a;
                String type = jk1Var.d;
                ff ffVar = ((tk1) obj5).b;
                Uri uriForDownloadedFile = ffVar.b.getUriForDownloadedFile(j);
                if (uriForDownloadedFile != null) {
                    if (type == null && (type = ffVar.a.getContentResolver().getType(uriForDownloadedFile)) == null) {
                        type = "application/octet-stream";
                    }
                    try {
                        InputStream inputStreamOpenInputStream = ((ContentResolver) ffVar.e.l).openInputStream(uriForDownloadedFile);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                byte[] bArr = new byte[8192];
                                int i = inputStreamOpenInputStream.read(bArr);
                                if (i < 0) {
                                    i = 0;
                                }
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                                inputStreamOpenInputStream.close();
                                a65Var4 = hk1.a(type, bArrCopyOf);
                                if (b65.a(a65Var4) != null) {
                                    a65Var4 = new dk1(false, "Downloaded content inspection failed.");
                                }
                                dk1Var = (dk1) a65Var4;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    t60.r(inputStreamOpenInputStream, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            dk1Var = new dk1(false, "Downloaded content could not be read.");
                        }
                    } catch (Throwable th5) {
                        a65Var4 = new a65(th5);
                    }
                    if (dk1Var.a) {
                        ik1Var = new ik1(uriForDownloadedFile, type);
                    }
                }
                if (ik1Var != null) {
                    Uri uri2 = ik1Var.a;
                    String str5 = ik1Var.b;
                    if (j06.G0(str5, ';').equalsIgnoreCase("application/pdf") || q06.U(str4, ".pdf", true)) {
                        o82Var.invoke(new ik1(uri2, "application/pdf"), str4);
                    } else {
                        String lowerCase = j06.K0(j06.G0(str5, ';')).toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (q06.c0(lowerCase, "audio/", false) || q06.c0(lowerCase, "video/", false)) {
                            ku3Var3.setValue(new gh4(ik1Var, str4));
                        } else {
                            try {
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW").setDataAndType(uri2, str5).addFlags(1);
                                intentAddFlags.getClass();
                                g84Var.a(intentAddFlags);
                                a65Var3 = a65Var6;
                            } catch (Throwable th6) {
                                a65Var3 = new a65(th6);
                            }
                            Throwable thA = b65.a(a65Var3);
                            if (thA != null) {
                                try {
                                    if (!(thA instanceof ActivityNotFoundException)) {
                                        throw thA;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                }
                return a65Var6;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                final ga0 ga0Var2 = (ga0) obj2;
                ku3 ku3Var4 = (ku3) obj5;
                Context context3 = (Context) obj;
                context3.getClass();
                final sk1 sk1Var = new sk1(context3, ga0Var2, ku3Var4);
                ((ku3) obj3).setValue(sk1Var);
                ba0 ba0Var = new ba0(ga0Var2, context3);
                ku3Var4.setValue(ba0Var);
                ba0Var.getMediaController().setAnchorView(sk1Var);
                sk1Var.setMediaController(ba0Var.getMediaController());
                sk1Var.setVideoURI(((ik1) obj4).a);
                sk1Var.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.aibrowser.runtime.ok1
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        mediaPlayer.setLooping(false);
                        if (ga0Var2.a()) {
                            sk1Var.start();
                        }
                    }
                });
                return sk1Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                List list = (List) obj5;
                k15 k15Var = (k15) obj4;
                List list2 = (List) obj3;
                u73 u73Var = (u73) obj2;
                ss4 ss4Var = (ss4) obj;
                d16 d16Var = ss4Var.e;
                int iD = d16Var != null ? d16Var.d() : 0;
                int iE = 0;
                for (int i2 = 0; i2 < iD; i2++) {
                    iE += (int) (u73Var.r == c74.k ? ss4Var.e(i2) & 4294967295L : ss4Var.e(i2) >> 32);
                }
                if (list != null) {
                    list.add(Integer.valueOf(iE));
                }
                if (k15Var.k != list2.size()) {
                    k15Var.k++;
                }
                return a65Var6;
            case lo8.a /* 9 */:
                j15 j15Var2 = (j15) obj5;
                yr3 yr3Var = (yr3) obj4;
                ff5 ff5Var = (ff5) obj3;
                kg kgVar = (kg) obj2;
                mm mmVar2 = (mm) obj;
                float fFloatValue2 = ((Number) mmVar2.e.getValue()).floatValue() - j15Var2.k;
                if (ir8.a(fFloatValue2)) {
                    if (((Boolean) kgVar.A(Float.valueOf(j15Var2.k))).booleanValue()) {
                        mmVar2.a();
                    }
                } else if (ir8.a(fFloatValue2 - yr3Var.c(ff5Var, fFloatValue2))) {
                    j15Var2.k += fFloatValue2;
                    if (((Boolean) kgVar.A(Float.valueOf(j15Var2.k))).booleanValue()) {
                        mmVar2.a();
                    }
                } else {
                    mmVar2.a();
                }
                return a65Var6;
            case lo8.b /* 10 */:
                pv3 pv3Var = (pv3) obj;
                pv3Var.getClass();
                ((i15) obj5).k = true;
                ((wv3) obj4).a((bw3) obj3, (Bundle) obj2, pv3Var, lq1.k);
                return a65Var6;
            case 11:
                l84 l84Var = (l84) obj5;
                j84 j84Var = (j84) obj4;
                z4 z4Var = (z4) ((ku3) obj3).getValue();
                k82 k82Var = (k82) ((ku3) obj2).getValue();
                l84Var.getClass();
                j84Var.getClass();
                z4Var.getClass();
                k82Var.getClass();
                j84Var.b(new wb0(l84Var, z4Var, obj, k82Var, (byte) 12));
                return a65Var6;
            case lo8.c /* 12 */:
                final l84 l84Var2 = (l84) obj5;
                z4 z4Var2 = (z4) obj4;
                k82 k82Var2 = (k82) obj;
                k82Var2.getClass();
                nf2 nf2Var = new nf2(k82Var2, (k82) obj2, (byte) 1);
                LinkedHashMap linkedHashMap = l84Var2.m;
                MainActivity mainActivity = l84Var2.k;
                if (l84Var2.o || l84Var2.n) {
                    lw.r("The external result host cannot launch in its current lifecycle state.");
                    return null;
                }
                k3 k3VarB = z4Var2.b(mainActivity, obj3);
                if (k3VarB != null) {
                    nf2Var.A(new b65(k3VarB.a));
                    return new zf();
                }
                Intent intentA = z4Var2.a(mainActivity, obj3);
                if (qp2.o(intentA.getAction(), "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")) {
                    lw.r("IntentSender is not an owned browser contract.");
                    return null;
                }
                final int i3 = l84Var2.l;
                if (i3 >= 65536) {
                    lw.r("The external result request-code namespace is exhausted.");
                    return null;
                }
                l84Var2.l = i3 + 1;
                linkedHashMap.put(Integer.valueOf(i3), new ow3(nf2Var, l84Var2, z4Var2));
                try {
                    if (qp2.o(intentA.getAction(), "androidx.activity.result.contract.action.REQUEST_PERMISSIONS")) {
                        String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                        if (stringArrayExtra == null) {
                            stringArrayExtra = new String[0];
                        }
                        mainActivity.requestPermissions(stringArrayExtra, i3);
                    } else {
                        Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                        intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                        mainActivity.startActivityForResult(intentA, i3, bundleExtra);
                    }
                } catch (Throwable th7) {
                    a65Var6 = new a65(th7);
                }
                if (b65.a(a65Var6) != null) {
                    linkedHashMap.remove(Integer.valueOf(i3));
                }
                et2.M(a65Var6);
                return new AutoCloseable() { // from class: com.aibrowser.runtime.k84
                    @Override // java.lang.AutoCloseable
                    public final void close() {
                        l84Var2.m.remove(Integer.valueOf(i3));
                    }
                };
            case 13:
                m40 m40Var = (m40) obj2;
                k82 k82Var3 = (k82) obj;
                k82Var3.getClass();
                sj3 sj3Var = (sj3) ((rm1) obj5).A(new p84(k82Var3, (f30) obj4, (nk1) obj3));
                try {
                    sj3Var.i(m40Var);
                    a65Var5 = new fg(sj3Var, (byte) 1);
                    break;
                } catch (Throwable th8) {
                    a65Var5 = new a65(th8);
                }
                if (b65.a(a65Var5) != null) {
                    sj3Var.j();
                }
                et2.M(a65Var5);
                return (AutoCloseable) a65Var5;
            default:
                z72 z72Var = (z72) obj4;
                ra6 ra6Var = (ra6) obj3;
                nc6 nc6Var = (nc6) obj2;
                z66 z66Var = (z66) obj;
                ((z72) obj5).a();
                if (z72Var != null ? ((Boolean) z72Var.a()).booleanValue() : true) {
                    z66Var.close();
                }
                ra6Var.z(nc6Var);
                return a65Var6;
        }
    }

    public /* synthetic */ wb0(m15 m15Var, ku3 ku3Var, ku3 ku3Var2, uk ukVar) {
        this.k = (byte) 4;
        this.m = m15Var;
        this.n = ku3Var;
        this.o = ku3Var2;
        this.l = ukVar;
    }

    public /* synthetic */ wb0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    public /* synthetic */ wb0(ga0 ga0Var, ku3 ku3Var, ik1 ik1Var, ku3 ku3Var2) {
        this.k = (byte) 7;
        this.o = ga0Var;
        this.l = ku3Var;
        this.m = ik1Var;
        this.n = ku3Var2;
    }
}
