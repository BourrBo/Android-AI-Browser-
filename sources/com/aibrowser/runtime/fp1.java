package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fp1 {
    public static final Object j = new Object();
    public static volatile fp1 k;
    public final ReentrantReadWriteLock a;
    public final gx b;
    public volatile byte c;
    public final Handler d;
    public final bp1 e;
    public final ep1 f;
    public final wz7 g;
    public final boolean h;
    public final na1 i;

    public fp1(w42 w42Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        ep1 ep1Var = w42Var.a;
        this.f = ep1Var;
        boolean z = w42Var.b;
        this.h = z;
        this.i = w42Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new gx(0);
        this.g = new wz7((byte) 12);
        bp1 bp1Var = new bp1(this);
        this.e = bp1Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                ep1Var.a(new ap1(bp1Var));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static fp1 a() {
        fp1 fp1Var;
        synchronized (j) {
            try {
                fp1Var = k;
                if (!(fp1Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fp1Var;
    }

    public static boolean d() {
        return k != null;
    }

    public final int b(int i, CharSequence charSequence) {
        if (!(c() == 1)) {
            lw.r("Not initialized yet");
            return 0;
        }
        et2.l("charSequence cannot be null", charSequence);
        kr krVar = this.e.b;
        krVar.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            sk6[] sk6VarArr = (sk6[]) spanned.getSpans(i, i + 1, sk6.class);
            if (sk6VarArr.length > 0) {
                return spanned.getSpanStart(sk6VarArr[0]);
            }
        }
        return ((sp1) krVar.E(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new sp1(i))).l;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        if (!(this.h)) {
            lw.r("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            bp1 bp1Var = this.e;
            fp1 fp1Var = bp1Var.a;
            try {
                fp1Var.f.a(new ap1(bp1Var));
            } catch (Throwable th) {
                fp1Var.f(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new dp1(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0090 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:38:0x0057, B:41:0x005c, B:43:0x0060, B:45:0x006d, B:51:0x0082, B:53:0x008a, B:55:0x008d, B:57:0x0090, B:59:0x009c, B:60:0x009f), top: B:100:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:38:0x0057, B:41:0x005c, B:43:0x0060, B:45:0x006d, B:51:0x0082, B:53:0x008a, B:55:0x008d, B:57:0x0090, B:59:0x009c, B:60:0x009f), top: B:100:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i4;
        int i5;
        sk6[] sk6VarArr;
        int spanStart;
        ym6 ym6Var = null;
        if (!(c() == 1)) {
            lw.r("Not initialized yet");
            return null;
        }
        if (i < 0) {
            lw.n("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            lw.n("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            lw.n("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            lw.n("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            lw.n("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        kr krVar = this.e.b;
        krVar.getClass();
        boolean z2 = charSequence instanceof zw5;
        if (z2) {
            ((zw5) charSequence).a();
        }
        if (z2) {
            ym6Var = new ym6((Spannable) charSequence);
            if (ym6Var != null) {
                for (sk6 sk6Var : sk6VarArr) {
                    spanStart = ym6Var.getSpanStart(sk6Var);
                    int spanEnd = ym6Var.getSpanEnd(sk6Var);
                    if (spanStart != i2) {
                        ym6Var.removeSpan(sk6Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((zw5) charSequence2).c();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    ym6Var = new ym6((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((zw5) charSequence2).c();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, sk6.class) <= i2) {
                ym6Var = new ym6(charSequence);
            }
            if (ym6Var != null && (sk6VarArr = (sk6[]) ym6Var.getSpans(i, i2, sk6.class)) != null && sk6VarArr.length > 0) {
                while (i < r0) {
                    spanStart = ym6Var.getSpanStart(sk6Var);
                    int spanEnd2 = ym6Var.getSpanEnd(sk6Var);
                    if (spanStart != i2) {
                        ym6Var.removeSpan(sk6Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5 || i4 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    ym6 ym6Var2 = (ym6) krVar.E(charSequence2, i4, i5, Integer.MAX_VALUE, z, new gm2(ym6Var, (wz7) krVar.l));
                    if (ym6Var2 != null) {
                        Spannable spannableA = ym6Var2.a();
                        if (z2) {
                            ((zw5) charSequence2).c();
                        }
                        return spannableA;
                    }
                    if (!z2) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((zw5) charSequence2).c();
                    throw th;
                }
            }
            ((zw5) charSequence2).c();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((zw5) charSequence2).c();
        throw th;
    }

    public final void h(cp1 cp1Var) {
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new dp1(Arrays.asList(cp1Var), this.c, null));
            } else {
                this.b.add(cp1Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        bp1 bp1Var = this.e;
        bp1Var.getClass();
        Bundle bundle = editorInfo.extras;
        so3 so3Var = (so3) bp1Var.c.k;
        int iA = so3Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) so3Var.n).getInt(iA + so3Var.k) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
