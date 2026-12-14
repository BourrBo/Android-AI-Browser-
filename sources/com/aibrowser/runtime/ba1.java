package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.Log;
import android.widget.EditText;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba1 implements vj0, fk0, a20, fw5, e12, zj5, sp0 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;

    public ba1(sj3 sj3Var) throws Throwable {
        this.k = (byte) 13;
        this.l = new ArrayList();
        this.m = sj3Var;
        try {
            n(new File("/system/fonts/DroidSans.ttf"));
            n(new File("/system/fonts/DroidSans-Bold.ttf"));
            n(new File("/system/fonts/DroidSansMono.ttf"));
        } catch (IOException e) {
            e.printStackTrace();
            try {
                u95 u95Var = new u95((byte) 27, false);
                u95Var.l = null;
                ArrayList arrayListS = u95Var.S();
                ArrayList arrayList = new ArrayList(arrayListS.size());
                Iterator it = arrayListS.iterator();
                while (it.hasNext()) {
                    arrayList.add(new File((URI) it.next()));
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                ArrayList arrayListV = v(arrayList);
                if (arrayListV != null && !arrayListV.isEmpty()) {
                    ((ArrayList) this.l).addAll(arrayListV);
                    return;
                }
                Log.w("PdfBox-Android", "Building on-disk font cache, this may take a while");
                C(arrayList);
                A();
                Log.w("PdfBox-Android", "Finished building on-disk font cache, found " + ((ArrayList) this.l).size() + " fonts");
            } catch (AccessControlException e2) {
                Log.e("PdfBox-Android", "Error accessing the file system", e2);
            }
        }
    }

    public static File s() {
        String property = System.getProperty("pdfbox.fontcache");
        if ((property == null || !new File(property).isDirectory() || !new File(property).canWrite()) && ((property = System.getProperty("user.home")) == null || !new File(property).isDirectory() || !new File(property).canWrite())) {
            property = System.getProperty("java.io.tmpdir");
        }
        return new File(property, ".pdfbox.cache");
    }

    public static ba1 u(od3 od3Var) {
        return new ba1(od3Var, ((ns6) od3Var).f());
    }

    public void A() throws Throwable {
        String str;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(s()));
                try {
                    for (uy1 uy1Var : (ArrayList) this.l) {
                        String str2 = uy1Var.a;
                        yf yfVar = uy1Var.c;
                        bufferedWriter2.write(str2.trim());
                        bufferedWriter2.write("|");
                        int i = uy1Var.b;
                        if (i == 1) {
                            str = "TTF";
                        } else if (i == 2) {
                            str = "OTF";
                        } else {
                            if (i != 3) {
                                throw null;
                            }
                            str = "PFB";
                        }
                        bufferedWriter2.write(str);
                        bufferedWriter2.write("|");
                        if (yfVar != null) {
                            bufferedWriter2.write(((String) yfVar.m) + '-' + ((String) yfVar.n) + '-' + yfVar.l);
                        }
                        bufferedWriter2.write("|");
                        int i2 = uy1Var.d;
                        if (i2 > -1) {
                            bufferedWriter2.write(Integer.toHexString(i2));
                        }
                        bufferedWriter2.write("|");
                        int i3 = uy1Var.e;
                        if (i3 > -1) {
                            bufferedWriter2.write(Integer.toHexString(i3));
                        }
                        bufferedWriter2.write("|");
                        bufferedWriter2.write(Integer.toHexString(uy1Var.f));
                        bufferedWriter2.write("|");
                        bufferedWriter2.write(Integer.toHexString(uy1Var.g));
                        bufferedWriter2.write("|");
                        int i4 = uy1Var.h;
                        if (i4 > -1) {
                            bufferedWriter2.write(Integer.toHexString(i4));
                        }
                        bufferedWriter2.write("|");
                        fr2 fr2Var = uy1Var.i;
                        if (fr2Var != null) {
                            byte[] bArr = (byte[]) fr2Var.l;
                            for (int i5 = 0; i5 < 10; i5++) {
                                String hexString = Integer.toHexString(bArr[i5]);
                                if (hexString.length() == 1) {
                                    bufferedWriter2.write(48);
                                }
                                bufferedWriter2.write(hexString);
                            }
                        }
                        bufferedWriter2.write("|");
                        bufferedWriter2.write(uy1Var.j.getAbsolutePath());
                        bufferedWriter2.newLine();
                    }
                    wk8.b(bufferedWriter2);
                } catch (IOException e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    Log.w("PdfBox-Android", "Could not write to font cache", e);
                    Log.w("PdfBox-Android", "Installed fonts information will have to be reloaded for each start");
                    Log.w("PdfBox-Android", "You can assign a directory to the 'pdfbox.fontcache' property");
                    wk8.b(bufferedWriter);
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    wk8.b(bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (SecurityException unused) {
        }
    }

    public void C(ArrayList arrayList) throws Throwable {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                String lowerCase = file.getPath().toLowerCase();
                if (lowerCase.endsWith(".ttf") || lowerCase.endsWith(".otf")) {
                    n(file);
                } else if (lowerCase.endsWith(".ttc") || lowerCase.endsWith(".otc")) {
                    m(file);
                } else if (lowerCase.endsWith(".pfb")) {
                    p(file);
                }
            } catch (IOException e) {
                Log.w("PdfBox-Android", "Error parsing font " + file.getPath(), e);
            }
        }
    }

    public void D(yz2 yz2Var, Object obj) {
        yz2Var.getClass();
        if (((pf1) this.m).a) {
            lw.r("Cannot modify readonly DescriptorRendererOptions");
        } else {
            this.l = obj;
        }
    }

    public void E(int i, uq uqVar) {
        Iterator it = (Iterator) this.l;
        while (true) {
            Map.Entry entry = (Map.Entry) this.m;
            if (entry == null || ((oa2) entry.getKey()).k >= i) {
                return;
            }
            oa2 oa2Var = (oa2) ((Map.Entry) this.m).getKey();
            Object value = ((Map.Entry) this.m).getValue();
            fy1 fy1Var = fy1.c;
            rx6 rx6Var = oa2Var.l;
            short s = oa2Var.k;
            if (oa2Var.m) {
                for (Object obj : (List) value) {
                    if (rx6Var == rx6.o) {
                        uqVar.K(s, 3);
                        ((d1) obj).f(uqVar);
                        uqVar.K(s, 4);
                    } else {
                        uqVar.K(s, rx6Var.l);
                        fy1.k(uqVar, rx6Var, obj);
                    }
                }
            } else if (rx6Var == rx6.o) {
                uqVar.K(s, 3);
                ((d1) value).f(uqVar);
                uqVar.K(s, 4);
            } else {
                uqVar.K(s, rx6Var.l);
                fy1.k(uqVar, rx6Var, value);
            }
            if (it.hasNext()) {
                this.m = (Map.Entry) it.next();
            } else {
                this.m = null;
            }
        }
    }

    @Override // com.aibrowser.runtime.vj0
    public Type a() {
        return (Type) this.l;
    }

    @Override // com.aibrowser.runtime.zj5
    public int b(int i) {
        TextPaint textPaint = (TextPaint) this.m;
        CharSequence charSequence = (CharSequence) this.l;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        if (textRunCursor == -1 || ((TextPaint) this.m).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) {
        kd1Var.getClass();
        return ((hd1) this.l).e(kd1Var);
    }

    @Override // com.aibrowser.runtime.sp0
    public rp0 c(aq0 aq0Var) {
        aq0Var.getClass();
        fr2 fr2Var = (fr2) this.l;
        lg1 lg1Var = (lg1) this.m;
        lg1Var.c().c.getClass();
        x25 x25VarA = qo8.a(fr2Var, aq0Var, uo3.g);
        if (x25VarA == null) {
            return null;
        }
        p15.a(x25VarA.a).equals(aq0Var);
        return lg1Var.g(x25VarA);
    }

    @Override // com.aibrowser.runtime.fw5
    public ow5 d() {
        return (kv1) this.m;
    }

    @Override // com.aibrowser.runtime.zj5
    public int f(int i) {
        TextPaint textPaint = (TextPaint) this.m;
        CharSequence charSequence = (CharSequence) this.l;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        if (textRunCursor == -1 || ((TextPaint) this.m).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        xw1 xw1Var;
        byte b = this.k;
        byte b2 = 1;
        g11 g11Var2 = null;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case lo8.b /* 10 */:
                if (g11Var instanceof xw1) {
                    xw1Var = (xw1) g11Var;
                    int i = xw1Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xw1Var.l = i - Integer.MIN_VALUE;
                    } else {
                        xw1Var = new xw1(this, g11Var);
                    }
                } else {
                    xw1Var = new xw1(this, g11Var);
                }
                Object obj = xw1Var.k;
                int i2 = xw1Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    e12 e12Var = (e12) this.l;
                    c9 c9Var = new c9(f12Var, (zw1) this.m, (byte) 3);
                    xw1Var.l = 1;
                    if (e12Var.f0(c9Var, xw1Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 11:
            case lo8.c /* 12 */:
            case 13:
            default:
                Object objQ = he.q(g11Var, f12Var, new t22((byte) 2, g11Var2, (s82) this.m), (e12[]) this.l);
                return objQ == e31Var ? objQ : nm6Var;
            case 14:
                Object objF0 = ((e12) this.l).f0(new c9(f12Var, (hj0) this.m, (byte) 4), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
            case xb8.e /* 15 */:
                Object objQ2 = he.q(g11Var, f12Var, new t22((byte) 0, g11Var2, (q82) this.m), (e12[]) this.l);
                return objQ2 == e31Var ? objQ2 : nm6Var;
            case 16:
                Object objQ3 = he.q(g11Var, f12Var, new t22(b2, g11Var2, (r82) this.m), (e12[]) this.l);
                return objQ3 == e31Var ? objQ3 : nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.fk0
    public void g(tj0 tj0Var, Throwable th) {
        ((ca1) this.m).k.execute(new zi(this, (fk0) this.l, th, (byte) 2));
    }

    @Override // com.aibrowser.runtime.zj5
    public int h(int i) {
        TextPaint textPaint = (TextPaint) this.m;
        CharSequence charSequence = (CharSequence) this.l;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // com.aibrowser.runtime.zj5
    public int i(int i) {
        TextPaint textPaint = (TextPaint) this.m;
        CharSequence charSequence = (CharSequence) this.l;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // com.aibrowser.runtime.vj0
    public Object j(p34 p34Var) {
        Executor executor = (Executor) this.m;
        return executor == null ? p34Var : new ca1(executor, p34Var);
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        ld1Var.getClass();
        ((hd1) this.l).c(ld1Var, obj);
        Boolean bool = (Boolean) this.m;
        if (bool != null) {
            ld1Var.b = bool.booleanValue();
        }
    }

    @Override // com.aibrowser.runtime.fk0
    public void l(tj0 tj0Var, s55 s55Var) {
        ((ca1) this.m).k.execute(new zi(this, (fk0) this.l, s55Var, (byte) 1));
    }

    public void m(File file) throws Throwable {
        bi6 bi6Var = null;
        try {
            try {
                bi6 bi6Var2 = new bi6(file);
                for (int i = 0; i < bi6Var2.l; i++) {
                    try {
                        o(bi6Var2.a(i), file);
                    } catch (IOException e) {
                        e = e;
                        bi6Var = bi6Var2;
                        Log.w("PdfBox-Android", "Could not load font file: " + file, e);
                        if (bi6Var != null) {
                            bi6Var.close();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bi6Var = bi6Var2;
                        if (bi6Var != null) {
                            bi6Var.close();
                        }
                        throw th;
                    }
                }
                bi6Var2.close();
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void n(File file) {
        try {
            if (file.getPath().toLowerCase().endsWith(".otf")) {
                o(new q14(false, true).g(file), file);
            } else {
                o(new a46(false, true).c(file), file);
            }
        } catch (IOException e) {
            Log.w("PdfBox-Android", "Could not load font file: " + file, e);
        }
    }

    public void o(ci6 ci6Var, File file) {
        String str;
        int i;
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        yf yfVar;
        yf yfVar2;
        File file2 = file;
        ArrayList arrayList = (ArrayList) this.l;
        int i5 = 1;
        try {
            try {
                String name = ci6Var.getName();
                HashMap map = ci6Var.m;
                if (name == null || !ci6Var.getName().contains("|")) {
                    try {
                        if (ci6Var.getName() == null) {
                            str = "Could not load font file: ";
                            arrayList.add(new vy1(file2, 1, "*skipnoname*"));
                            Log.w("PdfBox-Android", "Missing 'name' entry for PostScript name in font " + file2);
                        } else {
                            if (ci6Var.b() == null) {
                                arrayList.add(new vy1(file2, 1, ci6Var.getName()));
                                return;
                            }
                            int i6 = ci6Var.b().k;
                            p14 p14Var = (p14) ci6Var.D("OS/2");
                            if (p14Var != null) {
                                try {
                                    int i7 = p14Var.i;
                                    i = p14Var.g;
                                    int i8 = (int) p14Var.n;
                                    int i9 = (int) p14Var.o;
                                    bArr = p14Var.j;
                                    i2 = i9;
                                    i3 = i8;
                                    i4 = i7;
                                } catch (IOException e) {
                                    e = e;
                                    str = "Could not load font file: ";
                                    i5 = 1;
                                    arrayList.add(new vy1(file2, i5, "*skipexception*"));
                                    Log.w("PdfBox-Android", str + file2, e);
                                }
                            } else {
                                i4 = -1;
                                i = -1;
                                i2 = 0;
                                i3 = 0;
                                bArr = null;
                            }
                            byte b = 2;
                            try {
                                if (ci6Var instanceof d54) {
                                    try {
                                        try {
                                            if (((d54) ci6Var).m.containsKey("CFF ")) {
                                                kg0 kg0Var = ((d54) ci6Var).X().f;
                                                if (kg0Var instanceof dg0) {
                                                    dg0 dg0Var = (dg0) kg0Var;
                                                    yfVar = new yf(b, dg0Var.r, dg0Var.p, dg0Var.q);
                                                } else {
                                                    yfVar = null;
                                                }
                                                try {
                                                    try {
                                                        arrayList.add(new uy1(file2, 2, ci6Var.getName(), yfVar, i, i4, i3, i2, i6, bArr, this));
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        str = "Could not load font file: ";
                                                        file2 = file;
                                                        i5 = 1;
                                                        arrayList.add(new vy1(file2, i5, "*skipexception*"));
                                                        Log.w("PdfBox-Android", str + file2, e);
                                                    }
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    str = "Could not load font file: ";
                                                }
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            str = "Could not load font file: ";
                                        }
                                    } catch (IOException e5) {
                                        e = e5;
                                        str = "Could not load font file: ";
                                    }
                                }
                                str = "Could not load font file: ";
                                int i10 = i;
                                int i11 = i2;
                                if (map.containsKey("gcid")) {
                                    byte[] bArrG = ci6Var.G((b46) map.get("gcid"));
                                    Charset charset = go0.a;
                                    String str2 = new String(bArrG, 10, 64, charset);
                                    String strSubstring = str2.substring(0, str2.indexOf(0));
                                    String str3 = new String(bArrG, 76, 64, charset);
                                    yfVar2 = new yf((byte) 2, bArrG[141] & 255 & (bArrG[140] << 8), strSubstring, str3.substring(0, str3.indexOf(0)));
                                } else {
                                    yfVar2 = null;
                                }
                                file2 = file;
                                try {
                                    uy1 uy1Var = new uy1(file2, 1, ci6Var.getName(), yfVar2, i10, i4, i3, i11, i6, bArr, this);
                                    i5 = 1;
                                    arrayList.add(uy1Var);
                                } catch (IOException e6) {
                                    e = e6;
                                    i5 = 1;
                                    arrayList.add(new vy1(file2, i5, "*skipexception*"));
                                    Log.w("PdfBox-Android", str + file2, e);
                                }
                            } catch (IOException e7) {
                                e = e7;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                    }
                } else {
                    arrayList.add(new vy1(file2, 1, "*skippipeinname*"));
                    Log.w("PdfBox-Android", "Skipping font with '|' in name " + ci6Var.getName() + " in file " + file2);
                }
            } finally {
                ci6Var.close();
            }
        } catch (IOException e9) {
            e = e9;
            str = "Could not load font file: ";
        }
    }

    public void p(File file) throws IOException {
        ArrayList arrayList = (ArrayList) this.l;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ni6 ni6VarB = ni6.b(fileInputStream);
            String str = ni6VarB.k;
            if (str == null) {
                arrayList.add(new vy1(file, 3, "*skipnoname*"));
                Log.w("PdfBox-Android", "Missing 'name' entry for PostScript name in font " + file);
                return;
            }
            if (!str.contains("|")) {
                arrayList.add(new uy1(file, 3, ni6VarB.k, null, -1, -1, 0, 0, -1, null, this));
                return;
            }
            arrayList.add(new vy1(file, 3, "*skippipeinname*"));
            Log.w("PdfBox-Android", "Skipping font with '|' in name " + ni6VarB.k + " in file " + file);
        } catch (IOException e) {
            Log.w("PdfBox-Android", "Could not load font file: " + file, e);
        } finally {
            fileInputStream.close();
        }
    }

    public void q(String str, PrintWriter printWriter) {
        ax5 ax5Var = ((pg3) this.m).b;
        if (ax5Var.e() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (ax5Var.e() <= 0) {
                return;
            }
            if (ax5Var.f(0) != null) {
                zu3.c();
                return;
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(ax5Var.c(0));
            printWriter.print(": ");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory r(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.m;
        if (map == null) {
            Context context = (Context) this.l;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.m = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.m = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    @Override // com.aibrowser.runtime.fw5
    public xs5 t() {
        return (jv1) this.l;
    }

    public String toString() {
        int iLastIndexOf;
        switch (this.k) {
            case 4:
                return "ObservableProperty(value=" + this.l + ')';
            case 20:
                return ps4.l("LangSysRecord[langSysTag=", (String) this.l, "]");
            case 21:
                return ps4.l("ScriptRecord[scriptTag=", (String) this.l, "]");
            case 27:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                od3 od3Var = (od3) this.l;
                String simpleName = od3Var.getClass().getSimpleName();
                if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = od3Var.getClass().getName()).lastIndexOf(46)) > 0) {
                    simpleName = simpleName.substring(iLastIndexOf + 1);
                }
                sb.append(simpleName);
                sb.append('{');
                sb.append(Integer.toHexString(System.identityHashCode(od3Var)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList v(ArrayList arrayList) throws Throwable {
        File fileS;
        boolean zExists;
        BufferedReader bufferedReader;
        ArrayList arrayList2;
        BufferedReader bufferedReader2;
        ArrayList arrayList3;
        yf yfVar;
        int i;
        byte[] bArr;
        HashSet hashSet = new HashSet(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((File) it.next()).getAbsolutePath());
        }
        ArrayList arrayList4 = new ArrayList();
        char c = 0;
        try {
            fileS = s();
            try {
                zExists = fileS.exists();
            } catch (SecurityException unused) {
                zExists = false;
            }
        } catch (SecurityException unused2) {
            fileS = null;
        }
        if (zExists) {
            try {
                bufferedReader2 = new BufferedReader(new FileReader(fileS));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split("\\|", 10);
                            if (strArrSplit.length < 10) {
                                Log.w("PdfBox-Android", "Incorrect line '" + line + "' in font disk cache is skipped");
                            } else {
                                String str = strArrSplit[c];
                                int iZ = l8.z(strArrSplit[1]);
                                byte b = 2;
                                if (strArrSplit[2].length() > 0) {
                                    String[] strArrSplit2 = strArrSplit[2].split("-");
                                    yfVar = new yf(b, Integer.parseInt(strArrSplit2[2]), strArrSplit2[c], strArrSplit2[1]);
                                } else {
                                    yfVar = null;
                                }
                                if (strArrSplit[3].length() > 0) {
                                    arrayList2 = null;
                                    try {
                                        i = (int) Long.parseLong(strArrSplit[3], 16);
                                    } catch (IOException e) {
                                        e = e;
                                        Log.w("PdfBox-Android", "Error loading font cache, will be re-built", e);
                                        wk8.b(bufferedReader2);
                                        return arrayList2;
                                    }
                                } else {
                                    arrayList2 = null;
                                    i = -1;
                                }
                                int i2 = strArrSplit[4].length() > 0 ? (int) Long.parseLong(strArrSplit[4], 16) : -1;
                                int i3 = (int) Long.parseLong(strArrSplit[5], 16);
                                int i4 = (int) Long.parseLong(strArrSplit[6], 16);
                                int i5 = strArrSplit[7].length() > 0 ? (int) Long.parseLong(strArrSplit[7], 16) : -1;
                                if (strArrSplit[8].length() > 0) {
                                    byte[] bArr2 = new byte[10];
                                    int i6 = 0;
                                    for (int i7 = 10; i6 < i7; i7 = 10) {
                                        int i8 = i6 * 2;
                                        bArr2[i6] = (byte) (Integer.parseInt(strArrSplit[8].substring(i8, i8 + 2), 16) & 255);
                                        i6++;
                                        i2 = i2;
                                    }
                                    bArr = bArr2;
                                } else {
                                    bArr = arrayList2;
                                }
                                int i9 = i2;
                                File file = new File(strArrSplit[9]);
                                if (file.exists()) {
                                    arrayList4.add(new uy1(file, iZ, str, yfVar, i, i9, i3, i4, i5, bArr, this));
                                } else {
                                    Log.d("PdfBox-Android", "Font file " + file.getAbsolutePath() + " not found, skipped");
                                }
                                hashSet.remove(file.getAbsolutePath());
                                c = 0;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            arrayList2 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        wk8.b(bufferedReader);
                        throw th;
                    }
                }
                arrayList3 = null;
                wk8.b(bufferedReader2);
            } catch (IOException e3) {
                e = e3;
                arrayList2 = null;
                bufferedReader2 = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                wk8.b(bufferedReader);
                throw th;
            }
        } else {
            arrayList3 = null;
        }
        if (hashSet.isEmpty()) {
            return arrayList4;
        }
        Log.w("PdfBox-Android", "New fonts found, font cache will be re-built");
        return arrayList3;
    }

    public void w() throws IOException {
        String str = (String) this.l;
        if (((FileChannel) this.m) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.m = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.m;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.m = null;
            throw new IllegalStateException(ps4.l("Unable to lock file: '", str, "'."), th);
        }
    }

    public Number y() {
        return (Number) ((Stack) this.m).pop();
    }

    public float z() {
        return ((Number) ((Stack) this.m).pop()).floatValue();
    }

    public /* synthetic */ ba1(Object obj, byte b) {
        this.k = b;
        this.m = null;
        this.l = obj;
    }

    public /* synthetic */ ba1(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    public ba1() {
        this.k = (byte) 5;
        this.l = new uq6(true);
        this.m = new uq6(true);
    }

    public /* synthetic */ ba1(byte b) {
        this.k = b;
    }

    public ba1(String str) {
        this.k = (byte) 12;
        this.l = str.concat(".lck");
    }

    public ba1(u95 u95Var) {
        this.k = (byte) 9;
        this.m = new Stack();
        this.l = u95Var;
    }

    public ba1(od3 od3Var, ms6 ms6Var) {
        this.k = (byte) 27;
        this.l = od3Var;
        ms6Var.getClass();
        m31 m31Var = m31.b;
        m31Var.getClass();
        u51 u51Var = new u51(ms6Var, pg3.c, m31Var);
        gy2 gy2VarB = f35.a.b(pg3.class);
        String strQ = gy2VarB.q();
        if (strQ != null) {
            this.m = (pg3) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
        } else {
            lw.n("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public ba1(String str, Set set) {
        this.k = (byte) 3;
        str.getClass();
        this.l = str;
        this.m = set;
    }

    public ba1(ca1 ca1Var, fk0 fk0Var) {
        this.k = (byte) 1;
        this.m = ca1Var;
        this.l = fk0Var;
    }

    public ba1(ld1 ld1Var) {
        this.k = (byte) 8;
        mv1 mv1Var = (mv1) ld1Var.e;
        this.l = new jv1(ld1Var, mv1Var.i().t(), -1L, true);
        this.m = new kv1(ld1Var, mv1Var.i().d(), -1L, true);
    }

    public ba1(ArrayList arrayList, ArrayList arrayList2) {
        this.k = (byte) 22;
        int size = arrayList.size();
        this.l = new int[size];
        this.m = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.l)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.m)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public ba1(int i, int i2) {
        this.k = (byte) 22;
        this.l = new int[]{i, i2};
        this.m = new float[]{0.0f, 1.0f};
    }

    public ba1(EditText editText) {
        this.k = (byte) 6;
        this.l = editText;
        zp1 zp1Var = new zp1(editText);
        this.m = zp1Var;
        editText.addTextChangedListener(zp1Var);
        if (lp1.b == null) {
            synchronized (lp1.a) {
                try {
                    if (lp1.b == null) {
                        lp1 lp1Var = new lp1();
                        try {
                            lp1.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, lp1.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        lp1.b = lp1Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(lp1.b);
    }

    public ba1(int i, int i2, int i3) {
        this.k = (byte) 22;
        this.l = new int[]{i, i2, i3};
        this.m = new float[]{0.0f, 0.5f, 1.0f};
    }

    public ba1(na2 na2Var) {
        this.k = (byte) 19;
        fy1 fy1Var = na2Var.k;
        fy1Var.getClass();
        Iterator it = ((ww) fy1Var.a.entrySet()).iterator();
        this.l = it;
        if (it.hasNext()) {
            this.m = (Map.Entry) it.next();
        }
    }
}
