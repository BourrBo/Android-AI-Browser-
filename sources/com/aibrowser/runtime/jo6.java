package com.aibrowser.runtime;

import android.os.StatFs;
import java.io.File;
import java.lang.annotation.Annotation;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jo6 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ jo6(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = 2;
        switch (this.k) {
            case 0:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHmmss", "Z").toFormatter();
            case 1:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
            case 2:
                vx2 vx2Var = ty1.k;
                pj4 pj4VarE = ty1.l.e("coil3_disk_cache");
                long jP = 10485760;
                try {
                    File file = pj4VarE.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jP = et2.p((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                }
                return new vz4(jP, vx2Var, pj4VarE);
            case 3:
                return nm6.a;
            case 4:
                return new x14("com.aibrowser.core.navigation.WebAppsDestination", ju6.INSTANCE, new Annotation[0]);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                vy6 vy6Var = new vy6(new zv((byte) 0));
                f81.n(vy6Var);
                se8.b(vy6Var, '-');
                f81.h(vy6Var);
                return new z71(vy6Var.build(), b);
            default:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
        }
    }
}
