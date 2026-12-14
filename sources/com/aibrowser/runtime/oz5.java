package com.aibrowser.runtime;

import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.aibrowser.core.database.AiBrowserDatabase;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oz5 implements a20, fw5, n36, e12, dw, xa5 {
    public static final oz5 o = new oz5((Object) null, (Object) null, (Object) null, (byte) 0);
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;

    public oz5(byte b) {
        this.k = b;
        switch (b) {
            case 18:
                String string = UUID.randomUUID().toString();
                string.getClass();
                xf0 xf0Var = xf0.n;
                this.l = pc2.h(string);
                this.m = ws3.f;
                this.n = new ArrayList();
                break;
            case 19:
                this.l = new kx();
                xy5 xy5VarM = rl3.m(null);
                this.m = xy5VarM;
                this.n = qp2.q(xy5VarM);
                break;
            case 20:
                lg3 lg3Var = lg3.c;
                this.l = lg3Var;
                this.m = lg3Var;
                this.n = lg3Var;
                break;
            default:
                j96 j96Var = new j96();
                j96Var.a = Float.NaN;
                this.l = j96Var;
                this.m = new z81();
                break;
        }
    }

    public static oz5 c(oz5 oz5Var, qz3 qz3Var, pb6 pb6Var, fa3 fa3Var, int i) {
        o53 o53Var = qz3Var;
        if ((i & 1) != 0) {
            o53Var = (o53) oz5Var.l;
        }
        if ((i & 2) != 0) {
            pb6Var = (pb6) oz5Var.m;
        }
        if ((i & 4) != 0) {
            fa3Var = (fa3) oz5Var.n;
        }
        return new oz5(o53Var, pb6Var, fa3Var, (byte) 0);
    }

    public void A(kr krVar, v35 v35Var) {
        Exception exc;
        Exception exc2;
        dt3 dt3Var = (dt3) this.l;
        int i = dt3Var.b;
        tt3 tt3Var = (tt3) this.m;
        tt3 tt3Var2 = new tt3();
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            try {
                try {
                    switch (dt3Var.c(i2)) {
                        case 0:
                            krVar.q();
                            i2 = i4;
                            break;
                        case 1:
                            int i5 = i3 + 1;
                            krVar.l(tt3Var.g(i3));
                            i3 = i5;
                            i2 = i4;
                            break;
                        case 2:
                            int i6 = i2 + 2;
                            i2 += 3;
                            krVar.o(dt3Var.c(i4), dt3Var.c(i6));
                            break;
                        case 3:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    krVar.n(dt3Var.c(i4), dt3Var.c(i7), dt3Var.c(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                    throw new ow0(tt3Var, tt3Var2, dt3Var, i2 - 1, exc);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                            }
                            break;
                        case 4:
                            krVar.f();
                            i2 = i4;
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            i2 += 2;
                            int i9 = i3 + 1;
                            krVar.j(dt3Var.c(i4), tt3Var.g(i3));
                            i3 = i9;
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            i2 += 2;
                            try {
                                dt3Var.c(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc2 = e3;
                                exc = exc2;
                                throw new ow0(tt3Var, tt3Var2, dt3Var, i2 - 1, exc);
                            }
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            int i11 = i3 + 1;
                            Object objG = tt3Var.g(i3);
                            objG.getClass();
                            pj6.S(2, objG);
                            i3 += 2;
                            krVar.p((o82) objG, tt3Var.g(i11));
                            i2 = i4;
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            Object obj = krVar.n;
                            if (obj instanceof mw0) {
                                mw0 mw0Var = (mw0) obj;
                                if (v35Var.f.j(mw0Var)) {
                                    mw0Var.d();
                                }
                            }
                            tt3Var2.a(obj);
                            krVar.m();
                            i2 = i4;
                            break;
                        default:
                            i2 = i4;
                            break;
                    }
                } catch (Exception e4) {
                    exc2 = e4;
                    i2 = i4;
                    exc = exc2;
                    throw new ow0(tt3Var, tt3Var2, dt3Var, i2 - 1, exc);
                }
            } catch (Throwable th) {
                krVar.s();
                throw th;
            }
        }
        if (i3 != tt3Var.b) {
            ix0.a("Applier operation size mismatch");
        }
        tt3Var.d();
        dt3Var.b = 0;
        krVar.s();
    }

    public Enum C(qv qvVar) {
        qs qsVar = (qs) this.l;
        qsVar.getClass();
        return qsVar.a(new char[0][], new hs(qsVar, null), qvVar);
    }

    public void D(File file) throws IOException {
        File canonicalFile = new File(((Context) this.l).getFilesDir(), "offline-pages").getCanonicalFile();
        canonicalFile.getClass();
        if (qp2.o(file.getParentFile(), canonicalFile)) {
            return;
        }
        lw.n("Offline archive escaped private storage.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(String str, h11 h11Var) {
        t24 t24Var;
        Object a65Var;
        if (h11Var instanceof t24) {
            t24Var = (t24) h11Var;
            int i = t24Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                t24Var.m = i - Integer.MIN_VALUE;
            } else {
                t24Var = new t24(this, h11Var);
            }
        } else {
            t24Var = new t24(this, h11Var);
        }
        Object objJ = t24Var.k;
        int i2 = t24Var.m;
        boolean z = true;
        if (i2 == 0) {
            et2.M(objJ);
            ln3 ln3Var = (ln3) this.m;
            t24Var.m = 1;
            objJ = ln3Var.j(str, t24Var);
            e31 e31Var = e31.k;
            if (objJ == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objJ);
        }
        l24 l24Var = (l24) objJ;
        if (l24Var == null) {
            return null;
        }
        try {
            File canonicalFile = new File(l24Var.d).getCanonicalFile();
            canonicalFile.getClass();
            D(canonicalFile);
            if (!canonicalFile.isFile() || canonicalFile.length() <= 0) {
                z = false;
            }
            a65Var = Boolean.valueOf(z);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object obj = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj;
        }
        if (((Boolean) a65Var).booleanValue()) {
            return l24Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    public Object F(uk ukVar, String str, String str2, h11 h11Var) throws IOException {
        u24 u24Var;
        Object a65Var;
        File file;
        String string;
        String str3;
        File file2;
        String str4;
        String str5;
        oz5 oz5Var = this;
        String str6 = str;
        if (h11Var instanceof u24) {
            u24Var = (u24) h11Var;
            int i = u24Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                u24Var.s = i - Integer.MIN_VALUE;
            } else {
                u24Var = new u24(oz5Var, h11Var);
            }
        } else {
            u24Var = new u24(oz5Var, h11Var);
        }
        Object objO0 = u24Var.q;
        int i2 = u24Var.s;
        e31 e31Var = e31.k;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    oz5Var = u24Var.o;
                    File file3 = u24Var.n;
                    string = u24Var.m;
                    str4 = u24Var.l;
                    String str7 = u24Var.k;
                    et2.M(objO0);
                    str3 = str7;
                    file2 = file3;
                } else {
                    if (i2 != 2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a65Var = u24Var.p;
                    File file4 = u24Var.n;
                    et2.M(objO0);
                    file = file4;
                }
                if (b65.a(a65Var) != null) {
                    file.delete();
                }
                et2.M(a65Var);
                return a65Var;
            }
            et2.M(objO0);
            if (!q06.c0(str6, "https://", false) && !q06.c0(str6, "http://", false)) {
                lw.n("Only web pages can be saved offline.");
                return null;
            }
            string = UUID.randomUUID().toString();
            string.getClass();
            File canonicalFile = new File(((Context) oz5Var.l).getFilesDir(), "offline-pages").getCanonicalFile();
            canonicalFile.getClass();
            canonicalFile.mkdirs();
            File file5 = new File(canonicalFile, string.concat(".mht"));
            try {
                String absolutePath = file5.getAbsolutePath();
                absolutePath.getClass();
                u24Var.k = str6;
                u24Var.l = str2;
                u24Var.m = string;
                u24Var.n = file5;
                u24Var.o = oz5Var;
                u24Var.s = 1;
                ukVar.getClass();
                za1 za1Var = ui1.a;
                objO0 = qp2.o0(mk3.a.p, new w(ukVar, absolutePath, null, (byte) 11), u24Var);
                if (objO0 != e31Var) {
                    str3 = str6;
                    file2 = file5;
                    str4 = str2;
                }
                return e31Var;
            } catch (Throwable th) {
                th = th;
                str6 = file5;
                a65Var = new a65(th);
                file = str6;
            }
            String str8 = string;
            File canonicalFile2 = new File((String) objO0).getCanonicalFile();
            canonicalFile2.getClass();
            oz5Var.D(canonicalFile2);
            if (!canonicalFile2.isFile() || canonicalFile2.length() <= 0) {
                throw new IOException("The offline page archive is empty.");
            }
            String string2 = j06.K0(str4).toString();
            if (j06.o0(string2)) {
                str5 = string2;
                str5 = str3;
            }
            str5 = string2;
            String strJ0 = j06.J0(500, str5);
            String absolutePath2 = canonicalFile2.getAbsolutePath();
            absolutePath2.getClass();
            l24 l24Var = new l24(str8, str3, strJ0, absolutePath2, canonicalFile2.length(), ((Clock) oz5Var.n).millis());
            ln3 ln3Var = (ln3) oz5Var.m;
            u24Var.k = null;
            u24Var.l = null;
            u24Var.m = null;
            u24Var.n = file2;
            u24Var.o = null;
            u24Var.p = l24Var;
            u24Var.s = 2;
            if (ln3Var.z(l24Var, u24Var) != e31Var) {
                a65Var = l24Var;
                file = file2;
                if (b65.a(a65Var) != null) {
                    file.delete();
                }
                et2.M(a65Var);
                return a65Var;
            }
            return e31Var;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void G(h00 h00Var, int i, boolean z) {
        f00 f00Var = (f00) this.n;
        Context context = (Context) this.l;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = h00Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ot4 ot4Var = h00Var.c;
        adler32.update(byteBufferAllocate.putInt(pt4.a(ot4Var)).array());
        byte[] bArr = h00Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    dq8.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", h00Var);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((za5) this.m).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(pt4.a(ot4Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(f00Var.a(ot4Var, jLongValue, i));
            Set set = ((g00) f00Var.b.get(ot4Var)).c;
            if (set.contains(jd5.k)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(jd5.m)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(jd5.l)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", pt4.a(ot4Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Log.d("TransportRuntime.JobInfoScheduler", String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", h00Var, Integer.valueOf(value), Long.valueOf(f00Var.a(ot4Var, jLongValue, i)), lValueOf, Integer.valueOf(i)));
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void H(mg3 mg3Var) {
        this.l = mg3Var.a;
        this.n = mg3Var.c;
        this.m = mg3Var.b;
    }

    public void J(mg3 mg3Var, mg3 mg3Var2) {
        Object value;
        mo0 mo0Var;
        mo0 mo0Var2;
        nt0 nt0Var;
        mo0 mo0Var3;
        xy5 xy5Var = (xy5) this.m;
        do {
            value = xy5Var.getValue();
            nt0 nt0Var2 = (nt0) value;
            mg3Var.getClass();
            mo0 mo0Var4 = mg3Var.a;
            mo0 mo0Var5 = lg3.c;
            if (nt0Var2 == null || (mo0Var = nt0Var2.a) == null) {
                mo0Var = mo0Var5;
            }
            mo0 mo0VarA = lr8.a(mo0Var, mo0Var4, mo0Var4, mg3Var2 != null ? mg3Var2.a : null);
            if (nt0Var2 == null || (mo0Var2 = nt0Var2.b) == null) {
                mo0Var2 = mo0Var5;
            }
            mo0 mo0VarA2 = lr8.a(mo0Var2, mo0Var4, mg3Var.b, mg3Var2 != null ? mg3Var2.b : null);
            if (nt0Var2 != null && (mo0Var3 = nt0Var2.c) != null) {
                mo0Var5 = mo0Var3;
            }
            nt0Var = new nt0(mo0VarA, mo0VarA2, lr8.a(mo0Var5, mo0Var4, mg3Var.c, mg3Var2 != null ? mg3Var2.c : null), mg3Var, mg3Var2);
            if (qp2.o(nt0Var2, nt0Var)) {
                return;
            }
        } while (!xy5Var.h(value, nt0Var));
        Iterator it = ((kx) this.l).iterator();
        while (it.hasNext()) {
            ((k82) it.next()).A(nt0Var);
        }
    }

    public void K(ng3 ng3Var, mo0 mo0Var) {
        ng3Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            this.l = mo0Var;
            return;
        }
        if (iOrdinal == 1) {
            this.m = mo0Var;
        } else if (iOrdinal == 2) {
            this.n = mo0Var;
        } else {
            bv1.p();
        }
    }

    public void L(ls2 ls2Var, o82 o82Var) {
        AutoCloseable zfVar;
        boolean zIsTerminated;
        ti tiVar = (ti) this.n;
        boolean z = false;
        if (tiVar != null) {
            tiVar.d(null, false);
        }
        u95 u95Var = (u95) this.m;
        if (u95Var != null) {
            ga0 ga0Var = (ga0) u95Var.l;
            if (ga0Var.a()) {
                ti tiVar2 = new ti();
                u95Var.getClass();
                tiVar2.e = this;
                tiVar2.b = o82Var;
                this.n = tiVar2;
                AutoCloseable autoCloseableB = ga0Var.b(new s6(tiVar2, (byte) 8));
                if (tiVar2.a) {
                    if (autoCloseableB instanceof AutoCloseable) {
                        autoCloseableB.close();
                        return;
                    }
                    if (!(autoCloseableB instanceof ExecutorService)) {
                        zu3.m();
                        return;
                    }
                    ExecutorService executorService = (ExecutorService) autoCloseableB;
                    if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                        return;
                    }
                    executorService.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
                tiVar2.c = autoCloseableB;
                try {
                    eh0 eh0Var = (eh0) this.l;
                    if (eh0Var != null) {
                        g8 g8Var = new g8(tiVar2, u95Var, this, (byte) 5);
                        Activity activity = (Activity) ((WeakReference) eh0Var.m).get();
                        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
                            g8Var.invoke(Boolean.FALSE, null);
                            zfVar = new zf();
                        } else {
                            zfVar = (AutoCloseable) ((p82) eh0Var.l).f(activity, ls2Var, g8Var);
                        }
                    } else {
                        zfVar = null;
                    }
                    if (zfVar == null) {
                        tiVar2.d(null, false);
                        return;
                    } else if (tiVar2.a) {
                        ps4.v(zfVar);
                        return;
                    } else {
                        tiVar2.d = zfVar;
                        return;
                    }
                } catch (Exception unused2) {
                    tiVar2.d(null, false);
                    return;
                }
            }
        }
        o82Var.invoke(Boolean.FALSE, null);
    }

    public mg3 M() {
        return new mg3((mo0) this.l, (mo0) this.m, (mo0) this.n);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public pn6 N(u15 u15Var, qs2 qs2Var, boolean z) {
        mt4 mt4VarC;
        o oVar = (o) this.l;
        is2 is2Var = (is2) oVar.l;
        boolean z2 = qs2Var.d;
        n25 n25Var = u15Var.b;
        l25 l25Var = n25Var instanceof l25 ? (l25) n25Var : null;
        if (l25Var != null) {
            Class cls = l25Var.a;
            if (cls.equals(Void.TYPE)) {
                mt4VarC = null;
            } else {
                mt4VarC = cx2.b(cls.getName()).c();
            }
        } else {
            mt4VarC = null;
        }
        k83 k83Var = new k83(oVar, u15Var, true);
        if (mt4VarC != null) {
            zr5 zr5VarR = is2Var.h.n.r(mt4VarC);
            s43 s43VarJ = u98.j(zr5VarR, new yn(new wn[]{zr5VarR.getAnnotations(), k83Var}));
            s43VarJ.getClass();
            zr5 zr5Var = (zr5) s43VarJ;
            return z2 ? zr5Var : yo8.a(zr5Var, zr5Var.s0(true));
        }
        s43 s43VarO = O(n25Var, nm8.a(ik6.l, z2, null, 6));
        yp6 yp6Var = yp6.m;
        yp6 yp6Var2 = yp6.o;
        if (!z2) {
            return yo8.a(is2Var.h.n.i(yp6Var, s43VarO, k83Var), is2Var.h.n.i(yp6Var2, s43VarO, k83Var).s0(true));
        }
        if (z) {
            yp6Var = yp6Var2;
        }
        return is2Var.h.n.i(yp6Var, s43VarO, k83Var);
    }

    public s43 O(n25 n25Var, qs2 qs2Var) {
        is2 is2Var = (is2) ((o) this.l).l;
        if (n25Var instanceof l25) {
            Class cls = ((l25) n25Var).a;
            mt4 mt4VarC = cls.equals(Void.TYPE) ? null : cx2.b(cls.getName()).c();
            return mt4VarC != null ? is2Var.h.n.t(mt4VarC) : is2Var.h.n.x();
        }
        boolean z = false;
        if (!(n25Var instanceof c25)) {
            if (n25Var instanceof u15) {
                return N((u15) n25Var, qs2Var, false);
            }
            if (n25Var instanceof q25) {
                n25 n25VarC = ((q25) n25Var).c();
                return n25VarC != null ? O(n25VarC, qs2Var) : is2Var.h.n.n();
            }
            if (n25Var == null) {
                return is2Var.h.n.n();
            }
            b35.g("Unsupported type: ", n25Var);
            return null;
        }
        c25 c25Var = (c25) n25Var;
        Type type = c25Var.a;
        if (!qs2Var.d && qs2Var.a != ik6.k) {
            z = true;
        }
        boolean zD = c25Var.d();
        vu1 vu1Var = vu1.m;
        if (!zD && !z) {
            zr5 zr5VarB = b(c25Var, qs2Var, null);
            return zr5VarB != null ? zr5VarB : xu1.c(vu1Var, type.toString());
        }
        zr5 zr5VarB2 = b(c25Var, qs2.a(qs2Var, ss2.m, false, null, null, 61), null);
        if (zr5VarB2 == null) {
            return xu1.c(vu1Var, type.toString());
        }
        zr5 zr5VarB3 = b(c25Var, qs2.a(qs2Var, ss2.l, false, null, null, 61), zr5VarB2);
        if (zr5VarB3 == null) {
            return xu1.c(vu1Var, type.toString());
        }
        if (!zD) {
            return yo8.a(zr5VarB2, zr5VarB3);
        }
        yy4 yy4Var = new yy4(zr5VarB2, zr5VarB3);
        u43.a.b(zr5VarB2, zr5VarB3);
        return yy4Var;
    }

    public Enum P(char[] cArr, char[] cArr2, rv rvVar) {
        qs qsVar = (qs) this.l;
        qsVar.getClass();
        return qsVar.a(new char[][]{cArr, cArr2}, new zr(qsVar, null, (byte) 2), rvVar);
    }

    public Enum Q(char[] cArr, sv svVar) {
        qs qsVar = (qs) this.l;
        qsVar.getClass();
        return qsVar.a(new char[][]{cArr}, new zr(qsVar, null, (byte) 3), svVar);
    }

    public Object a(String str, y7 y7Var, String str2, g11 g11Var) {
        if (j06.o0(str2)) {
            lw.n("AI chat messages cannot be blank.");
            return null;
        }
        Object objR = y75.R(g11Var, new m75(this, str, y7Var, str2, ((Clock) this.n).millis(), null), (AiBrowserDatabase) this.l);
        return objR == e31.k ? objR : nm6.a;
    }

    @Override // com.aibrowser.runtime.xa5
    public Object apply(Object obj) {
        za5 za5Var;
        String str;
        int i;
        long jInsert;
        String str2 = "bytes";
        int i2 = 0;
        int i3 = 1;
        Object obj2 = null;
        switch (this.k) {
            case 28:
                za5 za5Var2 = (za5) this.l;
                ArrayList arrayList = (ArrayList) this.m;
                h00 h00Var = (h00) this.n;
                Cursor cursor = (Cursor) obj;
                cr1 cr1Var = za5.o;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(i2);
                    int i4 = cursor.getInt(7) != 0 ? i3 : i2;
                    lc lcVar = new lc();
                    lcVar.p = new HashMap();
                    String string = cursor.getString(i3);
                    if (string == null) {
                        Object obj3 = obj2;
                        zu3.f("Null transportName");
                        return obj3;
                    }
                    lcVar.k = string;
                    lcVar.n = Long.valueOf(cursor.getLong(2));
                    lcVar.o = Long.valueOf(cursor.getLong(3));
                    if (i4 != 0) {
                        String string2 = cursor.getString(4);
                        lcVar.m = new yq1(string2 == null ? za5.o : new cr1(string2), cursor.getBlob(5));
                        za5Var = za5Var2;
                        str = str2;
                        i = i2;
                    } else {
                        String string3 = cursor.getString(4);
                        cr1 cr1Var2 = string3 == null ? za5.o : new cr1(string3);
                        Cursor cursorQuery = za5Var2.a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            cr1 cr1Var3 = za5.o;
                            ArrayList arrayList2 = new ArrayList();
                            int length = i2;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(i2);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr = new byte[length];
                            int i5 = i2;
                            int length2 = i5;
                            while (i5 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i5);
                                za5 za5Var3 = za5Var2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i5++;
                                za5Var2 = za5Var3;
                                str2 = str3;
                            }
                            za5Var = za5Var2;
                            str = str2;
                            i = 0;
                            cursorQuery.close();
                            lcVar.m = new yq1(cr1Var2, bArr);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        lcVar.l = Integer.valueOf(cursor.getInt(6));
                    }
                    arrayList.add(new e00(j, h00Var, lcVar.h()));
                    i2 = i;
                    obj2 = obj2;
                    za5Var2 = za5Var;
                    str2 = str;
                    i3 = 1;
                }
                return obj2;
            default:
                za5 za5Var4 = (za5) this.l;
                h00 h00Var2 = (h00) this.m;
                xz xzVar = (xz) this.n;
                yq1 yq1Var = xzVar.c;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                cr1 cr1Var4 = za5.o;
                long jSimpleQueryForLong = za5Var4.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * za5Var4.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                yz yzVar = za5Var4.n;
                if (jSimpleQueryForLong >= yzVar.a) {
                    return -1L;
                }
                Long lB = za5.b(sQLiteDatabase, h00Var2);
                if (lB != null) {
                    jInsert = lB.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", h00Var2.a);
                    contentValues.put("priority", Integer.valueOf(pt4.a(h00Var2.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = h00Var2.b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i6 = yzVar.e;
                byte[] bArr4 = yq1Var.b;
                boolean z = bArr4.length <= i6;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", xzVar.a);
                contentValues2.put("timestamp_ms", Long.valueOf(xzVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(xzVar.e));
                contentValues2.put("payload_encoding", yq1Var.a.a);
                contentValues2.put("code", xzVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr4 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i6));
                    while (i3 <= iCeil) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i3 - 1) * i6, Math.min(i3 * i6, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i3));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                        i3++;
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(xzVar.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.aibrowser.runtime.zi6] */
    public zr5 b(c25 c25Var, qs2 qs2Var, zr5 zr5Var) {
        ui6 ui6VarB;
        o oVar;
        ui6 ui6Var;
        zr5 zr5Var2;
        zi6 zi6VarM;
        zi6 zi6Var;
        Iterator it;
        List list;
        boolean z;
        Object jy5Var;
        o oVar2;
        Object next;
        List listJ1;
        oz5 oz5Var;
        zi6 zi6Var2;
        zj6 zj6VarH;
        uq3 uq3VarJ;
        yp6 yp6VarD;
        oz5 oz5Var2 = this;
        c25 c25Var2 = c25Var;
        qs2 qs2Var2 = qs2Var;
        ik6 ik6Var = qs2Var2.a;
        ss2 ss2Var = qs2Var2.b;
        boolean z2 = qs2Var2.d;
        o oVar3 = (o) oz5Var2.l;
        is2 is2Var = (is2) oVar3.l;
        if (zr5Var == null || (ui6VarB = zr5Var.n0()) == null) {
            ui6VarB = d98.b(new k83(oVar3, c25Var2, false));
        }
        br2 br2Var = c25Var2.b;
        boolean z3 = br2Var instanceof a25;
        yp6 yp6Var = yp6.o;
        ik6 ik6Var2 = ik6.k;
        boolean z4 = false;
        ss2 ss2Var2 = ss2.m;
        if (z3) {
            a25 a25Var = (a25) br2Var;
            zr5Var2 = null;
            c62 c62VarC = a25Var.c();
            if (c62VarC == null) {
                bv1.k("Class type should have a FQ name: ", br2Var);
                return null;
            }
            if (z2 && c62VarC.equals(xs2.a)) {
                l35 l35Var = is2Var.i;
                yz2 yz2Var = l35.d[0];
                yz2Var.getClass();
                cv3 cv3VarE = cv3.e(tb8.a(yz2Var.getName()));
                ui6Var = ui6VarB;
                oVar = oVar3;
                pq0 pq0VarB = ((um3) l35Var.b.getValue()).b(cv3VarE, ez3.l);
                uq3 uq3Var = pq0VarB instanceof uq3 ? (uq3) pq0VarB : null;
                uq3VarJ = uq3Var == null ? l35Var.a.w(new aq0(ey5.i, cv3VarE), qp2.V(1)) : uq3Var;
            } else {
                oVar = oVar3;
                ui6Var = ui6VarB;
                y23 y23Var = is2Var.h.n;
                y23Var.getClass();
                aq0 aq0VarG = os2.g(c62VarC);
                uq3VarJ = aq0VarG != null ? y23Var.j(aq0VarG.a()) : null;
                if (uq3VarJ == null) {
                    uq3VarJ = null;
                } else if (os2.k.containsKey(rf1.f(uq3VarJ))) {
                    if (ss2Var == ss2Var2 || ik6Var == ik6Var2) {
                        uq3VarJ = pc2.c(uq3VarJ);
                    } else {
                        n25 n25Var = (n25) is0.O0(c25Var2.c());
                        q25 q25Var = n25Var instanceof q25 ? (q25) n25Var : null;
                        if (q25Var != null && q25Var.c() != null) {
                            Type[] upperBounds = q25Var.a.getUpperBounds();
                            upperBounds.getClass();
                            if (qp2.o(ix.K0(upperBounds), Object.class)) {
                                d62 d62VarF = rf1.f(uq3VarJ);
                                String str = os2.a;
                                c62 c62VarI = os2.i(d62VarF);
                                if (c62VarI == null) {
                                    lw.v("Given class ", uq3VarJ, " is not a read-only collection");
                                    return null;
                                }
                                List listG = tf1.e(uq3VarJ).j(c62VarI).m().g();
                                listG.getClass();
                                tj6 tj6Var = (tj6) is0.O0(listG);
                                if (tj6Var != null && (yp6VarD = tj6Var.D()) != null && yp6VarD != yp6Var) {
                                    uq3VarJ = pc2.c(uq3VarJ);
                                }
                            }
                        }
                    }
                }
            }
            if (uq3VarJ == null) {
                fr2 fr2Var = (fr2) is2Var.f.l;
                if (fr2Var == null) {
                    qp2.m0("resolver");
                    throw null;
                }
                uq3VarJ = fr2Var.C(a25Var);
            }
            if (uq3VarJ == null || (zi6VarM = uq3VarJ.m()) == null) {
                b35.c("Type not found: ", c25Var2.a);
                return null;
            }
        } else {
            oVar = oVar3;
            ui6Var = ui6VarB;
            zr5Var2 = null;
            if (!(br2Var instanceof o25)) {
                lw.o("Unknown classifier kind: ", br2Var);
                return null;
            }
            tj6 tj6VarU = ((wj6) oz5Var2.m).U((o25) br2Var);
            zi6VarM = tj6VarU != null ? tj6VarU.m() : null;
        }
        if (zi6VarM == null) {
            return zr5Var2;
        }
        boolean z5 = (ss2Var == ss2Var2 || z2 || ik6Var == ik6Var2) ? false : true;
        if (qp2.o(zr5Var != null ? zr5Var.o0() : zr5Var2, zi6VarM) && !c25Var2.d() && z5) {
            return zr5Var.s0(true);
        }
        boolean z6 = true;
        if (!c25Var2.d()) {
            if (c25Var2.c().isEmpty()) {
                List listG2 = zi6VarM.g();
                listG2.getClass();
                if (listG2.isEmpty()) {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
        }
        List<tj6> listG3 = zi6VarM.g();
        listG3.getClass();
        if (z6) {
            ArrayList arrayList = new ArrayList(js0.p0(listG3, 10));
            for (tj6 tj6Var2 : listG3) {
                if (u98.g(tj6Var2, zr5Var2, qs2Var2.e)) {
                    zj6VarH = lk6.k(tj6Var2, qs2Var2);
                    zi6Var2 = zi6VarM;
                    oz5Var = oz5Var2;
                } else {
                    zi6 zi6Var3 = zi6VarM;
                    oz5Var = oz5Var2;
                    zi6Var2 = zi6Var3;
                    zj6VarH = sr8.h(tj6Var2, qs2.a(qs2Var, null, c25Var.d(), null, null, 59), (d14) oz5Var.n, new ic3(is2Var.a, new ws2(oz5Var2, tj6Var2, qs2Var, zi6Var3, c25Var2)));
                }
                arrayList.add(zj6VarH);
                c25Var2 = c25Var;
                qs2Var2 = qs2Var;
                oz5Var2 = oz5Var;
                zi6VarM = zi6Var2;
                zr5Var2 = null;
            }
            zi6Var = zi6VarM;
            listJ1 = arrayList;
        } else {
            zi6Var = zi6VarM;
            if (listG3.size() != c25Var.c().size()) {
                ArrayList arrayList2 = new ArrayList(js0.p0(listG3, 10));
                Iterator it2 = listG3.iterator();
                while (it2.hasNext()) {
                    String strB = ((tj6) it2.next()).getName().b();
                    strB.getClass();
                    arrayList2.add(new jy5(xu1.c(vu1.C, strB)));
                }
                listJ1 = is0.j1(arrayList2);
            } else {
                kk2 kk2VarO1 = is0.o1(c25Var.c());
                ArrayList arrayList3 = new ArrayList(js0.p0(kk2VarO1, 10));
                Iterator it3 = kk2VarO1.iterator();
                while (true) {
                    x0 x0Var = (x0) it3;
                    if (((Iterator) x0Var.m).hasNext()) {
                        jk2 jk2Var = (jk2) x0Var.next();
                        int i = jk2Var.a;
                        n25 n25Var2 = (n25) jk2Var.b;
                        listG3.size();
                        tj6 tj6Var3 = (tj6) listG3.get(i);
                        ik6 ik6Var3 = ik6.l;
                        qs2 qs2VarA = nm8.a(ik6Var3, z4, null, 7);
                        tj6Var3.getClass();
                        boolean z7 = n25Var2 instanceof q25;
                        yp6 yp6Var2 = yp6.m;
                        if (z7) {
                            q25 q25Var2 = (q25) n25Var2;
                            n25 n25VarC = q25Var2.c();
                            Type[] upperBounds2 = q25Var2.a.getUpperBounds();
                            upperBounds2.getClass();
                            yp6 yp6Var3 = !qp2.o(ix.K0(upperBounds2), Object.class) ? yp6Var : yp6.n;
                            if (n25VarC == null || !(tj6Var3.D() == yp6Var2 || yp6Var3 == tj6Var3.D())) {
                                it = it3;
                                list = listG3;
                                oVar2 = oVar;
                                z = false;
                                jy5Var = lk6.k(tj6Var3, qs2VarA);
                            } else {
                                if (q25Var2.c() == null) {
                                    lw.n("Nullability annotations on unbounded wildcards aren't supported");
                                    return null;
                                }
                                oVar2 = oVar;
                                Iterator it4 = new k83(oVar2, q25Var2, false).iterator();
                                while (true) {
                                    ez1 ez1Var = (ez1) it4;
                                    if (!ez1Var.hasNext()) {
                                        it = it3;
                                        list = listG3;
                                        next = null;
                                        break;
                                    }
                                    next = ez1Var.next();
                                    jn jnVar = (jn) next;
                                    it = it3;
                                    c62[] c62VarArr = fs2.b;
                                    list = listG3;
                                    int length = c62VarArr.length;
                                    int i2 = 0;
                                    while (i2 < length) {
                                        int i3 = i2;
                                        int i4 = length;
                                        if (qp2.o(jnVar.e(), c62VarArr[i3])) {
                                            break;
                                        }
                                        i2 = i3 + 1;
                                        length = i4;
                                    }
                                    it3 = it;
                                    listG3 = list;
                                }
                                jn jnVar2 = (jn) next;
                                z = false;
                                s43 s43VarO = oz5Var2.O(n25VarC, nm8.a(ik6Var3, false, null, 7));
                                if (jnVar2 != null) {
                                    ArrayList arrayListS0 = is0.S0(s43VarO.getAnnotations(), jnVar2);
                                    s43VarO = u98.j(s43VarO, arrayListS0.isEmpty() ? pm8.m : new yn(arrayListS0, (byte) 0));
                                }
                                jy5Var = u98.c(s43VarO, yp6Var3, tj6Var3);
                            }
                            oVar = oVar2;
                        } else {
                            it = it3;
                            list = listG3;
                            z = false;
                            jy5Var = new jy5(oz5Var2.O(n25Var2, qs2VarA), yp6Var2);
                        }
                        arrayList3.add(jy5Var);
                        it3 = it;
                        z4 = z;
                        listG3 = list;
                    } else {
                        listJ1 = is0.j1(arrayList3);
                    }
                }
            }
        }
        return yo8.c(ui6Var, zi6Var, listJ1, z5);
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) {
        kd1Var.getClass();
        hd1[] hd1VarArr = (hd1[]) this.l;
        k82 k82Var = (k82) this.m;
        ArrayList arrayList = kd1Var.d;
        arrayList.add(null);
        try {
            ArrayList arrayList2 = new ArrayList();
            while (arrayList2.size() < hd1VarArr.length) {
                arrayList2.add(hd1VarArr[arrayList2.size()].e(kd1Var));
            }
            if (kd1Var.c() == null) {
                Object objA = k82Var.A(arrayList2);
                arrayList.remove(arrayList.size() - 1);
                return objA;
            }
            throw new ProtocolException("unexpected " + kd1Var.c() + " at " + kd1Var);
        } catch (Throwable th) {
            arrayList.remove(arrayList.size() - 1);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        ab1 ab1Var = (ab1) this.l;
        h00 h00Var = (h00) this.m;
        xz xzVar = (xz) this.n;
        za5 za5Var = ab1Var.d;
        za5Var.getClass();
        Log.d("TransportRuntime.SQLiteEventStore", "Storing event with priority=" + h00Var.c + ", name=" + xzVar.a + " for destination " + h00Var.a);
        ((Long) za5Var.d(new oz5(za5Var, h00Var, xzVar, (byte) 29))).getClass();
        ab1Var.a.G(h00Var, 1, false);
        return null;
    }

    @Override // com.aibrowser.runtime.fw5
    public ow5 d() {
        return (oz4) this.m;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object f(String str, String str2, String str3, h11 h11Var) {
        n75 n75Var;
        if (h11Var instanceof n75) {
            n75Var = (n75) h11Var;
            int i = n75Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                n75Var.n = i - Integer.MIN_VALUE;
            } else {
                n75Var = new n75(this, h11Var);
            }
        } else {
            n75Var = new n75(this, h11Var);
        }
        Object obj = n75Var.l;
        int i2 = n75Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = n75Var.k;
            et2.M(obj);
            return str4;
        }
        et2.M(obj);
        long jMillis = ((Clock) this.n).millis();
        String string = UUID.randomUUID().toString();
        string.getClass();
        h9 h9Var = (h9) this.m;
        String string2 = j06.K0(str).toString();
        if (j06.o0(string2)) {
            string2 = "New AI chat";
        }
        i9 i9Var = new i9(string, string2, str2, str3, jMillis, jMillis);
        n75Var.k = string;
        n75Var.n = 1;
        Object objC = le8.c(n75Var, new v(h9Var, i9Var, (byte) 4), h9Var.a, false, true);
        Object obj2 = e31.k;
        if (objC != obj2) {
            objC = nm6.a;
        }
        return objC == obj2 ? obj2 : string;
    }

    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        Object objF0 = ((e12) this.l).f0(new rb(f12Var, (x75) this.m, (k82) this.n, (byte) 4), g11Var);
        return objF0 == e31.k ? objF0 : nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(String str, h11 h11Var) {
        s24 s24Var;
        Object a65Var;
        ln3 ln3Var = (ln3) this.m;
        if (h11Var instanceof s24) {
            s24Var = (s24) h11Var;
            int i = s24Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                s24Var.n = i - Integer.MIN_VALUE;
            } else {
                s24Var = new s24(this, h11Var);
            }
        } else {
            s24Var = new s24(this, h11Var);
        }
        Object objJ = s24Var.l;
        int i2 = s24Var.n;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        if (i2 == 0) {
            et2.M(objJ);
            s24Var.k = str;
            s24Var.n = 1;
            objJ = ln3Var.j(str, s24Var);
            if (objJ != e31Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objJ);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = s24Var.k;
        et2.M(objJ);
        l24 l24Var = (l24) objJ;
        if (l24Var != null) {
            try {
                File canonicalFile = new File(l24Var.d).getCanonicalFile();
                canonicalFile.getClass();
                D(canonicalFile);
                if (canonicalFile.exists() && !canonicalFile.delete()) {
                    throw new IOException("The offline archive could not be deleted.");
                }
                a65Var = nm6Var;
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            et2.M(a65Var);
        }
        s24Var.k = null;
        s24Var.n = 2;
        Object objC = le8.c(s24Var, new h30(str, (byte) 12), ((m24) ln3Var.l).a, false, true);
        if (objC != e31Var) {
            objC = nm6Var;
        }
        if (objC != e31Var) {
            objC = nm6Var;
        }
        return objC == e31Var ? e31Var : nm6Var;
    }

    public void h() {
        for (String str : (Set) this.n) {
            if (!qp2.o(new File(str).getName(), str)) {
                lw.n("Obsolete model name must not contain a path.");
                return;
            }
            File file = new File((File) this.m, str);
            if (file.exists() && !file.delete()) {
                lw.r("Could not remove the obsolete bundled model.");
                return;
            }
        }
    }

    @Override // com.aibrowser.runtime.dw
    public Object i() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.dw
    public void j(int i, Object obj) {
        dt3 dt3Var = (dt3) this.l;
        dt3Var.a(5);
        dt3Var.a(i);
        ((tt3) this.m).a(obj);
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        ld1Var.getClass();
        List list = (List) ((k82) this.n).A(obj);
        hd1[] hd1VarArr = (hd1[]) this.l;
        ArrayList arrayList = (ArrayList) ld1Var.d;
        arrayList.add(null);
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                hd1 hd1Var = hd1VarArr[i];
                hd1Var.getClass();
                hd1Var.c(ld1Var, list.get(i));
            }
            arrayList.remove(arrayList.size() - 1);
        } catch (Throwable th) {
            arrayList.remove(arrayList.size() - 1);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.dw
    public void l(Object obj) {
        ((dt3) this.l).a(1);
        ((tt3) this.m).a(obj);
    }

    @Override // com.aibrowser.runtime.dw
    public void m() {
        ((dt3) this.l).a(8);
    }

    @Override // com.aibrowser.runtime.dw
    public void n(int i, int i2, int i3) {
        dt3 dt3Var = (dt3) this.l;
        dt3Var.a(3);
        dt3Var.a(i);
        dt3Var.a(i2);
        dt3Var.a(i3);
    }

    @Override // com.aibrowser.runtime.dw
    public void o(int i, int i2) {
        dt3 dt3Var = (dt3) this.l;
        dt3Var.a(2);
        dt3Var.a(i);
        dt3Var.a(i2);
    }

    @Override // com.aibrowser.runtime.dw
    public void p(o82 o82Var, Object obj) {
        ((dt3) this.l).a(7);
        tt3 tt3Var = (tt3) this.m;
        tt3Var.a(o82Var);
        tt3Var.a(obj);
    }

    @Override // com.aibrowser.runtime.dw
    public void q() {
        ((dt3) this.l).a(0);
    }

    @Override // com.aibrowser.runtime.dw
    public void r(int i, Object obj) {
        dt3 dt3Var = (dt3) this.l;
        dt3Var.a(6);
        dt3Var.a(i);
        ((tt3) this.m).a(obj);
    }

    @Override // com.aibrowser.runtime.fw5
    public xs5 t() {
        return (nz4) this.n;
    }

    public mo0 u(ng3 ng3Var) {
        ng3Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            return (mo0) this.l;
        }
        if (iOrdinal == 1) {
            return (mo0) this.m;
        }
        if (iOrdinal == 2) {
            return (mo0) this.n;
        }
        bv1.p();
        return null;
    }

    public mz4 v() {
        return (mz4) this.n;
    }

    public mz4 w() {
        return (mz4) this.m;
    }

    public void y() {
        ((dt3) this.l).a(9);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object z(String str, t45 t45Var, h11 h11Var) throws IOException {
        u7 u7Var;
        zh2 zh2VarB;
        Object objS;
        t45 t45Var2;
        r34 r34Var;
        String str2;
        r34 r34VarF = (r34) this.l;
        if (h11Var instanceof u7) {
            u7Var = (u7) h11Var;
            int i = u7Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                u7Var.q = i - Integer.MIN_VALUE;
            } else {
                u7Var = new u7(this, h11Var);
            }
        } else {
            u7Var = new u7(this, h11Var);
        }
        Object objC = u7Var.o;
        int i2 = u7Var.q;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objC);
            str.getClass();
            yh2 yh2Var = new yh2();
            yh2Var.d(null, str);
            zh2VarB = yh2Var.b();
            sj3 sj3Var = ((g71) this.m).g;
            u7Var.k = str;
            u7Var.l = t45Var;
            u7Var.m = zh2VarB;
            u7Var.q = 1;
            objS = b91.s(sj3Var, u7Var);
            if (objS != e31Var) {
            }
            return e31Var;
        }
        if (i2 == 1) {
            zh2 zh2Var = u7Var.m;
            t45Var = u7Var.l;
            String str3 = u7Var.k;
            et2.M(objC);
            zh2VarB = zh2Var;
            str = str3;
            objS = objC;
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r34Var = u7Var.n;
            t45Var2 = u7Var.l;
            et2.M(objC);
        }
        str2 = (String) objC;
        if (str2 != null) {
            lw.u("Paired search credential is unavailable.");
            return null;
        }
        rr rrVarA = t45Var2.a();
        rrVarA.g("Authorization", "Bearer ".concat(str2));
        t45Var = new t45(rrVarA);
        r34VarF = r34Var;
        return r34VarF.a(t45Var);
        k7 k7Var = (k7) objS;
        String str4 = k7Var.a;
        Set set = k7Var.c;
        boolean zO = qp2.o(str4, et7.a(str));
        if (zO && !set.isEmpty()) {
            r34VarF = rk7.f(r34VarF, zh2VarB, set, k7Var.d, k7Var.e);
        }
        if (zO && k7Var.b) {
            wr1 wr1Var = (wr1) this.n;
            u7Var.k = null;
            u7Var.l = t45Var;
            u7Var.m = null;
            u7Var.n = r34VarF;
            u7Var.q = 2;
            objC = wr1Var.c("ai-browser-lan", u7Var);
            if (objC != e31Var) {
                t45Var2 = t45Var;
                r34Var = r34VarF;
                str2 = (String) objC;
                if (str2 != null) {
                    lw.u("Paired search credential is unavailable.");
                    return null;
                }
                rr rrVarA2 = t45Var2.a();
                rrVarA2.g("Authorization", "Bearer ".concat(str2));
                t45Var = new t45(rrVarA2);
                r34VarF = r34Var;
            }
            return e31Var;
        }
        return r34VarF.a(t45Var);
    }

    public /* synthetic */ oz5(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    public oz5(Context context, ln3 ln3Var, Clock clock) {
        this.k = (byte) 21;
        clock.getClass();
        this.l = context;
        this.m = ln3Var;
        this.n = clock;
    }

    public oz5(AiBrowserDatabase aiBrowserDatabase, h9 h9Var, Clock clock) {
        this.k = (byte) 25;
        aiBrowserDatabase.getClass();
        clock.getClass();
        this.l = aiBrowserDatabase;
        this.m = h9Var;
        this.n = clock;
    }

    public oz5(AiBrowserDatabase aiBrowserDatabase, r50 r50Var, Clock clock) {
        this.k = (byte) 26;
        aiBrowserDatabase.getClass();
        clock.getClass();
        this.l = aiBrowserDatabase;
        this.m = r50Var;
        this.n = clock;
    }

    public oz5(AiBrowserDatabase aiBrowserDatabase, xe2 xe2Var, Clock clock) {
        this.k = (byte) 27;
        aiBrowserDatabase.getClass();
        clock.getClass();
        this.l = aiBrowserDatabase;
        this.m = xe2Var;
        this.n = clock;
    }

    public oz5(lg1 lg1Var, fr2 fr2Var) {
        this.k = (byte) 22;
        this.l = lg1Var;
        this.m = fr2Var;
        this.n = new ConcurrentHashMap();
    }

    public oz5(hs1 hs1Var, ao6 ao6Var, lf6 lf6Var, we0 we0Var) {
        this.k = (byte) 5;
        hs1Var.getClass();
        lf6Var.getClass();
        we0Var.getClass();
        this.l = hs1Var;
        this.m = lf6Var;
        this.n = we0Var;
    }

    public oz5(o oVar) {
        this.k = (byte) 7;
        this.l = oVar;
        this.m = ms8.b((kb1) oVar.n);
        this.n = ms8.a((jb1) oVar.o);
    }

    public oz5(o oVar, wj6 wj6Var) {
        this.k = (byte) 14;
        wj6Var.getClass();
        this.l = oVar;
        this.m = wj6Var;
        this.n = new d14(new sr8((byte) 28));
    }

    public oz5(qs qsVar) {
        this.k = (byte) 10;
        qsVar.getClass();
        this.l = qsVar;
        this.m = qsVar.l;
        this.n = qsVar.m;
    }

    public /* synthetic */ oz5(byte b, boolean z) {
        this.k = b;
    }

    public oz5(qq0 qq0Var, List list, oz5 oz5Var) {
        this.k = (byte) 23;
        qq0Var.getClass();
        list.getClass();
        this.l = qq0Var;
        this.m = list;
        this.n = oz5Var;
    }

    public oz5(r34 r34Var, g71 g71Var, wr1 wr1Var) {
        this.k = (byte) 2;
        r34Var.getClass();
        g71Var.getClass();
        wr1Var.getClass();
        this.l = r34Var;
        this.m = g71Var;
        this.n = wr1Var;
    }

    public oz5(Object obj) {
        this.k = (byte) 24;
        this.l = new dt3();
        this.m = new tt3();
        this.n = obj;
    }

    public oz5(z72 z72Var, nh1 nh1Var, mv0 mv0Var) {
        this.k = (byte) 4;
        this.l = z72Var;
        this.m = nh1Var;
        this.n = mv0Var;
    }
}
