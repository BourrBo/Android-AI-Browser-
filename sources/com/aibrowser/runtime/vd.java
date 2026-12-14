package com.aibrowser.runtime;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vd extends d45 {
    public final /* synthetic */ zd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(zd zdVar) {
        super((byte) 3);
        this.o = zdVar;
    }

    @Override // com.aibrowser.runtime.d45
    public final void c(int i, l3 l3Var, String str, Bundle bundle) {
        this.o.e(i, l3Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0212  */
    /* JADX WARN: Code duplicated, block: B:107:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0217  */
    /* JADX WARN: Code duplicated, block: B:113:0x022c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0236  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245  */
    /* JADX WARN: Code duplicated, block: B:119:0x0261  */
    /* JADX WARN: Code duplicated, block: B:121:0x026a  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:126:0x02be  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x0300  */
    /* JADX WARN: Code duplicated, block: B:143:0x0306  */
    /* JADX WARN: Code duplicated, block: B:146:0x0312  */
    /* JADX WARN: Code duplicated, block: B:148:0x031c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0328  */
    /* JADX WARN: Code duplicated, block: B:153:0x0333  */
    /* JADX WARN: Code duplicated, block: B:156:0x0366  */
    /* JADX WARN: Code duplicated, block: B:159:0x0371  */
    /* JADX WARN: Code duplicated, block: B:161:0x0381  */
    /* JADX WARN: Code duplicated, block: B:163:0x038e  */
    /* JADX WARN: Code duplicated, block: B:167:0x039f  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a7 A[LOOP:3: B:169:0x03a5->B:170:0x03a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:186:0x0415  */
    /* JADX WARN: Code duplicated, block: B:190:0x0431  */
    /* JADX WARN: Code duplicated, block: B:192:0x0441  */
    /* JADX WARN: Code duplicated, block: B:194:0x044e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0466  */
    /* JADX WARN: Code duplicated, block: B:202:0x0474  */
    /* JADX WARN: Code duplicated, block: B:204:0x047b  */
    /* JADX WARN: Code duplicated, block: B:206:0x048f  */
    /* JADX WARN: Code duplicated, block: B:208:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:212:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:215:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:218:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:224:0x050a  */
    /* JADX WARN: Code duplicated, block: B:225:0x050e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0526  */
    /* JADX WARN: Code duplicated, block: B:231:0x052c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0530  */
    /* JADX WARN: Code duplicated, block: B:234:0x0535  */
    /* JADX WARN: Code duplicated, block: B:236:0x0539  */
    /* JADX WARN: Code duplicated, block: B:239:0x0545  */
    /* JADX WARN: Code duplicated, block: B:242:0x054b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0551  */
    /* JADX WARN: Code duplicated, block: B:245:0x0553  */
    /* JADX WARN: Code duplicated, block: B:247:0x0558  */
    /* JADX WARN: Code duplicated, block: B:250:0x0562  */
    /* JADX WARN: Code duplicated, block: B:253:0x0568  */
    /* JADX WARN: Code duplicated, block: B:255:0x0572  */
    /* JADX WARN: Code duplicated, block: B:257:0x057a  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0580  */
    /* JADX WARN: Code duplicated, block: B:261:0x0587  */
    /* JADX WARN: Code duplicated, block: B:265:0x0594  */
    /* JADX WARN: Code duplicated, block: B:268:0x059a  */
    /* JADX WARN: Code duplicated, block: B:270:0x059d  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b4 A[LOOP:8: B:269:0x059b->B:273:0x05b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:279:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:282:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:283:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:286:0x05db  */
    /* JADX WARN: Code duplicated, block: B:289:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:292:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:294:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:295:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:298:0x060f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0622  */
    /* JADX WARN: Code duplicated, block: B:304:0x0628  */
    /* JADX WARN: Code duplicated, block: B:305:0x062d  */
    /* JADX WARN: Code duplicated, block: B:308:0x0647  */
    /* JADX WARN: Code duplicated, block: B:310:0x065a  */
    /* JADX WARN: Code duplicated, block: B:312:0x0664  */
    /* JADX WARN: Code duplicated, block: B:313:0x066b  */
    /* JADX WARN: Code duplicated, block: B:316:0x067c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0684  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:320:0x068f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0694  */
    /* JADX WARN: Code duplicated, block: B:324:0x069d  */
    /* JADX WARN: Code duplicated, block: B:327:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:329:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:330:0x06af  */
    /* JADX WARN: Code duplicated, block: B:336:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:339:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:341:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:345:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:348:0x06e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:355:0x06ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:362:0x0700  */
    /* JADX WARN: Code duplicated, block: B:366:0x0716  */
    /* JADX WARN: Code duplicated, block: B:369:0x0726  */
    /* JADX WARN: Code duplicated, block: B:371:0x0730  */
    /* JADX WARN: Code duplicated, block: B:374:0x0746  */
    /* JADX WARN: Code duplicated, block: B:377:0x0758  */
    /* JADX WARN: Code duplicated, block: B:379:0x0762  */
    /* JADX WARN: Code duplicated, block: B:382:0x0778  */
    /* JADX WARN: Code duplicated, block: B:385:0x078f  */
    /* JADX WARN: Code duplicated, block: B:388:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:392:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:393:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:395:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:398:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:403:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:404:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:407:0x081d  */
    /* JADX WARN: Code duplicated, block: B:409:0x0823  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:418:0x0844  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:420:0x084a  */
    /* JADX WARN: Code duplicated, block: B:428:0x0863  */
    /* JADX WARN: Code duplicated, block: B:430:0x0869  */
    /* JADX WARN: Code duplicated, block: B:432:0x0873  */
    /* JADX WARN: Code duplicated, block: B:434:0x087c  */
    /* JADX WARN: Code duplicated, block: B:437:0x0880  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:440:0x0899  */
    /* JADX WARN: Code duplicated, block: B:448:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:451:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:454:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:456:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:457:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:460:0x0901  */
    /* JADX WARN: Code duplicated, block: B:463:0x0912  */
    /* JADX WARN: Code duplicated, block: B:467:0x091c  */
    /* JADX WARN: Code duplicated, block: B:468:0x091e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:471:0x0923  */
    /* JADX WARN: Code duplicated, block: B:475:0x092d  */
    /* JADX WARN: Code duplicated, block: B:478:0x0932  */
    /* JADX WARN: Code duplicated, block: B:481:0x093d  */
    /* JADX WARN: Code duplicated, block: B:486:0x0962  */
    /* JADX WARN: Code duplicated, block: B:489:0x0968  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:490:0x0977  */
    /* JADX WARN: Code duplicated, block: B:492:0x098a  */
    /* JADX WARN: Code duplicated, block: B:494:0x098e  */
    /* JADX WARN: Code duplicated, block: B:496:0x099a  */
    /* JADX WARN: Code duplicated, block: B:498:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:502:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:504:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:505:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:507:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:509:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:513:0x09f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:516:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:518:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:520:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:526:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:529:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:531:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:533:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:534:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:536:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:539:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:542:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:546:0x0a77 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:549:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:551:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:553:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:556:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:559:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:562:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:564:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:567:0x0ad3  */
    /* JADX WARN: Code duplicated, block: B:570:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:572:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:578:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:581:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:583:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:585:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:588:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:590:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:592:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:593:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:597:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:600:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:602:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:604:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:606:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:608:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:611:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:613:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:619:0x0c1a  */
    /* JADX WARN: Code duplicated, block: B:620:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:622:0x0c2d  */
    /* JADX WARN: Code duplicated, block: B:625:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:630:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:641:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:645:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x039c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x03f2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:661:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x045c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x05b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x05a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x085f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x085a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x09b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x0179  */
    /* JADX WARN: Code duplicated, block: B:7:0x002c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:82:0x0187  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f7  */
    /* JADX WARN: Instruction removed from duplicated block: B:641:0x0c6b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r46v2, types: [com.aibrowser.runtime.l3, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r46v3 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r5v106, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v108 */
    /* JADX WARN: Type inference failed for: r5v113 */
    /* JADX WARN: Type inference failed for: r5v114 */
    /* JADX WARN: Type inference failed for: r5v118 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v155 */
    /* JADX WARN: Type inference failed for: r5v156 */
    /* JADX WARN: Type inference failed for: r5v157 */
    /* JADX WARN: Type inference failed for: r5v158 */
    /* JADX WARN: Type inference failed for: r5v159 */
    /* JADX WARN: Type inference failed for: r5v160 */
    /* JADX WARN: Type inference failed for: r5v161 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v96, types: [com.aibrowser.runtime.i63] */
    /* JADX WARN: Type inference failed for: r5v97 */
    /* JADX WARN: Type inference failed for: r5v98, types: [com.aibrowser.runtime.i63] */
    /* JADX WARN: Type inference failed for: r6v126 */
    /* JADX WARN: Type inference failed for: r6v135 */
    /* JADX WARN: Type inference failed for: r6v136 */
    /* JADX WARN: Type inference failed for: r6v137 */
    /* JADX WARN: Type inference failed for: r6v138 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v79 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v80, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32, types: [com.aibrowser.runtime.zd] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.aibrowser.runtime.zd] */
    @Override // com.aibrowser.runtime.d45
    public final l3 g(int i) {
        ?? Obtain;
        l3 l3Var;
        int i2;
        Bundle extras;
        ?? r46;
        int i3;
        nm5 nm5VarL;
        ?? r7;
        int iIntValue;
        Integer numValueOf;
        ct3 ct3Var;
        ax5 ax5Var;
        Resources resources;
        hm5 hm5Var;
        du3 du3Var;
        Object objG;
        ?? r6;
        l75 l75Var;
        AccessibilityManager accessibilityManager;
        ax5 ax5Var2;
        boolean zE;
        List listI;
        int size;
        boolean z;
        int i4;
        int i5;
        int i6;
        ?? r8;
        an anVarL;
        zd zdVar;
        ct3 ct3Var2;
        nm5 nm5Var;
        du3 du3Var2;
        hm5 hm5Var2;
        Resources resources2;
        ?? r15;
        ?? r0;
        tm5 tm5Var;
        du3 du3Var3;
        nm5 nm5Var2;
        String strK;
        Object objG2;
        ?? r3;
        ke6 ke6Var;
        Object objG3;
        ?? r4;
        Boolean bool;
        int i7;
        hm5 hm5Var3;
        Object objG4;
        ?? r5;
        List list;
        ?? r9;
        Object objG5;
        ?? r10;
        String str;
        Object objG6;
        ?? r11;
        boolean z2;
        Object objG7;
        ?? r12;
        int i8;
        Object objG8;
        ?? r13;
        Boolean bool2;
        Object objG9;
        ?? r14;
        Integer num;
        int iIntValue2;
        tm5 tm5Var2;
        zd zdVar2;
        boolean z3;
        ?? r16;
        nm5 nm5VarL2;
        ?? r17;
        Object objG10;
        ?? r18;
        ig3 ig3Var;
        Object objG11;
        ?? r19;
        q2 q2Var;
        l3 l3Var2;
        q2 q2Var2;
        q2 q2Var3;
        String strO;
        ArrayList arrayList;
        CharSequence charSequenceE;
        ju4 ju4Var;
        float f;
        Object objG12;
        ?? r20;
        fs0 fs0Var;
        ArrayList arrayList2;
        Object objG13;
        ?? r21;
        float f2;
        boolean zN;
        int size2;
        int size3;
        List listI2;
        int size4;
        int i9;
        nm5 nm5Var3;
        vd5 vd5Var;
        vd5 vd5Var2;
        int iD;
        ?? r2;
        sd sdVar;
        int iD2;
        String str2;
        l3 l3Var3;
        dk dkVarI;
        dk dkVarI2;
        q2 q2Var4;
        q2 q2Var5;
        q2 q2Var6;
        tm5 tm5Var3;
        List list2;
        int size5;
        dt3 dt3Var;
        int i10;
        ax5 ax5Var3;
        pt3 pt3Var;
        int[] iArr;
        int i11;
        int[] iArrCopyOf;
        int i12;
        int i13;
        pt3 pt3Var2;
        ArrayList arrayList3;
        int i14;
        Object objG14;
        ?? r22;
        Object objG15;
        ?? r23;
        Object objG16;
        ?? r24;
        boolean zU;
        p53 p53Var;
        i63 i63Var;
        e3 e3Var;
        e3 e3Var2;
        Object objG17;
        ?? r25;
        q2 q2Var7;
        float f3;
        float f4;
        tm5 tm5Var4;
        float f5;
        q2 q2Var8;
        ?? r26;
        List list3;
        ?? U;
        hm5 hm5VarW;
        boolean zO;
        Object objG18;
        ?? r27;
        hm5 hm5VarW2;
        q2 q2Var9;
        q2 q2Var10;
        q2 q2Var11;
        q2 q2Var12;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        Object objG19;
        ?? r110;
        boolean z4;
        boolean z5;
        int iC;
        int i15;
        int iD3;
        nm5 nm5VarL3;
        boolean zBooleanValue;
        hm5 hm5Var4;
        tm5 tm5Var5;
        boolean zBooleanValue2;
        Object objG20;
        ?? r1;
        wc1 density;
        kr krVar;
        SpannableString spannableString;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString2;
        ?? arrayList5;
        ?? arrayList6;
        int size6;
        int i16;
        ?? arrayList7;
        int size7;
        int i17;
        int size8;
        int i18;
        zm zmVar;
        int i19;
        Object obj;
        int i20;
        ve3 ve3Var;
        WeakHashMap weakHashMap;
        Object fw0Var;
        zm zmVar2;
        ue3 ue3Var;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        int size9;
        int i21;
        zm zmVar3;
        xn6 xn6Var;
        WeakHashMap weakHashMap3;
        Object uRLSpan2;
        int size10;
        int i22;
        zm zmVar4;
        int size11;
        int i23;
        zm zmVar5;
        int size12;
        int i24;
        int i25;
        int i26;
        long jA;
        k52 k52Var;
        i52 i52Var;
        eb6 eb6Var;
        qh3 qh3Var;
        long j;
        d76 d76Var;
        db6 ct0Var;
        long jA2;
        SpannableString spannableString3;
        k52 k52Var2;
        int i27;
        int i28;
        int i29;
        nm5 nm5Var4;
        tn2 tn2VarN;
        int i30;
        dk dkVar;
        pm5 pm5Var;
        boolean zO2;
        nm5 nm5Var5;
        ?? r28;
        byte b;
        byte b2;
        String strJ;
        Object parentForAccessibility;
        ?? r29;
        ?? r30;
        zd zdVar3 = this.o;
        AccessibilityManager accessibilityManager2 = zdVar3.q;
        sd sdVar2 = zdVar3.n;
        if (sdVar2.getComposeViewContext().d().m().i == cd3.k) {
            if (accessibilityManager2.isEnabled()) {
                l3Var3 = null;
            } else {
                l3Var3 = new l3(AccessibilityNodeInfo.obtain());
            }
            r30 = zdVar3;
            i8 = i;
        } else {
            pm5 pm5Var2 = (pm5) zdVar3.n().b(i);
            if (pm5Var2 == null) {
                if (accessibilityManager2.isEnabled()) {
                    l3Var3 = null;
                } else {
                    l3Var3 = new l3(AccessibilityNodeInfo.obtain());
                }
                r30 = zdVar3;
                i8 = i;
            } else {
                nm5 nm5Var6 = pm5Var2.a;
                hm5 hm5VarK = nm5Var6.k();
                i63 i63Var2 = nm5Var6.c;
                Object objG21 = hm5VarK.k.g(rm5.o);
                if (objG21 == null) {
                    objG21 = null;
                }
                boolean zO3 = qp2.o(objG21, Boolean.TRUE);
                if (!zO3) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    l3Var = new l3(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        a3.f(Obtain, zO3);
                    } else {
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            r46 = 0;
                            int i31 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zO3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i31 | i3);
                        }
                        if (i == -1) {
                            parentForAccessibility = sdVar2.getParentForAccessibility();
                            if (parentForAccessibility instanceof View) {
                                r29 = (View) parentForAccessibility;
                            } else {
                                r29 = r46;
                            }
                            l3Var.b = -1;
                            Obtain.setParent(r29);
                        } else {
                            nm5VarL = nm5Var6.l();
                            if (nm5VarL != null) {
                                numValueOf = Integer.valueOf(nm5VarL.f);
                            } else {
                                r7 = r46;
                            }
                            if (r7 != 0) {
                                r7 = numValueOf;
                                rl2.c("semanticsNode " + i + " has null parent");
                                lw.m();
                                return null;
                            }
                            iIntValue = r7.intValue();
                            if (iIntValue == sdVar2.getSemanticsOwner().a().f) {
                                r7 = numValueOf;
                                iIntValue = -1;
                            }
                            r7 = numValueOf;
                            l3Var.b = iIntValue;
                            Obtain.setParent(sdVar2, iIntValue);
                        }
                        l3Var.c = i;
                        Obtain.setSource(sdVar2, i);
                        Obtain.setBoundsInScreen(zdVar3.f(pm5Var2));
                        ct3Var = zdVar3.T;
                        ax5Var = zdVar3.C;
                        resources = sdVar2.getContext().getResources();
                        l3Var.f("android.view.View");
                        hm5Var = nm5Var6.d;
                        du3Var = hm5Var.k;
                        if (du3Var.c(rm5.G)) {
                            l3Var.f("android.widget.EditText");
                        }
                        if (du3Var.c(rm5.C)) {
                            l3Var.f("android.widget.TextView");
                        }
                        objG = du3Var.g(rm5.z);
                        r6 = objG;
                        if (objG == null) {
                            r6 = r46;
                        }
                        l75Var = (l75) r6;
                        if (l75Var != null) {
                            b = l75Var.a;
                            if (nm5Var6.n()) {
                                accessibilityManager = accessibilityManager2;
                                b2 = 4;
                                ax5Var2 = ax5Var;
                                if (nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0).isEmpty()) {
                                }
                            } else {
                                accessibilityManager = accessibilityManager2;
                                b2 = 4;
                                ax5Var2 = ax5Var;
                            }
                            if (b == b2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                            } else if (b == 2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                            } else {
                                strJ = ip2.J(b);
                                if (b == 5 || rl3.O(nm5Var6) || hm5Var.m) {
                                    l3Var.f(strJ);
                                }
                            }
                        } else {
                            accessibilityManager = accessibilityManager2;
                            ax5Var2 = ax5Var;
                        }
                        Obtain.setPackageName(sdVar2.getContext().getPackageName());
                        Obtain.setImportantForAccessibility(b91.G(nm5Var6));
                        if (i2 >= 34) {
                            zE = a3.e(accessibilityManager);
                        } else {
                            zE = true;
                        }
                        listI = nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0);
                        size = listI.size();
                        z = zE;
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size) {
                            int i32 = size;
                            nm5Var4 = (nm5) listI.get(i5);
                            List list5 = listI;
                            tn2VarN = zdVar3.n();
                            int i33 = i5;
                            i30 = nm5Var4.f;
                            if (tn2VarN.a(i30)) {
                                dkVar = sdVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(nm5Var4.c);
                                if (i30 != -1) {
                                    if (dkVar != null) {
                                        Obtain.addChild(dkVar);
                                    } else {
                                        pm5Var = (pm5) zdVar3.n().b(i30);
                                        if (pm5Var != null || (nm5Var5 = pm5Var.a) == null) {
                                            zO2 = false;
                                        } else {
                                            Object objG22 = nm5Var5.k().k.g(rm5.o);
                                            if (objG22 == null) {
                                                r28 = objG22;
                                                r28 = r46;
                                            }
                                            r28 = objG22;
                                            zO2 = qp2.o(r28, Boolean.TRUE);
                                        }
                                        if (z || !zO2) {
                                            Obtain.addChild(sdVar2, i30);
                                        }
                                    }
                                    ct3Var.f(i30, i4);
                                    i4++;
                                }
                            }
                            i5 = i33 + 1;
                            listI = list5;
                            size = i32;
                        }
                        i6 = zdVar3.u;
                        r8 = l3Var.a;
                        if (i == i6) {
                            r8.setAccessibilityFocused(true);
                            l3Var.a(e3.d);
                        } else {
                            r8.setAccessibilityFocused(false);
                            l3Var.a(e3.c);
                        }
                        anVarL = rl3.L(nm5Var6);
                        if (anVarL != null) {
                            sdVar2.getFontFamilyResolver();
                            density = sdVar2.getDensity();
                            krVar = zdVar3.P;
                            String str3 = anVarL.l;
                            list4 = anVarL.k;
                            spannableString = new SpannableString(str3);
                            arrayList4 = anVarL.m;
                            if (arrayList4 != null) {
                                size12 = arrayList4.size();
                                i24 = 0;
                                while (i24 < size12) {
                                    ArrayList arrayList8 = arrayList4;
                                    zm zmVar6 = (zm) arrayList4.get(i24);
                                    int i34 = size12;
                                    ww5 ww5Var = (ww5) zmVar6.a;
                                    int i35 = i24;
                                    i25 = zmVar6.b;
                                    i26 = zmVar6.c;
                                    zd zdVar4 = zdVar3;
                                    jA = ww5Var.a.a();
                                    ct3 ct3Var3 = ct3Var;
                                    nm5 nm5Var7 = nm5Var6;
                                    long j2 = ww5Var.b;
                                    k52Var = ww5Var.c;
                                    i52Var = ww5Var.d;
                                    eb6Var = ww5Var.j;
                                    hm5 hm5Var5 = hm5Var;
                                    qh3Var = ww5Var.k;
                                    Resources resources3 = resources;
                                    j = ww5Var.l;
                                    d76Var = ww5Var.m;
                                    ct0Var = ww5Var.a;
                                    du3 du3Var4 = du3Var;
                                    ?? r111 = Obtain;
                                    jA2 = ct0Var.a();
                                    int i36 = ps0.h;
                                    if (!pl6.a(jA, jA2)) {
                                        if (jA != 16) {
                                            Obtain = Obtain;
                                            ct0Var = new ct0(jA);
                                        } else {
                                            Obtain = Obtain;
                                            ct0Var = cb6.a;
                                        }
                                    }
                                    Obtain = Obtain;
                                    hq2.H(spannableString, ct0Var.a(), i25, i26);
                                    spannableString3 = spannableString;
                                    hq2.I(spannableString3, j2, density, i25, i26);
                                    if (k52Var == null || i52Var != null) {
                                        if (k52Var == null) {
                                            k52Var2 = k52.m;
                                        } else {
                                            k52Var2 = k52Var;
                                        }
                                        if (i52Var != null) {
                                            i27 = i52Var.a;
                                        } else {
                                            i27 = 0;
                                        }
                                        StyleSpan styleSpan = new StyleSpan(v68.b(k52Var2, i27));
                                        i28 = 33;
                                        spannableString3.setSpan(styleSpan, i25, i26, 33);
                                    } else {
                                        i28 = 33;
                                    }
                                    if (d76Var != null) {
                                        i29 = d76Var.a;
                                        if ((i29 | 1) == i29) {
                                            spannableString3.setSpan(new UnderlineSpan(), i25, i26, i28);
                                        }
                                        if ((i29 | 2) == i29) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i25, i26, i28);
                                        }
                                    }
                                    if (eb6Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(eb6Var.a), i25, i26, i28);
                                    }
                                    if (qh3Var != null) {
                                        spannableString3.setSpan(zp8.a(qh3Var), i25, i26, i28);
                                    }
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(rl3.X(j)), i25, i26, i28);
                                    }
                                    i24 = i35 + 1;
                                    spannableString = spannableString3;
                                    Obtain = r111;
                                    arrayList4 = arrayList8;
                                    size12 = i34;
                                    zdVar3 = zdVar4;
                                    nm5Var6 = nm5Var7;
                                    ct3Var = ct3Var3;
                                    hm5Var = hm5Var5;
                                    resources = resources3;
                                    du3Var = du3Var4;
                                }
                                Obtain = Obtain;
                            }
                            zdVar = zdVar3;
                            ct3Var2 = ct3Var;
                            nm5Var = nm5Var6;
                            du3Var2 = du3Var;
                            spannableString2 = spannableString;
                            hm5Var2 = hm5Var;
                            resources2 = resources;
                            r15 = Obtain;
                            int length = str3.length();
                            arrayList5 = lq1.k;
                            if (list4 != null) {
                                arrayList6 = new ArrayList(list4.size());
                                size11 = list4.size();
                                while (i23 < size11) {
                                    Object obj2 = list4.get(i23);
                                    zmVar5 = (zm) obj2;
                                    if (!(zmVar5.a instanceof xq6) && bn.b(0, length, zmVar5.b, zmVar5.c)) {
                                        arrayList6.add(obj2);
                                    }
                                }
                            } else {
                                arrayList6 = arrayList5;
                            }
                            size6 = arrayList6.size();
                            while (i16 < size6) {
                                zm zmVar7 = (zm) arrayList6.get(i16);
                                spannableString2.setSpan(a98.b((xq6) zmVar7.a), zmVar7.b, zmVar7.c, 33);
                            }
                            int length2 = str3.length();
                            if (list4 != null) {
                                arrayList7 = new ArrayList(list4.size());
                                size10 = list4.size();
                                while (i22 < size10) {
                                    Object obj3 = list4.get(i22);
                                    zmVar4 = (zm) obj3;
                                    if (!(zmVar4.a instanceof xn6) && bn.b(0, length2, zmVar4.b, zmVar4.c)) {
                                        arrayList7.add(obj3);
                                    }
                                }
                            } else {
                                arrayList7 = arrayList5;
                            }
                            size7 = arrayList7.size();
                            while (i17 < size7) {
                                zm zmVar8 = (zm) arrayList7.get(i17);
                                xn6Var = (xn6) zmVar8.a;
                                int i37 = zmVar8.b;
                                int i38 = zmVar8.c;
                                weakHashMap3 = (WeakHashMap) krVar.l;
                                uRLSpan2 = weakHashMap3.get(xn6Var);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(xn6Var.a());
                                    weakHashMap3.put(xn6Var, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i37, i38, 33);
                            }
                            int length3 = str3.length();
                            if (list4 != null) {
                                arrayList5 = new ArrayList(list4.size());
                                size9 = list4.size();
                                while (i21 < size9) {
                                    Object obj4 = list4.get(i21);
                                    zmVar3 = (zm) obj4;
                                    if (!(zmVar3.a instanceof ve3) && bn.b(0, length3, zmVar3.b, zmVar3.c)) {
                                        arrayList5.add(obj4);
                                    }
                                }
                            }
                            size8 = arrayList5.size();
                            while (i18 < size8) {
                                zmVar = (zm) arrayList5.get(i18);
                                i19 = zmVar.b;
                                obj = zmVar.a;
                                i20 = zmVar.c;
                                if (i19 != i20) {
                                    ve3Var = (ve3) obj;
                                    if (ve3Var instanceof ue3) {
                                        obj.getClass();
                                        ue3Var = (ue3) obj;
                                        zmVar2 = new zm(i19, i20, ue3Var);
                                        weakHashMap2 = (WeakHashMap) krVar.m;
                                        uRLSpan = weakHashMap2.get(zmVar2);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(ue3Var.b());
                                            weakHashMap2.put(zmVar2, uRLSpan);
                                        }
                                        spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                    } else {
                                        weakHashMap = (WeakHashMap) krVar.n;
                                        fw0Var = weakHashMap.get(zmVar);
                                        if (fw0Var == null) {
                                            fw0Var = new fw0(ve3Var);
                                            weakHashMap.put(zmVar, fw0Var);
                                        }
                                        spannableString2.setSpan((ClickableSpan) fw0Var, i19, i20, 33);
                                    }
                                }
                            }
                            r0 = (SpannableString) zd.K(spannableString2);
                        } else {
                            zdVar = zdVar3;
                            ct3Var2 = ct3Var;
                            nm5Var = nm5Var6;
                            du3Var2 = du3Var;
                            l3Var = l3Var;
                            hm5Var2 = hm5Var;
                            resources2 = resources;
                            r15 = Obtain;
                            r0 = r46;
                        }
                        r8.setText(r0);
                        tm5Var = rm5.O;
                        du3Var3 = du3Var2;
                        if (du3Var3.c(tm5Var)) {
                            r15.setContentInvalid(true);
                            objG20 = du3Var3.g(tm5Var);
                            if (objG20 == null) {
                                r1 = objG20;
                                r1 = r46;
                            }
                            r1 = objG20;
                            r15.setError((CharSequence) r1);
                        }
                        nm5Var2 = nm5Var;
                        Resources resources4 = resources2;
                        strK = rl3.K(nm5Var2, resources4);
                        if (Build.VERSION.SDK_INT >= 30) {
                            f3.e(r8, strK);
                        } else {
                            r8.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strK);
                        }
                        r15.setCheckable(rl3.J(nm5Var2));
                        objG2 = du3Var3.g(rm5.L);
                        r3 = objG2;
                        if (objG2 == null) {
                            r3 = r46;
                        }
                        ke6Var = (ke6) r3;
                        if (ke6Var != null) {
                            if (ke6Var == ke6.k) {
                                r8.setChecked(true);
                            } else if (ke6Var == ke6.l) {
                                r8.setChecked(false);
                            }
                        }
                        objG3 = du3Var3.g(rm5.K);
                        r4 = objG3;
                        if (objG3 == null) {
                            r4 = r46;
                        }
                        bool = (Boolean) r4;
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                            if (l75Var == null) {
                                i7 = 4;
                            } else {
                                i7 = 4;
                                if (l75Var.a == 4) {
                                    r15.setSelected(zBooleanValue2);
                                }
                            }
                            r8.setChecked(zBooleanValue2);
                        } else {
                            i7 = 4;
                        }
                        hm5Var3 = hm5Var2;
                        if (hm5Var3.m || nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0).isEmpty()) {
                            objG4 = du3Var3.g(rm5.a);
                            r5 = objG4;
                            if (objG4 == null) {
                                r5 = r46;
                            }
                            list = (List) r5;
                            if (list != null) {
                                r9 = (String) is0.F0(list);
                            } else {
                                r9 = r46;
                            }
                            r15.setContentDescription(r9);
                        }
                        objG5 = du3Var3.g(rm5.A);
                        r10 = objG5;
                        if (objG5 == null) {
                            r10 = r46;
                        }
                        str = (String) r10;
                        if (str != null) {
                            nm5VarL3 = nm5Var2;
                            while (true) {
                                if (nm5VarL3 != null) {
                                    zBooleanValue = false;
                                    break;
                                }
                                hm5Var4 = nm5VarL3.d;
                                tm5Var5 = qp2.d;
                                if (hm5Var4.k.c(tm5Var5)) {
                                    zBooleanValue = ((Boolean) hm5Var4.b(tm5Var5)).booleanValue();
                                    break;
                                }
                                nm5VarL3 = nm5VarL3.l();
                            }
                            if (zBooleanValue) {
                                r15.setViewIdResourceName(str);
                            }
                        }
                        objG6 = du3Var3.g(rm5.h);
                        r11 = objG6;
                        if (objG6 == null) {
                            r11 = r46;
                        }
                        if (((nm6) r11) != null) {
                            z2 = true;
                            r8.setHeading(true);
                        } else {
                            z2 = true;
                        }
                        objG7 = du3Var3.g(rm5.i);
                        r12 = objG7;
                        if (objG7 == null) {
                            r12 = r46;
                        }
                        if (((nm6) r12) != null) {
                            r15.setTextEntryKey(z2);
                        }
                        i8 = i;
                        if (i8 != -1) {
                            iD3 = ct3Var2.d(nm5Var2.f);
                            if (iD3 != -1) {
                                r15.setDrawingOrder(iD3);
                            } else {
                                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                            }
                        }
                        r15.setPassword(du3Var3.c(rm5.N));
                        objG8 = du3Var3.g(rm5.Q);
                        r13 = objG8;
                        if (objG8 == null) {
                            r13 = r46;
                        }
                        bool2 = Boolean.TRUE;
                        r15.setEditable(qp2.o(r13, bool2));
                        objG9 = du3Var3.g(rm5.R);
                        r14 = objG9;
                        if (objG9 == null) {
                            r14 = r46;
                        }
                        num = (Integer) r14;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        r15.setMaxTextLength(iIntValue2);
                        r15.setEnabled(rl3.D(nm5Var2));
                        tm5Var2 = rm5.l;
                        r15.setFocusable(du3Var3.c(tm5Var2));
                        if (r15.isFocusable()) {
                            r15.setFocused(((Boolean) hm5Var3.b(tm5Var2)).booleanValue());
                            if (r15.isFocused()) {
                                r8.addAction(2);
                                zd zdVar5 = zdVar;
                                zdVar5.v = i8;
                                zdVar2 = zdVar5;
                            } else {
                                r16 = zdVar;
                                z3 = true;
                                r8.addAction(1);
                            }
                            r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                            if (nm5Var2.n()) {
                                nm5VarL2 = nm5Var2.l();
                                nm5VarL2.getClass();
                            } else {
                                nm5VarL2 = nm5Var2;
                            }
                            if (nm5VarL2.m().h()) {
                                r17 = 0;
                                r8.setVisibleToUser(false);
                            } else {
                                r17 = 0;
                            }
                            objG10 = du3Var3.g(rm5.k);
                            r18 = objG10;
                            if (objG10 == null) {
                                r18 = r46;
                            }
                            ig3Var = (ig3) r18;
                            if (ig3Var != null) {
                                iC = ig3Var.c();
                                if (ig3.b(iC, r17) && ig3.b(iC, 1)) {
                                    i15 = 2;
                                } else {
                                    i15 = 1;
                                }
                                r15.setLiveRegion(i15);
                            }
                            r8.setClickable(r17);
                            objG11 = du3Var3.g(gm5.b);
                            r19 = objG11;
                            if (objG11 == null) {
                                r19 = r46;
                            }
                            q2Var = (q2) r19;
                            if (q2Var == null) {
                                l3Var2 = l3Var;
                            } else {
                                objG19 = du3Var3.g(rm5.K);
                                if (objG19 == null) {
                                    r110 = objG19;
                                    r110 = r46;
                                }
                                r110 = objG19;
                                boolean zO4 = qp2.o(r110, bool2);
                                z4 = (l75Var == null && l75Var.a == 4) || (l75Var != null && l75Var.a == 3);
                                if (z4 || (z4 && !zO4)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                r8.setClickable(z5);
                                if (rl3.D(nm5Var2) || !r15.isClickable()) {
                                    l3Var2 = l3Var;
                                } else {
                                    e3 e3Var3 = new e3(16, q2Var.a);
                                    l3Var2 = l3Var;
                                    l3Var2.a(e3Var3);
                                }
                            }
                            r8.setLongClickable(false);
                            q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                            if (q2Var2 != null) {
                                r8.setLongClickable(true);
                                if (rl3.D(nm5Var2)) {
                                    l3Var2.a(new e3(32, q2Var2.a));
                                }
                            }
                            q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                            if (q2Var3 != null) {
                                l3Var2.a(new e3(16384, q2Var3.a));
                            }
                            if (rl3.D(nm5Var2)) {
                                q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                                if (q2Var9 != null) {
                                    l3Var2.a(new e3(2097152, q2Var9.a));
                                }
                                q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                                if (q2Var10 != null) {
                                    l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                                }
                                q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                                if (q2Var11 != null) {
                                    l3Var2.a(new e3(65536, q2Var11.a));
                                }
                                q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                                if (q2Var12 != null && r15.isFocused()) {
                                    primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        l3Var2.a(new e3(32768, q2Var12.a));
                                    }
                                }
                            }
                            strO = zd.o(nm5Var2);
                            if (strO != null && strO.length() != 0) {
                                r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                                q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                                if (q2Var8 != null) {
                                    r26 = q2Var8.a;
                                } else {
                                    r26 = r46;
                                }
                                l3Var2.a(new e3(131072, r26));
                                r8.addAction(256);
                                r8.addAction(512);
                                r8.setMovementGranularities(11);
                                list3 = (List) qu2.v(hm5Var3, rm5.a);
                                if ((list3 != null || list3.isEmpty()) && du3Var3.c(gm5.a) && (!du3Var3.c(rm5.G) || qp2.o(qu2.v(hm5Var3, tm5Var2), bool2))) {
                                    U = i63Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = r46;
                                            break;
                                        }
                                        hm5VarW2 = U.w();
                                        if (hm5VarW2 == null && hm5VarW2.m) {
                                            if (hm5VarW2.k.c(rm5.G)) {
                                                break;
                                            }
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    } else {
                                        hm5VarW = U.w();
                                        if (hm5VarW != null) {
                                            objG18 = hm5VarW.k.g(rm5.l);
                                            if (objG18 == null) {
                                                r27 = objG18;
                                                r27 = r46;
                                            }
                                            r27 = objG18;
                                            zO = qp2.o(r27, Boolean.TRUE);
                                        } else {
                                            zO = false;
                                        }
                                        if (zO) {
                                            r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            arrayList.add("androidx.compose.ui.semantics.id");
                            charSequenceE = l3Var2.e();
                            if (charSequenceE != null && charSequenceE.length() != 0 && du3Var3.c(gm5.a)) {
                                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (du3Var3.c(rm5.A)) {
                                arrayList.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (du3Var3.c(rm5.S)) {
                                arrayList.add("androidx.compose.ui.semantics.shapeType");
                                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            r15.setAvailableExtraData(arrayList);
                            ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                            f = 0.0f;
                            if (ju4Var != null) {
                                f3 = ju4Var.a;
                                f4 = ju4Var.b.a;
                                tm5Var4 = gm5.i;
                                if (du3Var3.c(tm5Var4)) {
                                    l3Var2.f("android.widget.SeekBar");
                                } else {
                                    l3Var2.f("android.widget.ProgressBar");
                                }
                                if (ju4Var != ju4.c) {
                                    r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                                }
                                if (du3Var3.c(tm5Var4) && rl3.D(nm5Var2)) {
                                    if (f4 < 0.0f) {
                                        f5 = 0.0f;
                                    } else {
                                        f5 = f4;
                                    }
                                    if (f3 < f5) {
                                        l3Var2.a(e3.e);
                                    }
                                    if (0.0f <= f4) {
                                        f4 = 0.0f;
                                    }
                                    if (f3 > f4) {
                                        l3Var2.a(e3.f);
                                    }
                                }
                            }
                            if (rl3.D(nm5Var2) && (q2Var7 = (q2) qu2.v(hm5Var3, gm5.i)) != null) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                            }
                            objG12 = nm5Var2.k().k.g(rm5.f);
                            r20 = objG12;
                            if (objG12 == null) {
                                r20 = r46;
                            }
                            fs0Var = (fs0) r20;
                            if (fs0Var != null) {
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                                f2 = 0.0f;
                            } else {
                                arrayList2 = new ArrayList();
                                objG13 = nm5Var2.k().k.g(rm5.e);
                                if (objG13 == null) {
                                    r21 = objG13;
                                    r21 = r46;
                                }
                                if (r21 != 0) {
                                    listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                    size4 = listI2.size();
                                    i9 = 0;
                                    while (i9 < size4) {
                                        nm5Var3 = (nm5) listI2.get(i9);
                                        float f6 = f;
                                        if (nm5Var3.k().k.c(rm5.K)) {
                                            arrayList2.add(nm5Var3);
                                        }
                                        i9++;
                                        f = f6;
                                    }
                                }
                                f2 = f;
                                if (!arrayList2.isEmpty()) {
                                    zN = b91.n(arrayList2);
                                    if (zN) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList2.size();
                                    }
                                    if (zN) {
                                        size3 = arrayList2.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                                }
                            }
                            b91.N(l3Var2, nm5Var2);
                            vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                            q2 q2Var13 = (q2) qu2.v(hm5Var3, gm5.d);
                            if (vd5Var != null && q2Var13 != null) {
                                objG16 = nm5Var2.k().k.g(rm5.f);
                                if (objG16 == null) {
                                    r24 = objG16;
                                    r24 = r46;
                                }
                                if (r24 == 0) {
                                    objG17 = nm5Var2.k().k.g(rm5.e);
                                    r25 = objG17;
                                    if (objG17 == null) {
                                        r25 = r46;
                                    }
                                    if (r25 == 0) {
                                        l3Var2.f("android.widget.HorizontalScrollView");
                                    }
                                }
                                if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                    r8.setScrollable(true);
                                }
                                if (rl3.D(nm5Var2)) {
                                    zU = zd.u(vd5Var);
                                    p53Var = p53.l;
                                    if (zU) {
                                        l3Var2.a(e3.e);
                                        if (i63Var.J == p53Var) {
                                            i63Var = i63Var2;
                                            e3Var2 = e3.h;
                                        } else {
                                            i63Var = i63Var2;
                                            e3Var2 = e3.j;
                                        }
                                        l3Var2.a(e3Var2);
                                    } else {
                                        i63Var = i63Var2;
                                    }
                                    if (zd.t(vd5Var)) {
                                        l3Var2.a(e3.f);
                                        if (i63Var.J == p53Var) {
                                            e3Var = e3.j;
                                        } else {
                                            e3Var = e3.h;
                                        }
                                        l3Var2.a(e3Var);
                                    }
                                }
                            }
                            vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                            if (vd5Var2 != null && q2Var13 != null) {
                                objG14 = nm5Var2.k().k.g(rm5.f);
                                if (objG14 == null) {
                                    r22 = objG14;
                                    r22 = r46;
                                }
                                if (r22 == 0) {
                                    objG15 = nm5Var2.k().k.g(rm5.e);
                                    r23 = objG15;
                                    if (objG15 == null) {
                                        r23 = r46;
                                    }
                                    if (r23 == 0) {
                                        l3Var2.f("android.widget.ScrollView");
                                    }
                                }
                                if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                    r8.setScrollable(true);
                                }
                                if (rl3.D(nm5Var2)) {
                                    if (zd.u(vd5Var2)) {
                                        l3Var2.a(e3.e);
                                        l3Var2.a(e3.i);
                                    }
                                    if (zd.t(vd5Var2)) {
                                        l3Var2.a(e3.f);
                                        l3Var2.a(e3.g);
                                    }
                                }
                            }
                            qp2.m(l3Var2, nm5Var2);
                            r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                            if (rl3.D(nm5Var2)) {
                                q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                                if (q2Var4 != null) {
                                    l3Var2.a(new e3(262144, q2Var4.a));
                                }
                                q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                                if (q2Var5 != null) {
                                    l3Var2.a(new e3(524288, q2Var5.a));
                                }
                                q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                                if (q2Var6 != null) {
                                    l3Var2.a(new e3(1048576, q2Var6.a));
                                }
                                tm5Var3 = gm5.x;
                                if (du3Var3.c(tm5Var3)) {
                                    list2 = (List) hm5Var3.b(tm5Var3);
                                    size5 = list2.size();
                                    dt3Var = zd.X;
                                    i10 = dt3Var.b;
                                    if (size5 < i10) {
                                        lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                        return r46;
                                    }
                                    ax5 ax5Var4 = new ax5(0);
                                    pt3 pt3VarA = u14.a();
                                    ax5Var3 = ax5Var2;
                                    if (ax5Var3.k) {
                                        qp2.M(ax5Var3);
                                    }
                                    if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                        pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                        iArr = dt3Var.a;
                                        i11 = dt3Var.b;
                                        iArrCopyOf = new int[16];
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < i11) {
                                            int i39 = iArr[i12];
                                            int i40 = i11;
                                            i14 = i13 + 1;
                                            pt3 pt3Var3 = pt3Var;
                                            if (iArrCopyOf.length < i14) {
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                            }
                                            iArrCopyOf[i13] = i39;
                                            i12++;
                                            i13 = i14;
                                            i11 = i40;
                                            pt3Var = pt3Var3;
                                        }
                                        pt3Var2 = pt3Var;
                                        arrayList3 = new ArrayList();
                                        if (list2.size() <= 0) {
                                            ps4.w(list2.get(0));
                                            pt3Var2.getClass();
                                            throw r46;
                                        }
                                        if (arrayList3.size() > 0) {
                                            ps4.w(arrayList3.get(0));
                                            if (i13 > 0) {
                                                int i41 = iArrCopyOf[0];
                                                throw r46;
                                            }
                                            yn7.g("Index must be between 0 and size");
                                            throw r46;
                                        }
                                    } else if (list2.size() > 0) {
                                        ps4.w(list2.get(0));
                                        dt3Var.c(0);
                                        throw r46;
                                    }
                                    r16.B.d(i8, ax5Var4);
                                    ax5Var3.d(i8, pt3VarA);
                                }
                            }
                            r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources4));
                            iD = r16.L.d(i8);
                            if (iD != -1) {
                                dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                                if (dkVarI2 != null) {
                                    r8.setTraversalBefore(dkVarI2);
                                    sdVar = sdVar2;
                                } else {
                                    sdVar = sdVar2;
                                    r8.setTraversalBefore(sdVar, iD);
                                }
                                ?? r31 = r46;
                                r16.e(i8, l3Var2, r16.N, r31);
                                r2 = r31;
                            } else {
                                r2 = r46;
                                sdVar = sdVar2;
                            }
                            iD2 = r16.M.d(i8);
                            if (iD2 != -1 && (dkVarI = ip2.I(sdVar.getAndroidViewsHandler$ui(), iD2)) != null) {
                                r8.setTraversalAfter(dkVarI);
                                r16.e(i8, l3Var2, r16.O, r2);
                            }
                            str2 = (String) qu2.v(hm5Var3, qp2.e);
                            if (str2 != null) {
                                l3Var2.f(str2);
                            }
                            l3Var3 = l3Var2;
                            r30 = r16;
                        } else {
                            zdVar2 = zdVar;
                        }
                        z3 = true;
                        r16 = zdVar2;
                        r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                        if (nm5Var2.n()) {
                            nm5VarL2 = nm5Var2.l();
                            nm5VarL2.getClass();
                        } else {
                            nm5VarL2 = nm5Var2;
                        }
                        if (nm5VarL2.m().h()) {
                            r17 = 0;
                            r8.setVisibleToUser(false);
                        } else {
                            r17 = 0;
                        }
                        objG10 = du3Var3.g(rm5.k);
                        r18 = objG10;
                        if (objG10 == null) {
                            r18 = r46;
                        }
                        ig3Var = (ig3) r18;
                        if (ig3Var != null) {
                            iC = ig3Var.c();
                            if (ig3.b(iC, r17)) {
                                i15 = 1;
                            } else {
                                i15 = 2;
                            }
                            r15.setLiveRegion(i15);
                        }
                        r8.setClickable(r17);
                        objG11 = du3Var3.g(gm5.b);
                        r19 = objG11;
                        if (objG11 == null) {
                            r19 = r46;
                        }
                        q2Var = (q2) r19;
                        if (q2Var == null) {
                            l3Var2 = l3Var;
                        } else {
                            objG19 = du3Var3.g(rm5.K);
                            if (objG19 == null) {
                                r110 = objG19;
                                r110 = r46;
                            }
                            r110 = objG19;
                            boolean zO5 = qp2.o(r110, bool2);
                            if (l75Var == null) {
                            }
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            r8.setClickable(z5);
                            if (rl3.D(nm5Var2)) {
                                l3Var2 = l3Var;
                            } else {
                                l3Var2 = l3Var;
                            }
                        }
                        r8.setLongClickable(false);
                        q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                        if (q2Var2 != null) {
                            r8.setLongClickable(true);
                            if (rl3.D(nm5Var2)) {
                                l3Var2.a(new e3(32, q2Var2.a));
                            }
                        }
                        q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                        if (q2Var3 != null) {
                            l3Var2.a(new e3(16384, q2Var3.a));
                        }
                        if (rl3.D(nm5Var2)) {
                            q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                            if (q2Var9 != null) {
                                l3Var2.a(new e3(2097152, q2Var9.a));
                            }
                            q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                            if (q2Var10 != null) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                            }
                            q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                            if (q2Var11 != null) {
                                l3Var2.a(new e3(65536, q2Var11.a));
                            }
                            q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                            if (q2Var12 != null) {
                                primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    l3Var2.a(new e3(32768, q2Var12.a));
                                }
                            }
                        }
                        strO = zd.o(nm5Var2);
                        if (strO != null) {
                            r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                            q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                            if (q2Var8 != null) {
                                r26 = q2Var8.a;
                            } else {
                                r26 = r46;
                            }
                            l3Var2.a(new e3(131072, r26));
                            r8.addAction(256);
                            r8.addAction(512);
                            r8.setMovementGranularities(11);
                            list3 = (List) qu2.v(hm5Var3, rm5.a);
                            if (list3 != null) {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = l3Var2.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (du3Var3.c(rm5.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (du3Var3.c(rm5.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r15.setAvailableExtraData(arrayList);
                        ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                        f = 0.0f;
                        if (ju4Var != null) {
                            f3 = ju4Var.a;
                            f4 = ju4Var.b.a;
                            tm5Var4 = gm5.i;
                            if (du3Var3.c(tm5Var4)) {
                                l3Var2.f("android.widget.SeekBar");
                            } else {
                                l3Var2.f("android.widget.ProgressBar");
                            }
                            if (ju4Var != ju4.c) {
                                r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                            }
                            if (du3Var3.c(tm5Var4)) {
                                if (f4 < 0.0f) {
                                    f5 = 0.0f;
                                } else {
                                    f5 = f4;
                                }
                                if (f3 < f5) {
                                    l3Var2.a(e3.e);
                                }
                                if (0.0f <= f4) {
                                    f4 = 0.0f;
                                }
                                if (f3 > f4) {
                                    l3Var2.a(e3.f);
                                }
                            }
                        }
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                        }
                        objG12 = nm5Var2.k().k.g(rm5.f);
                        r20 = objG12;
                        if (objG12 == null) {
                            r20 = r46;
                        }
                        fs0Var = (fs0) r20;
                        if (fs0Var != null) {
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                            f2 = 0.0f;
                        } else {
                            arrayList2 = new ArrayList();
                            objG13 = nm5Var2.k().k.g(rm5.e);
                            if (objG13 == null) {
                                r21 = objG13;
                                r21 = r46;
                            }
                            if (r21 != 0) {
                                listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                i9 = 0;
                                while (i9 < size4) {
                                    nm5Var3 = (nm5) listI2.get(i9);
                                    float f7 = f;
                                    if (nm5Var3.k().k.c(rm5.K)) {
                                        arrayList2.add(nm5Var3);
                                    }
                                    i9++;
                                    f = f7;
                                }
                            }
                            f2 = f;
                            if (!arrayList2.isEmpty()) {
                                zN = b91.n(arrayList2);
                                if (zN) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zN) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        b91.N(l3Var2, nm5Var2);
                        vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                        q2 q2Var14 = (q2) qu2.v(hm5Var3, gm5.d);
                        if (vd5Var != null) {
                            objG16 = nm5Var2.k().k.g(rm5.f);
                            if (objG16 == null) {
                                r24 = objG16;
                                r24 = r46;
                            }
                            if (r24 == 0) {
                                objG17 = nm5Var2.k().k.g(rm5.e);
                                r25 = objG17;
                                if (objG17 == null) {
                                    r25 = r46;
                                }
                                if (r25 == 0) {
                                    l3Var2.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                zU = zd.u(vd5Var);
                                p53Var = p53.l;
                                if (zU) {
                                    l3Var2.a(e3.e);
                                    if (i63Var.J == p53Var) {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.h;
                                    } else {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.j;
                                    }
                                    l3Var2.a(e3Var2);
                                } else {
                                    i63Var = i63Var2;
                                }
                                if (zd.t(vd5Var)) {
                                    l3Var2.a(e3.f);
                                    if (i63Var.J == p53Var) {
                                        e3Var = e3.j;
                                    } else {
                                        e3Var = e3.h;
                                    }
                                    l3Var2.a(e3Var);
                                }
                            }
                        }
                        vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                        if (vd5Var2 != null) {
                            objG14 = nm5Var2.k().k.g(rm5.f);
                            if (objG14 == null) {
                                r22 = objG14;
                                r22 = r46;
                            }
                            if (r22 == 0) {
                                objG15 = nm5Var2.k().k.g(rm5.e);
                                r23 = objG15;
                                if (objG15 == null) {
                                    r23 = r46;
                                }
                                if (r23 == 0) {
                                    l3Var2.f("android.widget.ScrollView");
                                }
                            }
                            if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                if (zd.u(vd5Var2)) {
                                    l3Var2.a(e3.e);
                                    l3Var2.a(e3.i);
                                }
                                if (zd.t(vd5Var2)) {
                                    l3Var2.a(e3.f);
                                    l3Var2.a(e3.g);
                                }
                            }
                        }
                        qp2.m(l3Var2, nm5Var2);
                        r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                        if (rl3.D(nm5Var2)) {
                            q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                            if (q2Var4 != null) {
                                l3Var2.a(new e3(262144, q2Var4.a));
                            }
                            q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                            if (q2Var5 != null) {
                                l3Var2.a(new e3(524288, q2Var5.a));
                            }
                            q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                            if (q2Var6 != null) {
                                l3Var2.a(new e3(1048576, q2Var6.a));
                            }
                            tm5Var3 = gm5.x;
                            if (du3Var3.c(tm5Var3)) {
                                list2 = (List) hm5Var3.b(tm5Var3);
                                size5 = list2.size();
                                dt3Var = zd.X;
                                i10 = dt3Var.b;
                                if (size5 < i10) {
                                    lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                    return r46;
                                }
                                ax5 ax5Var5 = new ax5(0);
                                pt3 pt3VarA2 = u14.a();
                                ax5Var3 = ax5Var2;
                                if (ax5Var3.k) {
                                    qp2.M(ax5Var3);
                                }
                                if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                    pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                    iArr = dt3Var.a;
                                    i11 = dt3Var.b;
                                    iArrCopyOf = new int[16];
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < i11) {
                                        int i310 = iArr[i12];
                                        int i42 = i11;
                                        i14 = i13 + 1;
                                        pt3 pt3Var4 = pt3Var;
                                        if (iArrCopyOf.length < i14) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i13] = i310;
                                        i12++;
                                        i13 = i14;
                                        i11 = i42;
                                        pt3Var = pt3Var4;
                                    }
                                    pt3Var2 = pt3Var;
                                    arrayList3 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        ps4.w(list2.get(0));
                                        pt3Var2.getClass();
                                        throw r46;
                                    }
                                    if (arrayList3.size() > 0) {
                                        ps4.w(arrayList3.get(0));
                                        if (i13 > 0) {
                                            int i43 = iArrCopyOf[0];
                                            throw r46;
                                        }
                                        yn7.g("Index must be between 0 and size");
                                        throw r46;
                                    }
                                } else if (list2.size() > 0) {
                                    ps4.w(list2.get(0));
                                    dt3Var.c(0);
                                    throw r46;
                                }
                                r16.B.d(i8, ax5Var5);
                                ax5Var3.d(i8, pt3VarA2);
                            }
                        }
                        r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources4));
                        iD = r16.L.d(i8);
                        if (iD != -1) {
                            dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                            if (dkVarI2 != null) {
                                r8.setTraversalBefore(dkVarI2);
                                sdVar = sdVar2;
                            } else {
                                sdVar = sdVar2;
                                r8.setTraversalBefore(sdVar, iD);
                            }
                            ?? r32 = r46;
                            r16.e(i8, l3Var2, r16.N, r32);
                            r2 = r32;
                        } else {
                            r2 = r46;
                            sdVar = sdVar2;
                        }
                        iD2 = r16.M.d(i8);
                        if (iD2 != -1) {
                            r8.setTraversalAfter(dkVarI);
                            r16.e(i8, l3Var2, r16.O, r2);
                        }
                        str2 = (String) qu2.v(hm5Var3, qp2.e);
                        if (str2 != null) {
                            l3Var2.f(str2);
                        }
                        l3Var3 = l3Var2;
                        r30 = r16;
                    }
                    r46 = 0;
                    if (i == -1) {
                        parentForAccessibility = sdVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r29 = (View) parentForAccessibility;
                        } else {
                            r29 = r46;
                        }
                        l3Var.b = -1;
                        Obtain.setParent(r29);
                    } else {
                        nm5VarL = nm5Var6.l();
                        if (nm5VarL != null) {
                            numValueOf = Integer.valueOf(nm5VarL.f);
                        } else {
                            r7 = r46;
                        }
                        if (r7 != 0) {
                            r7 = numValueOf;
                            rl2.c("semanticsNode " + i + " has null parent");
                            lw.m();
                            return null;
                        }
                        iIntValue = r7.intValue();
                        if (iIntValue == sdVar2.getSemanticsOwner().a().f) {
                            r7 = numValueOf;
                            iIntValue = -1;
                        }
                        r7 = numValueOf;
                        l3Var.b = iIntValue;
                        Obtain.setParent(sdVar2, iIntValue);
                    }
                    l3Var.c = i;
                    Obtain.setSource(sdVar2, i);
                    Obtain.setBoundsInScreen(zdVar3.f(pm5Var2));
                    ct3Var = zdVar3.T;
                    ax5Var = zdVar3.C;
                    resources = sdVar2.getContext().getResources();
                    l3Var.f("android.view.View");
                    hm5Var = nm5Var6.d;
                    du3Var = hm5Var.k;
                    if (du3Var.c(rm5.G)) {
                        l3Var.f("android.widget.EditText");
                    }
                    if (du3Var.c(rm5.C)) {
                        l3Var.f("android.widget.TextView");
                    }
                    objG = du3Var.g(rm5.z);
                    r6 = objG;
                    if (objG == null) {
                        r6 = r46;
                    }
                    l75Var = (l75) r6;
                    if (l75Var != null) {
                        b = l75Var.a;
                        if (nm5Var6.n()) {
                            accessibilityManager = accessibilityManager2;
                            b2 = 4;
                            ax5Var2 = ax5Var;
                            if (nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        } else {
                            accessibilityManager = accessibilityManager2;
                            b2 = 4;
                            ax5Var2 = ax5Var;
                        }
                        if (b == b2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (b == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strJ = ip2.J(b);
                            if (b == 5) {
                                l3Var.f(strJ);
                            } else {
                                l3Var.f(strJ);
                            }
                        }
                    } else {
                        accessibilityManager = accessibilityManager2;
                        ax5Var2 = ax5Var;
                    }
                    Obtain.setPackageName(sdVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(b91.G(nm5Var6));
                    if (i2 >= 34) {
                        zE = a3.e(accessibilityManager);
                    } else {
                        zE = true;
                    }
                    listI = nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0);
                    size = listI.size();
                    z = zE;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        int i311 = size;
                        nm5Var4 = (nm5) listI.get(i5);
                        List list6 = listI;
                        tn2VarN = zdVar3.n();
                        int i312 = i5;
                        i30 = nm5Var4.f;
                        if (tn2VarN.a(i30)) {
                            dkVar = sdVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(nm5Var4.c);
                            if (i30 != -1) {
                                if (dkVar != null) {
                                    Obtain.addChild(dkVar);
                                } else {
                                    pm5Var = (pm5) zdVar3.n().b(i30);
                                    if (pm5Var != null) {
                                        zO2 = false;
                                    } else {
                                        zO2 = false;
                                    }
                                    if (z) {
                                        Obtain.addChild(sdVar2, i30);
                                    } else {
                                        Obtain.addChild(sdVar2, i30);
                                    }
                                }
                                ct3Var.f(i30, i4);
                                i4++;
                            }
                        }
                        i5 = i312 + 1;
                        listI = list6;
                        size = i311;
                    }
                    i6 = zdVar3.u;
                    r8 = l3Var.a;
                    if (i == i6) {
                        r8.setAccessibilityFocused(true);
                        l3Var.a(e3.d);
                    } else {
                        r8.setAccessibilityFocused(false);
                        l3Var.a(e3.c);
                    }
                    anVarL = rl3.L(nm5Var6);
                    if (anVarL != null) {
                        sdVar2.getFontFamilyResolver();
                        density = sdVar2.getDensity();
                        krVar = zdVar3.P;
                        String str4 = anVarL.l;
                        list4 = anVarL.k;
                        spannableString = new SpannableString(str4);
                        arrayList4 = anVarL.m;
                        if (arrayList4 != null) {
                            size12 = arrayList4.size();
                            i24 = 0;
                            while (i24 < size12) {
                                ArrayList arrayList9 = arrayList4;
                                zm zmVar9 = (zm) arrayList4.get(i24);
                                int i313 = size12;
                                ww5 ww5Var2 = (ww5) zmVar9.a;
                                int i314 = i24;
                                i25 = zmVar9.b;
                                i26 = zmVar9.c;
                                zd zdVar6 = zdVar3;
                                jA = ww5Var2.a.a();
                                ct3 ct3Var4 = ct3Var;
                                nm5 nm5Var8 = nm5Var6;
                                long j3 = ww5Var2.b;
                                k52Var = ww5Var2.c;
                                i52Var = ww5Var2.d;
                                eb6Var = ww5Var2.j;
                                hm5 hm5Var6 = hm5Var;
                                qh3Var = ww5Var2.k;
                                Resources resources5 = resources;
                                j = ww5Var2.l;
                                d76Var = ww5Var2.m;
                                ct0Var = ww5Var2.a;
                                du3 du3Var5 = du3Var;
                                ?? r112 = Obtain;
                                jA2 = ct0Var.a();
                                int i315 = ps0.h;
                                if (!pl6.a(jA, jA2)) {
                                    if (jA != 16) {
                                        Obtain = Obtain;
                                        ct0Var = new ct0(jA);
                                    } else {
                                        Obtain = Obtain;
                                        ct0Var = cb6.a;
                                    }
                                }
                                Obtain = Obtain;
                                hq2.H(spannableString, ct0Var.a(), i25, i26);
                                spannableString3 = spannableString;
                                hq2.I(spannableString3, j3, density, i25, i26);
                                if (k52Var == null) {
                                    if (k52Var == null) {
                                        k52Var2 = k52.m;
                                    } else {
                                        k52Var2 = k52Var;
                                    }
                                    if (i52Var != null) {
                                        i27 = i52Var.a;
                                    } else {
                                        i27 = 0;
                                    }
                                    StyleSpan styleSpan2 = new StyleSpan(v68.b(k52Var2, i27));
                                    i28 = 33;
                                    spannableString3.setSpan(styleSpan2, i25, i26, 33);
                                } else {
                                    if (k52Var == null) {
                                        k52Var2 = k52.m;
                                    } else {
                                        k52Var2 = k52Var;
                                    }
                                    if (i52Var != null) {
                                        i27 = i52Var.a;
                                    } else {
                                        i27 = 0;
                                    }
                                    StyleSpan styleSpan3 = new StyleSpan(v68.b(k52Var2, i27));
                                    i28 = 33;
                                    spannableString3.setSpan(styleSpan3, i25, i26, 33);
                                }
                                if (d76Var != null) {
                                    i29 = d76Var.a;
                                    if ((i29 | 1) == i29) {
                                        spannableString3.setSpan(new UnderlineSpan(), i25, i26, i28);
                                    }
                                    if ((i29 | 2) == i29) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i25, i26, i28);
                                    }
                                }
                                if (eb6Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(eb6Var.a), i25, i26, i28);
                                }
                                if (qh3Var != null) {
                                    spannableString3.setSpan(zp8.a(qh3Var), i25, i26, i28);
                                }
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(rl3.X(j)), i25, i26, i28);
                                }
                                i24 = i314 + 1;
                                spannableString = spannableString3;
                                Obtain = r112;
                                arrayList4 = arrayList9;
                                size12 = i313;
                                zdVar3 = zdVar6;
                                nm5Var6 = nm5Var8;
                                ct3Var = ct3Var4;
                                hm5Var = hm5Var6;
                                resources = resources5;
                                du3Var = du3Var5;
                            }
                            Obtain = Obtain;
                        }
                        zdVar = zdVar3;
                        ct3Var2 = ct3Var;
                        nm5Var = nm5Var6;
                        du3Var2 = du3Var;
                        spannableString2 = spannableString;
                        hm5Var2 = hm5Var;
                        resources2 = resources;
                        r15 = Obtain;
                        int length4 = str4.length();
                        arrayList5 = lq1.k;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i23 < size11) {
                                Object obj5 = list4.get(i23);
                                zmVar5 = (zm) obj5;
                                if (!(zmVar5.a instanceof xq6)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size6 = arrayList6.size();
                        while (i16 < size6) {
                            zm zmVar10 = (zm) arrayList6.get(i16);
                            spannableString2.setSpan(a98.b((xq6) zmVar10.a), zmVar10.b, zmVar10.c, 33);
                        }
                        int length5 = str4.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size10 = list4.size();
                            while (i22 < size10) {
                                Object obj6 = list4.get(i22);
                                zmVar4 = (zm) obj6;
                                if (!(zmVar4.a instanceof xn6)) {
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size7 = arrayList7.size();
                        while (i17 < size7) {
                            zm zmVar11 = (zm) arrayList7.get(i17);
                            xn6Var = (xn6) zmVar11.a;
                            int i316 = zmVar11.b;
                            int i317 = zmVar11.c;
                            weakHashMap3 = (WeakHashMap) krVar.l;
                            uRLSpan2 = weakHashMap3.get(xn6Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(xn6Var.a());
                                weakHashMap3.put(xn6Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i316, i317, 33);
                        }
                        int length6 = str4.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size9 = list4.size();
                            while (i21 < size9) {
                                Object obj7 = list4.get(i21);
                                zmVar3 = (zm) obj7;
                                if (!(zmVar3.a instanceof ve3)) {
                                }
                            }
                        }
                        size8 = arrayList5.size();
                        while (i18 < size8) {
                            zmVar = (zm) arrayList5.get(i18);
                            i19 = zmVar.b;
                            obj = zmVar.a;
                            i20 = zmVar.c;
                            if (i19 != i20) {
                                ve3Var = (ve3) obj;
                                if (ve3Var instanceof ue3) {
                                    obj.getClass();
                                    ue3Var = (ue3) obj;
                                    zmVar2 = new zm(i19, i20, ue3Var);
                                    weakHashMap2 = (WeakHashMap) krVar.m;
                                    uRLSpan = weakHashMap2.get(zmVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(ue3Var.b());
                                        weakHashMap2.put(zmVar2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) krVar.n;
                                    fw0Var = weakHashMap.get(zmVar);
                                    if (fw0Var == null) {
                                        fw0Var = new fw0(ve3Var);
                                        weakHashMap.put(zmVar, fw0Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) fw0Var, i19, i20, 33);
                                }
                            }
                        }
                        r0 = (SpannableString) zd.K(spannableString2);
                    } else {
                        zdVar = zdVar3;
                        ct3Var2 = ct3Var;
                        nm5Var = nm5Var6;
                        du3Var2 = du3Var;
                        l3Var = l3Var;
                        hm5Var2 = hm5Var;
                        resources2 = resources;
                        r15 = Obtain;
                        r0 = r46;
                    }
                    r8.setText(r0);
                    tm5Var = rm5.O;
                    du3Var3 = du3Var2;
                    if (du3Var3.c(tm5Var)) {
                        r15.setContentInvalid(true);
                        objG20 = du3Var3.g(tm5Var);
                        if (objG20 == null) {
                            r1 = objG20;
                            r1 = r46;
                        }
                        r1 = objG20;
                        r15.setError((CharSequence) r1);
                    }
                    nm5Var2 = nm5Var;
                    Resources resources6 = resources2;
                    strK = rl3.K(nm5Var2, resources6);
                    if (Build.VERSION.SDK_INT >= 30) {
                        f3.e(r8, strK);
                    } else {
                        r8.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strK);
                    }
                    r15.setCheckable(rl3.J(nm5Var2));
                    objG2 = du3Var3.g(rm5.L);
                    r3 = objG2;
                    if (objG2 == null) {
                        r3 = r46;
                    }
                    ke6Var = (ke6) r3;
                    if (ke6Var != null) {
                        if (ke6Var == ke6.k) {
                            r8.setChecked(true);
                        } else if (ke6Var == ke6.l) {
                            r8.setChecked(false);
                        }
                    }
                    objG3 = du3Var3.g(rm5.K);
                    r4 = objG3;
                    if (objG3 == null) {
                        r4 = r46;
                    }
                    bool = (Boolean) r4;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (l75Var == null) {
                            i7 = 4;
                        } else {
                            i7 = 4;
                            if (l75Var.a == 4) {
                                r15.setSelected(zBooleanValue2);
                            }
                        }
                        r8.setChecked(zBooleanValue2);
                    } else {
                        i7 = 4;
                    }
                    hm5Var3 = hm5Var2;
                    if (hm5Var3.m) {
                        objG4 = du3Var3.g(rm5.a);
                        r5 = objG4;
                        if (objG4 == null) {
                            r5 = r46;
                        }
                        list = (List) r5;
                        if (list != null) {
                            r9 = (String) is0.F0(list);
                        } else {
                            r9 = r46;
                        }
                        r15.setContentDescription(r9);
                    } else {
                        objG4 = du3Var3.g(rm5.a);
                        r5 = objG4;
                        if (objG4 == null) {
                            r5 = r46;
                        }
                        list = (List) r5;
                        if (list != null) {
                            r9 = (String) is0.F0(list);
                        } else {
                            r9 = r46;
                        }
                        r15.setContentDescription(r9);
                    }
                    objG5 = du3Var3.g(rm5.A);
                    r10 = objG5;
                    if (objG5 == null) {
                        r10 = r46;
                    }
                    str = (String) r10;
                    if (str != null) {
                        nm5VarL3 = nm5Var2;
                        while (true) {
                            if (nm5VarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            hm5Var4 = nm5VarL3.d;
                            tm5Var5 = qp2.d;
                            if (hm5Var4.k.c(tm5Var5)) {
                                zBooleanValue = ((Boolean) hm5Var4.b(tm5Var5)).booleanValue();
                                break;
                            }
                            nm5VarL3 = nm5VarL3.l();
                        }
                        if (zBooleanValue) {
                            r15.setViewIdResourceName(str);
                        }
                    }
                    objG6 = du3Var3.g(rm5.h);
                    r11 = objG6;
                    if (objG6 == null) {
                        r11 = r46;
                    }
                    if (((nm6) r11) != null) {
                        z2 = true;
                        r8.setHeading(true);
                    } else {
                        z2 = true;
                    }
                    objG7 = du3Var3.g(rm5.i);
                    r12 = objG7;
                    if (objG7 == null) {
                        r12 = r46;
                    }
                    if (((nm6) r12) != null) {
                        r15.setTextEntryKey(z2);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD3 = ct3Var2.d(nm5Var2.f);
                        if (iD3 != -1) {
                            r15.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    r15.setPassword(du3Var3.c(rm5.N));
                    objG8 = du3Var3.g(rm5.Q);
                    r13 = objG8;
                    if (objG8 == null) {
                        r13 = r46;
                    }
                    bool2 = Boolean.TRUE;
                    r15.setEditable(qp2.o(r13, bool2));
                    objG9 = du3Var3.g(rm5.R);
                    r14 = objG9;
                    if (objG9 == null) {
                        r14 = r46;
                    }
                    num = (Integer) r14;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    r15.setMaxTextLength(iIntValue2);
                    r15.setEnabled(rl3.D(nm5Var2));
                    tm5Var2 = rm5.l;
                    r15.setFocusable(du3Var3.c(tm5Var2));
                    if (r15.isFocusable()) {
                        r15.setFocused(((Boolean) hm5Var3.b(tm5Var2)).booleanValue());
                        if (r15.isFocused()) {
                            r8.addAction(2);
                            zd zdVar7 = zdVar;
                            zdVar7.v = i8;
                            zdVar2 = zdVar7;
                        } else {
                            r16 = zdVar;
                            z3 = true;
                            r8.addAction(1);
                        }
                        r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                        if (nm5Var2.n()) {
                            nm5VarL2 = nm5Var2.l();
                            nm5VarL2.getClass();
                        } else {
                            nm5VarL2 = nm5Var2;
                        }
                        if (nm5VarL2.m().h()) {
                            r17 = 0;
                            r8.setVisibleToUser(false);
                        } else {
                            r17 = 0;
                        }
                        objG10 = du3Var3.g(rm5.k);
                        r18 = objG10;
                        if (objG10 == null) {
                            r18 = r46;
                        }
                        ig3Var = (ig3) r18;
                        if (ig3Var != null) {
                            iC = ig3Var.c();
                            if (ig3.b(iC, r17)) {
                                i15 = 1;
                            } else {
                                i15 = 2;
                            }
                            r15.setLiveRegion(i15);
                        }
                        r8.setClickable(r17);
                        objG11 = du3Var3.g(gm5.b);
                        r19 = objG11;
                        if (objG11 == null) {
                            r19 = r46;
                        }
                        q2Var = (q2) r19;
                        if (q2Var == null) {
                            l3Var2 = l3Var;
                        } else {
                            objG19 = du3Var3.g(rm5.K);
                            if (objG19 == null) {
                                r110 = objG19;
                                r110 = r46;
                            }
                            r110 = objG19;
                            boolean zO6 = qp2.o(r110, bool2);
                            if (l75Var == null) {
                            }
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            r8.setClickable(z5);
                            if (rl3.D(nm5Var2)) {
                                l3Var2 = l3Var;
                            } else {
                                l3Var2 = l3Var;
                            }
                        }
                        r8.setLongClickable(false);
                        q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                        if (q2Var2 != null) {
                            r8.setLongClickable(true);
                            if (rl3.D(nm5Var2)) {
                                l3Var2.a(new e3(32, q2Var2.a));
                            }
                        }
                        q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                        if (q2Var3 != null) {
                            l3Var2.a(new e3(16384, q2Var3.a));
                        }
                        if (rl3.D(nm5Var2)) {
                            q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                            if (q2Var9 != null) {
                                l3Var2.a(new e3(2097152, q2Var9.a));
                            }
                            q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                            if (q2Var10 != null) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                            }
                            q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                            if (q2Var11 != null) {
                                l3Var2.a(new e3(65536, q2Var11.a));
                            }
                            q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                            if (q2Var12 != null) {
                                primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    l3Var2.a(new e3(32768, q2Var12.a));
                                }
                            }
                        }
                        strO = zd.o(nm5Var2);
                        if (strO != null) {
                            r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                            q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                            if (q2Var8 != null) {
                                r26 = q2Var8.a;
                            } else {
                                r26 = r46;
                            }
                            l3Var2.a(new e3(131072, r26));
                            r8.addAction(256);
                            r8.addAction(512);
                            r8.setMovementGranularities(11);
                            list3 = (List) qu2.v(hm5Var3, rm5.a);
                            if (list3 != null) {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = l3Var2.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (du3Var3.c(rm5.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (du3Var3.c(rm5.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r15.setAvailableExtraData(arrayList);
                        ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                        f = 0.0f;
                        if (ju4Var != null) {
                            f3 = ju4Var.a;
                            f4 = ju4Var.b.a;
                            tm5Var4 = gm5.i;
                            if (du3Var3.c(tm5Var4)) {
                                l3Var2.f("android.widget.SeekBar");
                            } else {
                                l3Var2.f("android.widget.ProgressBar");
                            }
                            if (ju4Var != ju4.c) {
                                r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                            }
                            if (du3Var3.c(tm5Var4)) {
                                if (f4 < 0.0f) {
                                    f5 = 0.0f;
                                } else {
                                    f5 = f4;
                                }
                                if (f3 < f5) {
                                    l3Var2.a(e3.e);
                                }
                                if (0.0f <= f4) {
                                    f4 = 0.0f;
                                }
                                if (f3 > f4) {
                                    l3Var2.a(e3.f);
                                }
                            }
                        }
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                        }
                        objG12 = nm5Var2.k().k.g(rm5.f);
                        r20 = objG12;
                        if (objG12 == null) {
                            r20 = r46;
                        }
                        fs0Var = (fs0) r20;
                        if (fs0Var != null) {
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                            f2 = 0.0f;
                        } else {
                            arrayList2 = new ArrayList();
                            objG13 = nm5Var2.k().k.g(rm5.e);
                            if (objG13 == null) {
                                r21 = objG13;
                                r21 = r46;
                            }
                            if (r21 != 0) {
                                listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                i9 = 0;
                                while (i9 < size4) {
                                    nm5Var3 = (nm5) listI2.get(i9);
                                    float f8 = f;
                                    if (nm5Var3.k().k.c(rm5.K)) {
                                        arrayList2.add(nm5Var3);
                                    }
                                    i9++;
                                    f = f8;
                                }
                            }
                            f2 = f;
                            if (!arrayList2.isEmpty()) {
                                zN = b91.n(arrayList2);
                                if (zN) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zN) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        b91.N(l3Var2, nm5Var2);
                        vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                        q2 q2Var15 = (q2) qu2.v(hm5Var3, gm5.d);
                        if (vd5Var != null) {
                            objG16 = nm5Var2.k().k.g(rm5.f);
                            if (objG16 == null) {
                                r24 = objG16;
                                r24 = r46;
                            }
                            if (r24 == 0) {
                                objG17 = nm5Var2.k().k.g(rm5.e);
                                r25 = objG17;
                                if (objG17 == null) {
                                    r25 = r46;
                                }
                                if (r25 == 0) {
                                    l3Var2.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                zU = zd.u(vd5Var);
                                p53Var = p53.l;
                                if (zU) {
                                    l3Var2.a(e3.e);
                                    if (i63Var.J == p53Var) {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.h;
                                    } else {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.j;
                                    }
                                    l3Var2.a(e3Var2);
                                } else {
                                    i63Var = i63Var2;
                                }
                                if (zd.t(vd5Var)) {
                                    l3Var2.a(e3.f);
                                    if (i63Var.J == p53Var) {
                                        e3Var = e3.j;
                                    } else {
                                        e3Var = e3.h;
                                    }
                                    l3Var2.a(e3Var);
                                }
                            }
                        }
                        vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                        if (vd5Var2 != null) {
                            objG14 = nm5Var2.k().k.g(rm5.f);
                            if (objG14 == null) {
                                r22 = objG14;
                                r22 = r46;
                            }
                            if (r22 == 0) {
                                objG15 = nm5Var2.k().k.g(rm5.e);
                                r23 = objG15;
                                if (objG15 == null) {
                                    r23 = r46;
                                }
                                if (r23 == 0) {
                                    l3Var2.f("android.widget.ScrollView");
                                }
                            }
                            if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                if (zd.u(vd5Var2)) {
                                    l3Var2.a(e3.e);
                                    l3Var2.a(e3.i);
                                }
                                if (zd.t(vd5Var2)) {
                                    l3Var2.a(e3.f);
                                    l3Var2.a(e3.g);
                                }
                            }
                        }
                        qp2.m(l3Var2, nm5Var2);
                        r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                        if (rl3.D(nm5Var2)) {
                            q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                            if (q2Var4 != null) {
                                l3Var2.a(new e3(262144, q2Var4.a));
                            }
                            q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                            if (q2Var5 != null) {
                                l3Var2.a(new e3(524288, q2Var5.a));
                            }
                            q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                            if (q2Var6 != null) {
                                l3Var2.a(new e3(1048576, q2Var6.a));
                            }
                            tm5Var3 = gm5.x;
                            if (du3Var3.c(tm5Var3)) {
                                list2 = (List) hm5Var3.b(tm5Var3);
                                size5 = list2.size();
                                dt3Var = zd.X;
                                i10 = dt3Var.b;
                                if (size5 < i10) {
                                    lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                    return r46;
                                }
                                ax5 ax5Var6 = new ax5(0);
                                pt3 pt3VarA3 = u14.a();
                                ax5Var3 = ax5Var2;
                                if (ax5Var3.k) {
                                    qp2.M(ax5Var3);
                                }
                                if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                    pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                    iArr = dt3Var.a;
                                    i11 = dt3Var.b;
                                    iArrCopyOf = new int[16];
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < i11) {
                                        int i318 = iArr[i12];
                                        int i44 = i11;
                                        i14 = i13 + 1;
                                        pt3 pt3Var5 = pt3Var;
                                        if (iArrCopyOf.length < i14) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i13] = i318;
                                        i12++;
                                        i13 = i14;
                                        i11 = i44;
                                        pt3Var = pt3Var5;
                                    }
                                    pt3Var2 = pt3Var;
                                    arrayList3 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        ps4.w(list2.get(0));
                                        pt3Var2.getClass();
                                        throw r46;
                                    }
                                    if (arrayList3.size() > 0) {
                                        ps4.w(arrayList3.get(0));
                                        if (i13 > 0) {
                                            int i45 = iArrCopyOf[0];
                                            throw r46;
                                        }
                                        yn7.g("Index must be between 0 and size");
                                        throw r46;
                                    }
                                } else if (list2.size() > 0) {
                                    ps4.w(list2.get(0));
                                    dt3Var.c(0);
                                    throw r46;
                                }
                                r16.B.d(i8, ax5Var6);
                                ax5Var3.d(i8, pt3VarA3);
                            }
                        }
                        r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources6));
                        iD = r16.L.d(i8);
                        if (iD != -1) {
                            dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                            if (dkVarI2 != null) {
                                r8.setTraversalBefore(dkVarI2);
                                sdVar = sdVar2;
                            } else {
                                sdVar = sdVar2;
                                r8.setTraversalBefore(sdVar, iD);
                            }
                            ?? r33 = r46;
                            r16.e(i8, l3Var2, r16.N, r33);
                            r2 = r33;
                        } else {
                            r2 = r46;
                            sdVar = sdVar2;
                        }
                        iD2 = r16.M.d(i8);
                        if (iD2 != -1) {
                            r8.setTraversalAfter(dkVarI);
                            r16.e(i8, l3Var2, r16.O, r2);
                        }
                        str2 = (String) qu2.v(hm5Var3, qp2.e);
                        if (str2 != null) {
                            l3Var2.f(str2);
                        }
                        l3Var3 = l3Var2;
                        r30 = r16;
                    } else {
                        zdVar2 = zdVar;
                    }
                    z3 = true;
                    r16 = zdVar2;
                    r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                    if (nm5Var2.n()) {
                        nm5VarL2 = nm5Var2.l();
                        nm5VarL2.getClass();
                    } else {
                        nm5VarL2 = nm5Var2;
                    }
                    if (nm5VarL2.m().h()) {
                        r17 = 0;
                        r8.setVisibleToUser(false);
                    } else {
                        r17 = 0;
                    }
                    objG10 = du3Var3.g(rm5.k);
                    r18 = objG10;
                    if (objG10 == null) {
                        r18 = r46;
                    }
                    ig3Var = (ig3) r18;
                    if (ig3Var != null) {
                        iC = ig3Var.c();
                        if (ig3.b(iC, r17)) {
                            i15 = 1;
                        } else {
                            i15 = 2;
                        }
                        r15.setLiveRegion(i15);
                    }
                    r8.setClickable(r17);
                    objG11 = du3Var3.g(gm5.b);
                    r19 = objG11;
                    if (objG11 == null) {
                        r19 = r46;
                    }
                    q2Var = (q2) r19;
                    if (q2Var == null) {
                        l3Var2 = l3Var;
                    } else {
                        objG19 = du3Var3.g(rm5.K);
                        if (objG19 == null) {
                            r110 = objG19;
                            r110 = r46;
                        }
                        r110 = objG19;
                        boolean zO7 = qp2.o(r110, bool2);
                        if (l75Var == null) {
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        r8.setClickable(z5);
                        if (rl3.D(nm5Var2)) {
                            l3Var2 = l3Var;
                        } else {
                            l3Var2 = l3Var;
                        }
                    }
                    r8.setLongClickable(false);
                    q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                    if (q2Var2 != null) {
                        r8.setLongClickable(true);
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(32, q2Var2.a));
                        }
                    }
                    q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                    if (q2Var3 != null) {
                        l3Var2.a(new e3(16384, q2Var3.a));
                    }
                    if (rl3.D(nm5Var2)) {
                        q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                        if (q2Var9 != null) {
                            l3Var2.a(new e3(2097152, q2Var9.a));
                        }
                        q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                        if (q2Var10 != null) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                        }
                        q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                        if (q2Var11 != null) {
                            l3Var2.a(new e3(65536, q2Var11.a));
                        }
                        q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                        if (q2Var12 != null) {
                            primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                l3Var2.a(new e3(32768, q2Var12.a));
                            }
                        }
                    }
                    strO = zd.o(nm5Var2);
                    if (strO != null) {
                        r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                        q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                        if (q2Var8 != null) {
                            r26 = q2Var8.a;
                        } else {
                            r26 = r46;
                        }
                        l3Var2.a(new e3(131072, r26));
                        r8.addAction(256);
                        r8.addAction(512);
                        r8.setMovementGranularities(11);
                        list3 = (List) qu2.v(hm5Var3, rm5.a);
                        if (list3 != null) {
                            U = i63Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = r46;
                                    break;
                                }
                                hm5VarW2 = U.w();
                                if (hm5VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                            } else {
                                hm5VarW = U.w();
                                if (hm5VarW != null) {
                                    objG18 = hm5VarW.k.g(rm5.l);
                                    if (objG18 == null) {
                                        r27 = objG18;
                                        r27 = r46;
                                    }
                                    r27 = objG18;
                                    zO = qp2.o(r27, Boolean.TRUE);
                                } else {
                                    zO = false;
                                }
                                if (zO) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            U = i63Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = r46;
                                    break;
                                }
                                hm5VarW2 = U.w();
                                if (hm5VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                            } else {
                                hm5VarW = U.w();
                                if (hm5VarW != null) {
                                    objG18 = hm5VarW.k.g(rm5.l);
                                    if (objG18 == null) {
                                        r27 = objG18;
                                        r27 = r46;
                                    }
                                    r27 = objG18;
                                    zO = qp2.o(r27, Boolean.TRUE);
                                } else {
                                    zO = false;
                                }
                                if (zO) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = l3Var2.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (du3Var3.c(rm5.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (du3Var3.c(rm5.S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    r15.setAvailableExtraData(arrayList);
                    ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                    f = 0.0f;
                    if (ju4Var != null) {
                        f3 = ju4Var.a;
                        f4 = ju4Var.b.a;
                        tm5Var4 = gm5.i;
                        if (du3Var3.c(tm5Var4)) {
                            l3Var2.f("android.widget.SeekBar");
                        } else {
                            l3Var2.f("android.widget.ProgressBar");
                        }
                        if (ju4Var != ju4.c) {
                            r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                        }
                        if (du3Var3.c(tm5Var4)) {
                            if (f4 < 0.0f) {
                                f5 = 0.0f;
                            } else {
                                f5 = f4;
                            }
                            if (f3 < f5) {
                                l3Var2.a(e3.e);
                            }
                            if (0.0f <= f4) {
                                f4 = 0.0f;
                            }
                            if (f3 > f4) {
                                l3Var2.a(e3.f);
                            }
                        }
                    }
                    if (rl3.D(nm5Var2)) {
                        l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                    }
                    objG12 = nm5Var2.k().k.g(rm5.f);
                    r20 = objG12;
                    if (objG12 == null) {
                        r20 = r46;
                    }
                    fs0Var = (fs0) r20;
                    if (fs0Var != null) {
                        r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                        f2 = 0.0f;
                    } else {
                        arrayList2 = new ArrayList();
                        objG13 = nm5Var2.k().k.g(rm5.e);
                        if (objG13 == null) {
                            r21 = objG13;
                            r21 = r46;
                        }
                        if (r21 != 0) {
                            listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                            size4 = listI2.size();
                            i9 = 0;
                            while (i9 < size4) {
                                nm5Var3 = (nm5) listI2.get(i9);
                                float f9 = f;
                                if (nm5Var3.k().k.c(rm5.K)) {
                                    arrayList2.add(nm5Var3);
                                }
                                i9++;
                                f = f9;
                            }
                        }
                        f2 = f;
                        if (!arrayList2.isEmpty()) {
                            zN = b91.n(arrayList2);
                            if (zN) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zN) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    b91.N(l3Var2, nm5Var2);
                    vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                    q2 q2Var16 = (q2) qu2.v(hm5Var3, gm5.d);
                    if (vd5Var != null) {
                        objG16 = nm5Var2.k().k.g(rm5.f);
                        if (objG16 == null) {
                            r24 = objG16;
                            r24 = r46;
                        }
                        if (r24 == 0) {
                            objG17 = nm5Var2.k().k.g(rm5.e);
                            r25 = objG17;
                            if (objG17 == null) {
                                r25 = r46;
                            }
                            if (r25 == 0) {
                                l3Var2.f("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) vd5Var.b.a()).floatValue() > f2) {
                            r8.setScrollable(true);
                        }
                        if (rl3.D(nm5Var2)) {
                            zU = zd.u(vd5Var);
                            p53Var = p53.l;
                            if (zU) {
                                l3Var2.a(e3.e);
                                if (i63Var.J == p53Var) {
                                    i63Var = i63Var2;
                                    e3Var2 = e3.h;
                                } else {
                                    i63Var = i63Var2;
                                    e3Var2 = e3.j;
                                }
                                l3Var2.a(e3Var2);
                            } else {
                                i63Var = i63Var2;
                            }
                            if (zd.t(vd5Var)) {
                                l3Var2.a(e3.f);
                                if (i63Var.J == p53Var) {
                                    e3Var = e3.j;
                                } else {
                                    e3Var = e3.h;
                                }
                                l3Var2.a(e3Var);
                            }
                        }
                    }
                    vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                    if (vd5Var2 != null) {
                        objG14 = nm5Var2.k().k.g(rm5.f);
                        if (objG14 == null) {
                            r22 = objG14;
                            r22 = r46;
                        }
                        if (r22 == 0) {
                            objG15 = nm5Var2.k().k.g(rm5.e);
                            r23 = objG15;
                            if (objG15 == null) {
                                r23 = r46;
                            }
                            if (r23 == 0) {
                                l3Var2.f("android.widget.ScrollView");
                            }
                        }
                        if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                            r8.setScrollable(true);
                        }
                        if (rl3.D(nm5Var2)) {
                            if (zd.u(vd5Var2)) {
                                l3Var2.a(e3.e);
                                l3Var2.a(e3.i);
                            }
                            if (zd.t(vd5Var2)) {
                                l3Var2.a(e3.f);
                                l3Var2.a(e3.g);
                            }
                        }
                    }
                    qp2.m(l3Var2, nm5Var2);
                    r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                    if (rl3.D(nm5Var2)) {
                        q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                        if (q2Var4 != null) {
                            l3Var2.a(new e3(262144, q2Var4.a));
                        }
                        q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                        if (q2Var5 != null) {
                            l3Var2.a(new e3(524288, q2Var5.a));
                        }
                        q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                        if (q2Var6 != null) {
                            l3Var2.a(new e3(1048576, q2Var6.a));
                        }
                        tm5Var3 = gm5.x;
                        if (du3Var3.c(tm5Var3)) {
                            list2 = (List) hm5Var3.b(tm5Var3);
                            size5 = list2.size();
                            dt3Var = zd.X;
                            i10 = dt3Var.b;
                            if (size5 < i10) {
                                lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                return r46;
                            }
                            ax5 ax5Var7 = new ax5(0);
                            pt3 pt3VarA4 = u14.a();
                            ax5Var3 = ax5Var2;
                            if (ax5Var3.k) {
                                qp2.M(ax5Var3);
                            }
                            if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                iArr = dt3Var.a;
                                i11 = dt3Var.b;
                                iArrCopyOf = new int[16];
                                i12 = 0;
                                i13 = 0;
                                while (i12 < i11) {
                                    int i319 = iArr[i12];
                                    int i46 = i11;
                                    i14 = i13 + 1;
                                    pt3 pt3Var6 = pt3Var;
                                    if (iArrCopyOf.length < i14) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                    }
                                    iArrCopyOf[i13] = i319;
                                    i12++;
                                    i13 = i14;
                                    i11 = i46;
                                    pt3Var = pt3Var6;
                                }
                                pt3Var2 = pt3Var;
                                arrayList3 = new ArrayList();
                                if (list2.size() <= 0) {
                                    ps4.w(list2.get(0));
                                    pt3Var2.getClass();
                                    throw r46;
                                }
                                if (arrayList3.size() > 0) {
                                    ps4.w(arrayList3.get(0));
                                    if (i13 > 0) {
                                        int i47 = iArrCopyOf[0];
                                        throw r46;
                                    }
                                    yn7.g("Index must be between 0 and size");
                                    throw r46;
                                }
                            } else if (list2.size() > 0) {
                                ps4.w(list2.get(0));
                                dt3Var.c(0);
                                throw r46;
                            }
                            r16.B.d(i8, ax5Var7);
                            ax5Var3.d(i8, pt3VarA4);
                        }
                    }
                    r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources6));
                    iD = r16.L.d(i8);
                    if (iD != -1) {
                        dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                        if (dkVarI2 != null) {
                            r8.setTraversalBefore(dkVarI2);
                            sdVar = sdVar2;
                        } else {
                            sdVar = sdVar2;
                            r8.setTraversalBefore(sdVar, iD);
                        }
                        ?? r34 = r46;
                        r16.e(i8, l3Var2, r16.N, r34);
                        r2 = r34;
                    } else {
                        r2 = r46;
                        sdVar = sdVar2;
                    }
                    iD2 = r16.M.d(i8);
                    if (iD2 != -1) {
                        r8.setTraversalAfter(dkVarI);
                        r16.e(i8, l3Var2, r16.O, r2);
                    }
                    str2 = (String) qu2.v(hm5Var3, qp2.e);
                    if (str2 != null) {
                        l3Var2.f(str2);
                    }
                    l3Var3 = l3Var2;
                    r30 = r16;
                } else if (Build.VERSION.SDK_INT >= 34 ? a3.e(accessibilityManager2) : true) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    l3Var = new l3(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        a3.f(Obtain, zO3);
                    } else {
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            r46 = 0;
                            int i320 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zO3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i320 | i3);
                        }
                        if (i == -1) {
                            parentForAccessibility = sdVar2.getParentForAccessibility();
                            if (parentForAccessibility instanceof View) {
                                r29 = (View) parentForAccessibility;
                            } else {
                                r29 = r46;
                            }
                            l3Var.b = -1;
                            Obtain.setParent(r29);
                        } else {
                            nm5VarL = nm5Var6.l();
                            if (nm5VarL != null) {
                                numValueOf = Integer.valueOf(nm5VarL.f);
                            } else {
                                r7 = r46;
                            }
                            if (r7 != 0) {
                                r7 = numValueOf;
                                rl2.c("semanticsNode " + i + " has null parent");
                                lw.m();
                                return null;
                            }
                            iIntValue = r7.intValue();
                            if (iIntValue == sdVar2.getSemanticsOwner().a().f) {
                                r7 = numValueOf;
                                iIntValue = -1;
                            }
                            r7 = numValueOf;
                            l3Var.b = iIntValue;
                            Obtain.setParent(sdVar2, iIntValue);
                        }
                        l3Var.c = i;
                        Obtain.setSource(sdVar2, i);
                        Obtain.setBoundsInScreen(zdVar3.f(pm5Var2));
                        ct3Var = zdVar3.T;
                        ax5Var = zdVar3.C;
                        resources = sdVar2.getContext().getResources();
                        l3Var.f("android.view.View");
                        hm5Var = nm5Var6.d;
                        du3Var = hm5Var.k;
                        if (du3Var.c(rm5.G)) {
                            l3Var.f("android.widget.EditText");
                        }
                        if (du3Var.c(rm5.C)) {
                            l3Var.f("android.widget.TextView");
                        }
                        objG = du3Var.g(rm5.z);
                        r6 = objG;
                        if (objG == null) {
                            r6 = r46;
                        }
                        l75Var = (l75) r6;
                        if (l75Var != null) {
                            b = l75Var.a;
                            if (nm5Var6.n()) {
                                accessibilityManager = accessibilityManager2;
                                b2 = 4;
                                ax5Var2 = ax5Var;
                            } else {
                                accessibilityManager = accessibilityManager2;
                                b2 = 4;
                                ax5Var2 = ax5Var;
                                if (nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0).isEmpty()) {
                                }
                            }
                            if (b == b2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                            } else if (b == 2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                            } else {
                                strJ = ip2.J(b);
                                if (b == 5) {
                                    l3Var.f(strJ);
                                } else {
                                    l3Var.f(strJ);
                                }
                            }
                        } else {
                            accessibilityManager = accessibilityManager2;
                            ax5Var2 = ax5Var;
                        }
                        Obtain.setPackageName(sdVar2.getContext().getPackageName());
                        Obtain.setImportantForAccessibility(b91.G(nm5Var6));
                        if (i2 >= 34) {
                            zE = a3.e(accessibilityManager);
                        } else {
                            zE = true;
                        }
                        listI = nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0);
                        size = listI.size();
                        z = zE;
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size) {
                            int i3110 = size;
                            nm5Var4 = (nm5) listI.get(i5);
                            List list7 = listI;
                            tn2VarN = zdVar3.n();
                            int i3111 = i5;
                            i30 = nm5Var4.f;
                            if (tn2VarN.a(i30)) {
                                dkVar = sdVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(nm5Var4.c);
                                if (i30 != -1) {
                                    if (dkVar != null) {
                                        Obtain.addChild(dkVar);
                                    } else {
                                        pm5Var = (pm5) zdVar3.n().b(i30);
                                        if (pm5Var != null) {
                                            zO2 = false;
                                        } else {
                                            zO2 = false;
                                        }
                                        if (z) {
                                            Obtain.addChild(sdVar2, i30);
                                        } else {
                                            Obtain.addChild(sdVar2, i30);
                                        }
                                    }
                                    ct3Var.f(i30, i4);
                                    i4++;
                                }
                            }
                            i5 = i3111 + 1;
                            listI = list7;
                            size = i3110;
                        }
                        i6 = zdVar3.u;
                        r8 = l3Var.a;
                        if (i == i6) {
                            r8.setAccessibilityFocused(true);
                            l3Var.a(e3.d);
                        } else {
                            r8.setAccessibilityFocused(false);
                            l3Var.a(e3.c);
                        }
                        anVarL = rl3.L(nm5Var6);
                        if (anVarL != null) {
                            sdVar2.getFontFamilyResolver();
                            density = sdVar2.getDensity();
                            krVar = zdVar3.P;
                            String str5 = anVarL.l;
                            list4 = anVarL.k;
                            spannableString = new SpannableString(str5);
                            arrayList4 = anVarL.m;
                            if (arrayList4 != null) {
                                size12 = arrayList4.size();
                                i24 = 0;
                                while (i24 < size12) {
                                    ArrayList arrayList10 = arrayList4;
                                    zm zmVar12 = (zm) arrayList4.get(i24);
                                    int i3112 = size12;
                                    ww5 ww5Var3 = (ww5) zmVar12.a;
                                    int i3113 = i24;
                                    i25 = zmVar12.b;
                                    i26 = zmVar12.c;
                                    zd zdVar8 = zdVar3;
                                    jA = ww5Var3.a.a();
                                    ct3 ct3Var5 = ct3Var;
                                    nm5 nm5Var9 = nm5Var6;
                                    long j4 = ww5Var3.b;
                                    k52Var = ww5Var3.c;
                                    i52Var = ww5Var3.d;
                                    eb6Var = ww5Var3.j;
                                    hm5 hm5Var7 = hm5Var;
                                    qh3Var = ww5Var3.k;
                                    Resources resources7 = resources;
                                    j = ww5Var3.l;
                                    d76Var = ww5Var3.m;
                                    ct0Var = ww5Var3.a;
                                    du3 du3Var6 = du3Var;
                                    ?? r113 = Obtain;
                                    jA2 = ct0Var.a();
                                    int i3114 = ps0.h;
                                    if (!pl6.a(jA, jA2)) {
                                        if (jA != 16) {
                                            Obtain = Obtain;
                                            ct0Var = new ct0(jA);
                                        } else {
                                            Obtain = Obtain;
                                            ct0Var = cb6.a;
                                        }
                                    }
                                    Obtain = Obtain;
                                    hq2.H(spannableString, ct0Var.a(), i25, i26);
                                    spannableString3 = spannableString;
                                    hq2.I(spannableString3, j4, density, i25, i26);
                                    if (k52Var == null) {
                                        if (k52Var == null) {
                                            k52Var2 = k52.m;
                                        } else {
                                            k52Var2 = k52Var;
                                        }
                                        if (i52Var != null) {
                                            i27 = i52Var.a;
                                        } else {
                                            i27 = 0;
                                        }
                                        StyleSpan styleSpan4 = new StyleSpan(v68.b(k52Var2, i27));
                                        i28 = 33;
                                        spannableString3.setSpan(styleSpan4, i25, i26, 33);
                                    } else {
                                        if (k52Var == null) {
                                            k52Var2 = k52.m;
                                        } else {
                                            k52Var2 = k52Var;
                                        }
                                        if (i52Var != null) {
                                            i27 = i52Var.a;
                                        } else {
                                            i27 = 0;
                                        }
                                        StyleSpan styleSpan5 = new StyleSpan(v68.b(k52Var2, i27));
                                        i28 = 33;
                                        spannableString3.setSpan(styleSpan5, i25, i26, 33);
                                    }
                                    if (d76Var != null) {
                                        i29 = d76Var.a;
                                        if ((i29 | 1) == i29) {
                                            spannableString3.setSpan(new UnderlineSpan(), i25, i26, i28);
                                        }
                                        if ((i29 | 2) == i29) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i25, i26, i28);
                                        }
                                    }
                                    if (eb6Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(eb6Var.a), i25, i26, i28);
                                    }
                                    if (qh3Var != null) {
                                        spannableString3.setSpan(zp8.a(qh3Var), i25, i26, i28);
                                    }
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(rl3.X(j)), i25, i26, i28);
                                    }
                                    i24 = i3113 + 1;
                                    spannableString = spannableString3;
                                    Obtain = r113;
                                    arrayList4 = arrayList10;
                                    size12 = i3112;
                                    zdVar3 = zdVar8;
                                    nm5Var6 = nm5Var9;
                                    ct3Var = ct3Var5;
                                    hm5Var = hm5Var7;
                                    resources = resources7;
                                    du3Var = du3Var6;
                                }
                                Obtain = Obtain;
                            }
                            zdVar = zdVar3;
                            ct3Var2 = ct3Var;
                            nm5Var = nm5Var6;
                            du3Var2 = du3Var;
                            spannableString2 = spannableString;
                            hm5Var2 = hm5Var;
                            resources2 = resources;
                            r15 = Obtain;
                            int length7 = str5.length();
                            arrayList5 = lq1.k;
                            if (list4 != null) {
                                arrayList6 = new ArrayList(list4.size());
                                size11 = list4.size();
                                for (i23 = 0; i23 < size11; i23++) {
                                    Object obj8 = list4.get(i23);
                                    zmVar5 = (zm) obj8;
                                    if (!(zmVar5.a instanceof xq6)) {
                                    }
                                }
                            } else {
                                arrayList6 = arrayList5;
                            }
                            size6 = arrayList6.size();
                            for (i16 = 0; i16 < size6; i16++) {
                                zm zmVar13 = (zm) arrayList6.get(i16);
                                spannableString2.setSpan(a98.b((xq6) zmVar13.a), zmVar13.b, zmVar13.c, 33);
                            }
                            int length8 = str5.length();
                            if (list4 != null) {
                                arrayList7 = new ArrayList(list4.size());
                                size10 = list4.size();
                                for (i22 = 0; i22 < size10; i22++) {
                                    Object obj9 = list4.get(i22);
                                    zmVar4 = (zm) obj9;
                                    if (!(zmVar4.a instanceof xn6)) {
                                    }
                                }
                            } else {
                                arrayList7 = arrayList5;
                            }
                            size7 = arrayList7.size();
                            for (i17 = 0; i17 < size7; i17++) {
                                zm zmVar14 = (zm) arrayList7.get(i17);
                                xn6Var = (xn6) zmVar14.a;
                                int i3115 = zmVar14.b;
                                int i3116 = zmVar14.c;
                                weakHashMap3 = (WeakHashMap) krVar.l;
                                uRLSpan2 = weakHashMap3.get(xn6Var);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(xn6Var.a());
                                    weakHashMap3.put(xn6Var, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i3115, i3116, 33);
                            }
                            int length9 = str5.length();
                            if (list4 != null) {
                                arrayList5 = new ArrayList(list4.size());
                                size9 = list4.size();
                                for (i21 = 0; i21 < size9; i21++) {
                                    Object obj10 = list4.get(i21);
                                    zmVar3 = (zm) obj10;
                                    if (!(zmVar3.a instanceof ve3)) {
                                    }
                                }
                            }
                            size8 = arrayList5.size();
                            for (i18 = 0; i18 < size8; i18++) {
                                zmVar = (zm) arrayList5.get(i18);
                                i19 = zmVar.b;
                                obj = zmVar.a;
                                i20 = zmVar.c;
                                if (i19 != i20) {
                                    ve3Var = (ve3) obj;
                                    if (ve3Var instanceof ue3) {
                                        obj.getClass();
                                        ue3Var = (ue3) obj;
                                        zmVar2 = new zm(i19, i20, ue3Var);
                                        weakHashMap2 = (WeakHashMap) krVar.m;
                                        uRLSpan = weakHashMap2.get(zmVar2);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(ue3Var.b());
                                            weakHashMap2.put(zmVar2, uRLSpan);
                                        }
                                        spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                    } else {
                                        weakHashMap = (WeakHashMap) krVar.n;
                                        fw0Var = weakHashMap.get(zmVar);
                                        if (fw0Var == null) {
                                            fw0Var = new fw0(ve3Var);
                                            weakHashMap.put(zmVar, fw0Var);
                                        }
                                        spannableString2.setSpan((ClickableSpan) fw0Var, i19, i20, 33);
                                    }
                                }
                            }
                            r0 = (SpannableString) zd.K(spannableString2);
                        } else {
                            zdVar = zdVar3;
                            ct3Var2 = ct3Var;
                            nm5Var = nm5Var6;
                            du3Var2 = du3Var;
                            l3Var = l3Var;
                            hm5Var2 = hm5Var;
                            resources2 = resources;
                            r15 = Obtain;
                            r0 = r46;
                        }
                        r8.setText(r0);
                        tm5Var = rm5.O;
                        du3Var3 = du3Var2;
                        if (du3Var3.c(tm5Var)) {
                            r15.setContentInvalid(true);
                            objG20 = du3Var3.g(tm5Var);
                            if (objG20 == null) {
                                r1 = objG20;
                                r1 = r46;
                            }
                            r1 = objG20;
                            r15.setError((CharSequence) r1);
                        }
                        nm5Var2 = nm5Var;
                        Resources resources8 = resources2;
                        strK = rl3.K(nm5Var2, resources8);
                        if (Build.VERSION.SDK_INT >= 30) {
                            f3.e(r8, strK);
                        } else {
                            r8.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strK);
                        }
                        r15.setCheckable(rl3.J(nm5Var2));
                        objG2 = du3Var3.g(rm5.L);
                        r3 = objG2;
                        if (objG2 == null) {
                            r3 = r46;
                        }
                        ke6Var = (ke6) r3;
                        if (ke6Var != null) {
                            if (ke6Var == ke6.k) {
                                r8.setChecked(true);
                            } else if (ke6Var == ke6.l) {
                                r8.setChecked(false);
                            }
                        }
                        objG3 = du3Var3.g(rm5.K);
                        r4 = objG3;
                        if (objG3 == null) {
                            r4 = r46;
                        }
                        bool = (Boolean) r4;
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                            if (l75Var == null) {
                                i7 = 4;
                            } else {
                                i7 = 4;
                                if (l75Var.a == 4) {
                                    r15.setSelected(zBooleanValue2);
                                }
                            }
                            r8.setChecked(zBooleanValue2);
                        } else {
                            i7 = 4;
                        }
                        hm5Var3 = hm5Var2;
                        if (hm5Var3.m) {
                            objG4 = du3Var3.g(rm5.a);
                            r5 = objG4;
                            if (objG4 == null) {
                                r5 = r46;
                            }
                            list = (List) r5;
                            if (list != null) {
                                r9 = (String) is0.F0(list);
                            } else {
                                r9 = r46;
                            }
                            r15.setContentDescription(r9);
                        } else {
                            objG4 = du3Var3.g(rm5.a);
                            r5 = objG4;
                            if (objG4 == null) {
                                r5 = r46;
                            }
                            list = (List) r5;
                            if (list != null) {
                                r9 = (String) is0.F0(list);
                            } else {
                                r9 = r46;
                            }
                            r15.setContentDescription(r9);
                        }
                        objG5 = du3Var3.g(rm5.A);
                        r10 = objG5;
                        if (objG5 == null) {
                            r10 = r46;
                        }
                        str = (String) r10;
                        if (str != null) {
                            nm5VarL3 = nm5Var2;
                            while (true) {
                                if (nm5VarL3 != null) {
                                    zBooleanValue = false;
                                    break;
                                }
                                hm5Var4 = nm5VarL3.d;
                                tm5Var5 = qp2.d;
                                if (hm5Var4.k.c(tm5Var5)) {
                                    zBooleanValue = ((Boolean) hm5Var4.b(tm5Var5)).booleanValue();
                                    break;
                                }
                                nm5VarL3 = nm5VarL3.l();
                            }
                            if (zBooleanValue) {
                                r15.setViewIdResourceName(str);
                            }
                        }
                        objG6 = du3Var3.g(rm5.h);
                        r11 = objG6;
                        if (objG6 == null) {
                            r11 = r46;
                        }
                        if (((nm6) r11) != null) {
                            z2 = true;
                            r8.setHeading(true);
                        } else {
                            z2 = true;
                        }
                        objG7 = du3Var3.g(rm5.i);
                        r12 = objG7;
                        if (objG7 == null) {
                            r12 = r46;
                        }
                        if (((nm6) r12) != null) {
                            r15.setTextEntryKey(z2);
                        }
                        i8 = i;
                        if (i8 != -1) {
                            iD3 = ct3Var2.d(nm5Var2.f);
                            if (iD3 != -1) {
                                r15.setDrawingOrder(iD3);
                            } else {
                                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                            }
                        }
                        r15.setPassword(du3Var3.c(rm5.N));
                        objG8 = du3Var3.g(rm5.Q);
                        r13 = objG8;
                        if (objG8 == null) {
                            r13 = r46;
                        }
                        bool2 = Boolean.TRUE;
                        r15.setEditable(qp2.o(r13, bool2));
                        objG9 = du3Var3.g(rm5.R);
                        r14 = objG9;
                        if (objG9 == null) {
                            r14 = r46;
                        }
                        num = (Integer) r14;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        r15.setMaxTextLength(iIntValue2);
                        r15.setEnabled(rl3.D(nm5Var2));
                        tm5Var2 = rm5.l;
                        r15.setFocusable(du3Var3.c(tm5Var2));
                        if (r15.isFocusable()) {
                            r15.setFocused(((Boolean) hm5Var3.b(tm5Var2)).booleanValue());
                            if (r15.isFocused()) {
                                r8.addAction(2);
                                zd zdVar9 = zdVar;
                                zdVar9.v = i8;
                                zdVar2 = zdVar9;
                            } else {
                                r16 = zdVar;
                                z3 = true;
                                r8.addAction(1);
                            }
                            r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                            if (nm5Var2.n()) {
                                nm5VarL2 = nm5Var2.l();
                                nm5VarL2.getClass();
                            } else {
                                nm5VarL2 = nm5Var2;
                            }
                            if (nm5VarL2.m().h()) {
                                r17 = 0;
                                r8.setVisibleToUser(false);
                            } else {
                                r17 = 0;
                            }
                            objG10 = du3Var3.g(rm5.k);
                            r18 = objG10;
                            if (objG10 == null) {
                                r18 = r46;
                            }
                            ig3Var = (ig3) r18;
                            if (ig3Var != null) {
                                iC = ig3Var.c();
                                if (ig3.b(iC, r17)) {
                                    i15 = 1;
                                } else {
                                    i15 = 2;
                                }
                                r15.setLiveRegion(i15);
                            }
                            r8.setClickable(r17);
                            objG11 = du3Var3.g(gm5.b);
                            r19 = objG11;
                            if (objG11 == null) {
                                r19 = r46;
                            }
                            q2Var = (q2) r19;
                            if (q2Var == null) {
                                l3Var2 = l3Var;
                            } else {
                                objG19 = du3Var3.g(rm5.K);
                                if (objG19 == null) {
                                    r110 = objG19;
                                    r110 = r46;
                                }
                                r110 = objG19;
                                boolean zO8 = qp2.o(r110, bool2);
                                if (l75Var == null) {
                                }
                                if (z4) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                r8.setClickable(z5);
                                if (rl3.D(nm5Var2)) {
                                    l3Var2 = l3Var;
                                } else {
                                    l3Var2 = l3Var;
                                }
                            }
                            r8.setLongClickable(false);
                            q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                            if (q2Var2 != null) {
                                r8.setLongClickable(true);
                                if (rl3.D(nm5Var2)) {
                                    l3Var2.a(new e3(32, q2Var2.a));
                                }
                            }
                            q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                            if (q2Var3 != null) {
                                l3Var2.a(new e3(16384, q2Var3.a));
                            }
                            if (rl3.D(nm5Var2)) {
                                q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                                if (q2Var9 != null) {
                                    l3Var2.a(new e3(2097152, q2Var9.a));
                                }
                                q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                                if (q2Var10 != null) {
                                    l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                                }
                                q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                                if (q2Var11 != null) {
                                    l3Var2.a(new e3(65536, q2Var11.a));
                                }
                                q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                                if (q2Var12 != null) {
                                    primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        l3Var2.a(new e3(32768, q2Var12.a));
                                    }
                                }
                            }
                            strO = zd.o(nm5Var2);
                            if (strO != null) {
                                r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                                q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                                if (q2Var8 != null) {
                                    r26 = q2Var8.a;
                                } else {
                                    r26 = r46;
                                }
                                l3Var2.a(new e3(131072, r26));
                                r8.addAction(256);
                                r8.addAction(512);
                                r8.setMovementGranularities(11);
                                list3 = (List) qu2.v(hm5Var3, rm5.a);
                                if (list3 != null) {
                                    U = i63Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = r46;
                                            break;
                                        }
                                        hm5VarW2 = U.w();
                                        if (hm5VarW2 == null) {
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    } else {
                                        hm5VarW = U.w();
                                        if (hm5VarW != null) {
                                            objG18 = hm5VarW.k.g(rm5.l);
                                            if (objG18 == null) {
                                                r27 = objG18;
                                                r27 = r46;
                                            }
                                            r27 = objG18;
                                            zO = qp2.o(r27, Boolean.TRUE);
                                        } else {
                                            zO = false;
                                        }
                                        if (zO) {
                                            r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                        }
                                    }
                                } else {
                                    U = i63Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = r46;
                                            break;
                                        }
                                        hm5VarW2 = U.w();
                                        if (hm5VarW2 == null) {
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    } else {
                                        hm5VarW = U.w();
                                        if (hm5VarW != null) {
                                            objG18 = hm5VarW.k.g(rm5.l);
                                            if (objG18 == null) {
                                                r27 = objG18;
                                                r27 = r46;
                                            }
                                            r27 = objG18;
                                            zO = qp2.o(r27, Boolean.TRUE);
                                        } else {
                                            zO = false;
                                        }
                                        if (zO) {
                                            r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            arrayList.add("androidx.compose.ui.semantics.id");
                            charSequenceE = l3Var2.e();
                            if (charSequenceE != null) {
                                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (du3Var3.c(rm5.A)) {
                                arrayList.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (du3Var3.c(rm5.S)) {
                                arrayList.add("androidx.compose.ui.semantics.shapeType");
                                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            r15.setAvailableExtraData(arrayList);
                            ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                            f = 0.0f;
                            if (ju4Var != null) {
                                f3 = ju4Var.a;
                                f4 = ju4Var.b.a;
                                tm5Var4 = gm5.i;
                                if (du3Var3.c(tm5Var4)) {
                                    l3Var2.f("android.widget.SeekBar");
                                } else {
                                    l3Var2.f("android.widget.ProgressBar");
                                }
                                if (ju4Var != ju4.c) {
                                    r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                                }
                                if (du3Var3.c(tm5Var4)) {
                                    if (f4 < 0.0f) {
                                        f5 = 0.0f;
                                    } else {
                                        f5 = f4;
                                    }
                                    if (f3 < f5) {
                                        l3Var2.a(e3.e);
                                    }
                                    if (0.0f <= f4) {
                                        f4 = 0.0f;
                                    }
                                    if (f3 > f4) {
                                        l3Var2.a(e3.f);
                                    }
                                }
                            }
                            if (rl3.D(nm5Var2)) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                            }
                            objG12 = nm5Var2.k().k.g(rm5.f);
                            r20 = objG12;
                            if (objG12 == null) {
                                r20 = r46;
                            }
                            fs0Var = (fs0) r20;
                            if (fs0Var != null) {
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                                f2 = 0.0f;
                            } else {
                                arrayList2 = new ArrayList();
                                objG13 = nm5Var2.k().k.g(rm5.e);
                                if (objG13 == null) {
                                    r21 = objG13;
                                    r21 = r46;
                                }
                                if (r21 != 0) {
                                    listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                    size4 = listI2.size();
                                    i9 = 0;
                                    while (i9 < size4) {
                                        nm5Var3 = (nm5) listI2.get(i9);
                                        float f10 = f;
                                        if (nm5Var3.k().k.c(rm5.K)) {
                                            arrayList2.add(nm5Var3);
                                        }
                                        i9++;
                                        f = f10;
                                    }
                                }
                                f2 = f;
                                if (!arrayList2.isEmpty()) {
                                    zN = b91.n(arrayList2);
                                    if (zN) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList2.size();
                                    }
                                    if (zN) {
                                        size3 = arrayList2.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                                }
                            }
                            b91.N(l3Var2, nm5Var2);
                            vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                            q2 q2Var17 = (q2) qu2.v(hm5Var3, gm5.d);
                            if (vd5Var != null) {
                                objG16 = nm5Var2.k().k.g(rm5.f);
                                if (objG16 == null) {
                                    r24 = objG16;
                                    r24 = r46;
                                }
                                if (r24 == 0) {
                                    objG17 = nm5Var2.k().k.g(rm5.e);
                                    r25 = objG17;
                                    if (objG17 == null) {
                                        r25 = r46;
                                    }
                                    if (r25 == 0) {
                                        l3Var2.f("android.widget.HorizontalScrollView");
                                    }
                                }
                                if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                    r8.setScrollable(true);
                                }
                                if (rl3.D(nm5Var2)) {
                                    zU = zd.u(vd5Var);
                                    p53Var = p53.l;
                                    if (zU) {
                                        l3Var2.a(e3.e);
                                        if (i63Var.J == p53Var) {
                                            i63Var = i63Var2;
                                            e3Var2 = e3.h;
                                        } else {
                                            i63Var = i63Var2;
                                            e3Var2 = e3.j;
                                        }
                                        l3Var2.a(e3Var2);
                                    } else {
                                        i63Var = i63Var2;
                                    }
                                    if (zd.t(vd5Var)) {
                                        l3Var2.a(e3.f);
                                        if (i63Var.J == p53Var) {
                                            e3Var = e3.j;
                                        } else {
                                            e3Var = e3.h;
                                        }
                                        l3Var2.a(e3Var);
                                    }
                                }
                            }
                            vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                            if (vd5Var2 != null) {
                                objG14 = nm5Var2.k().k.g(rm5.f);
                                if (objG14 == null) {
                                    r22 = objG14;
                                    r22 = r46;
                                }
                                if (r22 == 0) {
                                    objG15 = nm5Var2.k().k.g(rm5.e);
                                    r23 = objG15;
                                    if (objG15 == null) {
                                        r23 = r46;
                                    }
                                    if (r23 == 0) {
                                        l3Var2.f("android.widget.ScrollView");
                                    }
                                }
                                if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                    r8.setScrollable(true);
                                }
                                if (rl3.D(nm5Var2)) {
                                    if (zd.u(vd5Var2)) {
                                        l3Var2.a(e3.e);
                                        l3Var2.a(e3.i);
                                    }
                                    if (zd.t(vd5Var2)) {
                                        l3Var2.a(e3.f);
                                        l3Var2.a(e3.g);
                                    }
                                }
                            }
                            qp2.m(l3Var2, nm5Var2);
                            r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                            if (rl3.D(nm5Var2)) {
                                q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                                if (q2Var4 != null) {
                                    l3Var2.a(new e3(262144, q2Var4.a));
                                }
                                q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                                if (q2Var5 != null) {
                                    l3Var2.a(new e3(524288, q2Var5.a));
                                }
                                q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                                if (q2Var6 != null) {
                                    l3Var2.a(new e3(1048576, q2Var6.a));
                                }
                                tm5Var3 = gm5.x;
                                if (du3Var3.c(tm5Var3)) {
                                    list2 = (List) hm5Var3.b(tm5Var3);
                                    size5 = list2.size();
                                    dt3Var = zd.X;
                                    i10 = dt3Var.b;
                                    if (size5 < i10) {
                                        lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                        return r46;
                                    }
                                    ax5 ax5Var8 = new ax5(0);
                                    pt3 pt3VarA5 = u14.a();
                                    ax5Var3 = ax5Var2;
                                    if (ax5Var3.k) {
                                        qp2.M(ax5Var3);
                                    }
                                    if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                        pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                        iArr = dt3Var.a;
                                        i11 = dt3Var.b;
                                        iArrCopyOf = new int[16];
                                        i12 = 0;
                                        i13 = 0;
                                        while (i12 < i11) {
                                            int i3117 = iArr[i12];
                                            int i48 = i11;
                                            i14 = i13 + 1;
                                            pt3 pt3Var7 = pt3Var;
                                            if (iArrCopyOf.length < i14) {
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                            }
                                            iArrCopyOf[i13] = i3117;
                                            i12++;
                                            i13 = i14;
                                            i11 = i48;
                                            pt3Var = pt3Var7;
                                        }
                                        pt3Var2 = pt3Var;
                                        arrayList3 = new ArrayList();
                                        if (list2.size() <= 0) {
                                            ps4.w(list2.get(0));
                                            pt3Var2.getClass();
                                            throw r46;
                                        }
                                        if (arrayList3.size() > 0) {
                                            ps4.w(arrayList3.get(0));
                                            if (i13 > 0) {
                                                int i49 = iArrCopyOf[0];
                                                throw r46;
                                            }
                                            yn7.g("Index must be between 0 and size");
                                            throw r46;
                                        }
                                    } else if (list2.size() > 0) {
                                        ps4.w(list2.get(0));
                                        dt3Var.c(0);
                                        throw r46;
                                    }
                                    r16.B.d(i8, ax5Var8);
                                    ax5Var3.d(i8, pt3VarA5);
                                }
                            }
                            r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources8));
                            iD = r16.L.d(i8);
                            if (iD != -1) {
                                dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                                if (dkVarI2 != null) {
                                    r8.setTraversalBefore(dkVarI2);
                                    sdVar = sdVar2;
                                } else {
                                    sdVar = sdVar2;
                                    r8.setTraversalBefore(sdVar, iD);
                                }
                                ?? r35 = r46;
                                r16.e(i8, l3Var2, r16.N, r35);
                                r2 = r35;
                            } else {
                                r2 = r46;
                                sdVar = sdVar2;
                            }
                            iD2 = r16.M.d(i8);
                            if (iD2 != -1) {
                                r8.setTraversalAfter(dkVarI);
                                r16.e(i8, l3Var2, r16.O, r2);
                            }
                            str2 = (String) qu2.v(hm5Var3, qp2.e);
                            if (str2 != null) {
                                l3Var2.f(str2);
                            }
                            l3Var3 = l3Var2;
                            r30 = r16;
                        } else {
                            zdVar2 = zdVar;
                        }
                        z3 = true;
                        r16 = zdVar2;
                        r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                        if (nm5Var2.n()) {
                            nm5VarL2 = nm5Var2.l();
                            nm5VarL2.getClass();
                        } else {
                            nm5VarL2 = nm5Var2;
                        }
                        if (nm5VarL2.m().h()) {
                            r17 = 0;
                            r8.setVisibleToUser(false);
                        } else {
                            r17 = 0;
                        }
                        objG10 = du3Var3.g(rm5.k);
                        r18 = objG10;
                        if (objG10 == null) {
                            r18 = r46;
                        }
                        ig3Var = (ig3) r18;
                        if (ig3Var != null) {
                            iC = ig3Var.c();
                            if (ig3.b(iC, r17)) {
                                i15 = 1;
                            } else {
                                i15 = 2;
                            }
                            r15.setLiveRegion(i15);
                        }
                        r8.setClickable(r17);
                        objG11 = du3Var3.g(gm5.b);
                        r19 = objG11;
                        if (objG11 == null) {
                            r19 = r46;
                        }
                        q2Var = (q2) r19;
                        if (q2Var == null) {
                            l3Var2 = l3Var;
                        } else {
                            objG19 = du3Var3.g(rm5.K);
                            if (objG19 == null) {
                                r110 = objG19;
                                r110 = r46;
                            }
                            r110 = objG19;
                            boolean zO9 = qp2.o(r110, bool2);
                            if (l75Var == null) {
                            }
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            r8.setClickable(z5);
                            if (rl3.D(nm5Var2)) {
                                l3Var2 = l3Var;
                            } else {
                                l3Var2 = l3Var;
                            }
                        }
                        r8.setLongClickable(false);
                        q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                        if (q2Var2 != null) {
                            r8.setLongClickable(true);
                            if (rl3.D(nm5Var2)) {
                                l3Var2.a(new e3(32, q2Var2.a));
                            }
                        }
                        q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                        if (q2Var3 != null) {
                            l3Var2.a(new e3(16384, q2Var3.a));
                        }
                        if (rl3.D(nm5Var2)) {
                            q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                            if (q2Var9 != null) {
                                l3Var2.a(new e3(2097152, q2Var9.a));
                            }
                            q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                            if (q2Var10 != null) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                            }
                            q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                            if (q2Var11 != null) {
                                l3Var2.a(new e3(65536, q2Var11.a));
                            }
                            q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                            if (q2Var12 != null) {
                                primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    l3Var2.a(new e3(32768, q2Var12.a));
                                }
                            }
                        }
                        strO = zd.o(nm5Var2);
                        if (strO != null) {
                            r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                            q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                            if (q2Var8 != null) {
                                r26 = q2Var8.a;
                            } else {
                                r26 = r46;
                            }
                            l3Var2.a(new e3(131072, r26));
                            r8.addAction(256);
                            r8.addAction(512);
                            r8.setMovementGranularities(11);
                            list3 = (List) qu2.v(hm5Var3, rm5.a);
                            if (list3 != null) {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = l3Var2.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (du3Var3.c(rm5.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (du3Var3.c(rm5.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r15.setAvailableExtraData(arrayList);
                        ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                        f = 0.0f;
                        if (ju4Var != null) {
                            f3 = ju4Var.a;
                            f4 = ju4Var.b.a;
                            tm5Var4 = gm5.i;
                            if (du3Var3.c(tm5Var4)) {
                                l3Var2.f("android.widget.SeekBar");
                            } else {
                                l3Var2.f("android.widget.ProgressBar");
                            }
                            if (ju4Var != ju4.c) {
                                r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                            }
                            if (du3Var3.c(tm5Var4)) {
                                if (f4 < 0.0f) {
                                    f5 = 0.0f;
                                } else {
                                    f5 = f4;
                                }
                                if (f3 < f5) {
                                    l3Var2.a(e3.e);
                                }
                                if (0.0f <= f4) {
                                    f4 = 0.0f;
                                }
                                if (f3 > f4) {
                                    l3Var2.a(e3.f);
                                }
                            }
                        }
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                        }
                        objG12 = nm5Var2.k().k.g(rm5.f);
                        r20 = objG12;
                        if (objG12 == null) {
                            r20 = r46;
                        }
                        fs0Var = (fs0) r20;
                        if (fs0Var != null) {
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                            f2 = 0.0f;
                        } else {
                            arrayList2 = new ArrayList();
                            objG13 = nm5Var2.k().k.g(rm5.e);
                            if (objG13 == null) {
                                r21 = objG13;
                                r21 = r46;
                            }
                            if (r21 != 0) {
                                listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                i9 = 0;
                                while (i9 < size4) {
                                    nm5Var3 = (nm5) listI2.get(i9);
                                    float f11 = f;
                                    if (nm5Var3.k().k.c(rm5.K)) {
                                        arrayList2.add(nm5Var3);
                                    }
                                    i9++;
                                    f = f11;
                                }
                            }
                            f2 = f;
                            if (!arrayList2.isEmpty()) {
                                zN = b91.n(arrayList2);
                                if (zN) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zN) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        b91.N(l3Var2, nm5Var2);
                        vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                        q2 q2Var18 = (q2) qu2.v(hm5Var3, gm5.d);
                        if (vd5Var != null) {
                            objG16 = nm5Var2.k().k.g(rm5.f);
                            if (objG16 == null) {
                                r24 = objG16;
                                r24 = r46;
                            }
                            if (r24 == 0) {
                                objG17 = nm5Var2.k().k.g(rm5.e);
                                r25 = objG17;
                                if (objG17 == null) {
                                    r25 = r46;
                                }
                                if (r25 == 0) {
                                    l3Var2.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                zU = zd.u(vd5Var);
                                p53Var = p53.l;
                                if (zU) {
                                    l3Var2.a(e3.e);
                                    if (i63Var.J == p53Var) {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.h;
                                    } else {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.j;
                                    }
                                    l3Var2.a(e3Var2);
                                } else {
                                    i63Var = i63Var2;
                                }
                                if (zd.t(vd5Var)) {
                                    l3Var2.a(e3.f);
                                    if (i63Var.J == p53Var) {
                                        e3Var = e3.j;
                                    } else {
                                        e3Var = e3.h;
                                    }
                                    l3Var2.a(e3Var);
                                }
                            }
                        }
                        vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                        if (vd5Var2 != null) {
                            objG14 = nm5Var2.k().k.g(rm5.f);
                            if (objG14 == null) {
                                r22 = objG14;
                                r22 = r46;
                            }
                            if (r22 == 0) {
                                objG15 = nm5Var2.k().k.g(rm5.e);
                                r23 = objG15;
                                if (objG15 == null) {
                                    r23 = r46;
                                }
                                if (r23 == 0) {
                                    l3Var2.f("android.widget.ScrollView");
                                }
                            }
                            if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                if (zd.u(vd5Var2)) {
                                    l3Var2.a(e3.e);
                                    l3Var2.a(e3.i);
                                }
                                if (zd.t(vd5Var2)) {
                                    l3Var2.a(e3.f);
                                    l3Var2.a(e3.g);
                                }
                            }
                        }
                        qp2.m(l3Var2, nm5Var2);
                        r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                        if (rl3.D(nm5Var2)) {
                            q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                            if (q2Var4 != null) {
                                l3Var2.a(new e3(262144, q2Var4.a));
                            }
                            q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                            if (q2Var5 != null) {
                                l3Var2.a(new e3(524288, q2Var5.a));
                            }
                            q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                            if (q2Var6 != null) {
                                l3Var2.a(new e3(1048576, q2Var6.a));
                            }
                            tm5Var3 = gm5.x;
                            if (du3Var3.c(tm5Var3)) {
                                list2 = (List) hm5Var3.b(tm5Var3);
                                size5 = list2.size();
                                dt3Var = zd.X;
                                i10 = dt3Var.b;
                                if (size5 < i10) {
                                    lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                    return r46;
                                }
                                ax5 ax5Var9 = new ax5(0);
                                pt3 pt3VarA6 = u14.a();
                                ax5Var3 = ax5Var2;
                                if (ax5Var3.k) {
                                    qp2.M(ax5Var3);
                                }
                                if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                    pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                    iArr = dt3Var.a;
                                    i11 = dt3Var.b;
                                    iArrCopyOf = new int[16];
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < i11) {
                                        int i3118 = iArr[i12];
                                        int i410 = i11;
                                        i14 = i13 + 1;
                                        pt3 pt3Var8 = pt3Var;
                                        if (iArrCopyOf.length < i14) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i13] = i3118;
                                        i12++;
                                        i13 = i14;
                                        i11 = i410;
                                        pt3Var = pt3Var8;
                                    }
                                    pt3Var2 = pt3Var;
                                    arrayList3 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        ps4.w(list2.get(0));
                                        pt3Var2.getClass();
                                        throw r46;
                                    }
                                    if (arrayList3.size() > 0) {
                                        ps4.w(arrayList3.get(0));
                                        if (i13 > 0) {
                                            int i411 = iArrCopyOf[0];
                                            throw r46;
                                        }
                                        yn7.g("Index must be between 0 and size");
                                        throw r46;
                                    }
                                } else if (list2.size() > 0) {
                                    ps4.w(list2.get(0));
                                    dt3Var.c(0);
                                    throw r46;
                                }
                                r16.B.d(i8, ax5Var9);
                                ax5Var3.d(i8, pt3VarA6);
                            }
                        }
                        r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources8));
                        iD = r16.L.d(i8);
                        if (iD != -1) {
                            dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                            if (dkVarI2 != null) {
                                r8.setTraversalBefore(dkVarI2);
                                sdVar = sdVar2;
                            } else {
                                sdVar = sdVar2;
                                r8.setTraversalBefore(sdVar, iD);
                            }
                            ?? r36 = r46;
                            r16.e(i8, l3Var2, r16.N, r36);
                            r2 = r36;
                        } else {
                            r2 = r46;
                            sdVar = sdVar2;
                        }
                        iD2 = r16.M.d(i8);
                        if (iD2 != -1) {
                            r8.setTraversalAfter(dkVarI);
                            r16.e(i8, l3Var2, r16.O, r2);
                        }
                        str2 = (String) qu2.v(hm5Var3, qp2.e);
                        if (str2 != null) {
                            l3Var2.f(str2);
                        }
                        l3Var3 = l3Var2;
                        r30 = r16;
                    }
                    r46 = 0;
                    if (i == -1) {
                        parentForAccessibility = sdVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r29 = (View) parentForAccessibility;
                        } else {
                            r29 = r46;
                        }
                        l3Var.b = -1;
                        Obtain.setParent(r29);
                    } else {
                        nm5VarL = nm5Var6.l();
                        if (nm5VarL != null) {
                            numValueOf = Integer.valueOf(nm5VarL.f);
                        } else {
                            r7 = r46;
                        }
                        if (r7 != 0) {
                            r7 = numValueOf;
                            rl2.c("semanticsNode " + i + " has null parent");
                            lw.m();
                            return null;
                        }
                        iIntValue = r7.intValue();
                        if (iIntValue == sdVar2.getSemanticsOwner().a().f) {
                            r7 = numValueOf;
                            iIntValue = -1;
                        }
                        r7 = numValueOf;
                        l3Var.b = iIntValue;
                        Obtain.setParent(sdVar2, iIntValue);
                    }
                    l3Var.c = i;
                    Obtain.setSource(sdVar2, i);
                    Obtain.setBoundsInScreen(zdVar3.f(pm5Var2));
                    ct3Var = zdVar3.T;
                    ax5Var = zdVar3.C;
                    resources = sdVar2.getContext().getResources();
                    l3Var.f("android.view.View");
                    hm5Var = nm5Var6.d;
                    du3Var = hm5Var.k;
                    if (du3Var.c(rm5.G)) {
                        l3Var.f("android.widget.EditText");
                    }
                    if (du3Var.c(rm5.C)) {
                        l3Var.f("android.widget.TextView");
                    }
                    objG = du3Var.g(rm5.z);
                    r6 = objG;
                    if (objG == null) {
                        r6 = r46;
                    }
                    l75Var = (l75) r6;
                    if (l75Var != null) {
                        b = l75Var.a;
                        if (nm5Var6.n()) {
                            accessibilityManager = accessibilityManager2;
                            b2 = 4;
                            ax5Var2 = ax5Var;
                            if (nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        } else {
                            accessibilityManager = accessibilityManager2;
                            b2 = 4;
                            ax5Var2 = ax5Var;
                        }
                        if (b == b2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (b == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strJ = ip2.J(b);
                            if (b == 5) {
                                l3Var.f(strJ);
                            } else {
                                l3Var.f(strJ);
                            }
                        }
                    } else {
                        accessibilityManager = accessibilityManager2;
                        ax5Var2 = ax5Var;
                    }
                    Obtain.setPackageName(sdVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(b91.G(nm5Var6));
                    if (i2 >= 34) {
                        zE = a3.e(accessibilityManager);
                    } else {
                        zE = true;
                    }
                    listI = nm5Var6.i((4 & 1) != 0 ? !nm5Var6.b : false, (4 & 2) == 0);
                    size = listI.size();
                    z = zE;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        int i3119 = size;
                        nm5Var4 = (nm5) listI.get(i5);
                        List list8 = listI;
                        tn2VarN = zdVar3.n();
                        int i31110 = i5;
                        i30 = nm5Var4.f;
                        if (tn2VarN.a(i30)) {
                            dkVar = sdVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(nm5Var4.c);
                            if (i30 != -1) {
                                if (dkVar != null) {
                                    Obtain.addChild(dkVar);
                                } else {
                                    pm5Var = (pm5) zdVar3.n().b(i30);
                                    if (pm5Var != null) {
                                        zO2 = false;
                                    } else {
                                        zO2 = false;
                                    }
                                    if (z) {
                                        Obtain.addChild(sdVar2, i30);
                                    } else {
                                        Obtain.addChild(sdVar2, i30);
                                    }
                                }
                                ct3Var.f(i30, i4);
                                i4++;
                            }
                        }
                        i5 = i31110 + 1;
                        listI = list8;
                        size = i3119;
                    }
                    i6 = zdVar3.u;
                    r8 = l3Var.a;
                    if (i == i6) {
                        r8.setAccessibilityFocused(true);
                        l3Var.a(e3.d);
                    } else {
                        r8.setAccessibilityFocused(false);
                        l3Var.a(e3.c);
                    }
                    anVarL = rl3.L(nm5Var6);
                    if (anVarL != null) {
                        sdVar2.getFontFamilyResolver();
                        density = sdVar2.getDensity();
                        krVar = zdVar3.P;
                        String str6 = anVarL.l;
                        list4 = anVarL.k;
                        spannableString = new SpannableString(str6);
                        arrayList4 = anVarL.m;
                        if (arrayList4 != null) {
                            size12 = arrayList4.size();
                            i24 = 0;
                            while (i24 < size12) {
                                ArrayList arrayList11 = arrayList4;
                                zm zmVar15 = (zm) arrayList4.get(i24);
                                int i31111 = size12;
                                ww5 ww5Var4 = (ww5) zmVar15.a;
                                int i31112 = i24;
                                i25 = zmVar15.b;
                                i26 = zmVar15.c;
                                zd zdVar10 = zdVar3;
                                jA = ww5Var4.a.a();
                                ct3 ct3Var6 = ct3Var;
                                nm5 nm5Var10 = nm5Var6;
                                long j5 = ww5Var4.b;
                                k52Var = ww5Var4.c;
                                i52Var = ww5Var4.d;
                                eb6Var = ww5Var4.j;
                                hm5 hm5Var8 = hm5Var;
                                qh3Var = ww5Var4.k;
                                Resources resources9 = resources;
                                j = ww5Var4.l;
                                d76Var = ww5Var4.m;
                                ct0Var = ww5Var4.a;
                                du3 du3Var7 = du3Var;
                                ?? r114 = Obtain;
                                jA2 = ct0Var.a();
                                int i31113 = ps0.h;
                                if (!pl6.a(jA, jA2)) {
                                    if (jA != 16) {
                                        Obtain = Obtain;
                                        ct0Var = new ct0(jA);
                                    } else {
                                        Obtain = Obtain;
                                        ct0Var = cb6.a;
                                    }
                                }
                                Obtain = Obtain;
                                hq2.H(spannableString, ct0Var.a(), i25, i26);
                                spannableString3 = spannableString;
                                hq2.I(spannableString3, j5, density, i25, i26);
                                if (k52Var == null) {
                                    if (k52Var == null) {
                                        k52Var2 = k52.m;
                                    } else {
                                        k52Var2 = k52Var;
                                    }
                                    if (i52Var != null) {
                                        i27 = i52Var.a;
                                    } else {
                                        i27 = 0;
                                    }
                                    StyleSpan styleSpan6 = new StyleSpan(v68.b(k52Var2, i27));
                                    i28 = 33;
                                    spannableString3.setSpan(styleSpan6, i25, i26, 33);
                                } else {
                                    if (k52Var == null) {
                                        k52Var2 = k52.m;
                                    } else {
                                        k52Var2 = k52Var;
                                    }
                                    if (i52Var != null) {
                                        i27 = i52Var.a;
                                    } else {
                                        i27 = 0;
                                    }
                                    StyleSpan styleSpan7 = new StyleSpan(v68.b(k52Var2, i27));
                                    i28 = 33;
                                    spannableString3.setSpan(styleSpan7, i25, i26, 33);
                                }
                                if (d76Var != null) {
                                    i29 = d76Var.a;
                                    if ((i29 | 1) == i29) {
                                        spannableString3.setSpan(new UnderlineSpan(), i25, i26, i28);
                                    }
                                    if ((i29 | 2) == i29) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i25, i26, i28);
                                    }
                                }
                                if (eb6Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(eb6Var.a), i25, i26, i28);
                                }
                                if (qh3Var != null) {
                                    spannableString3.setSpan(zp8.a(qh3Var), i25, i26, i28);
                                }
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(rl3.X(j)), i25, i26, i28);
                                }
                                i24 = i31112 + 1;
                                spannableString = spannableString3;
                                Obtain = r114;
                                arrayList4 = arrayList11;
                                size12 = i31111;
                                zdVar3 = zdVar10;
                                nm5Var6 = nm5Var10;
                                ct3Var = ct3Var6;
                                hm5Var = hm5Var8;
                                resources = resources9;
                                du3Var = du3Var7;
                            }
                            Obtain = Obtain;
                        }
                        zdVar = zdVar3;
                        ct3Var2 = ct3Var;
                        nm5Var = nm5Var6;
                        du3Var2 = du3Var;
                        spannableString2 = spannableString;
                        hm5Var2 = hm5Var;
                        resources2 = resources;
                        r15 = Obtain;
                        int length10 = str6.length();
                        arrayList5 = lq1.k;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i23 < size11) {
                                Object obj11 = list4.get(i23);
                                zmVar5 = (zm) obj11;
                                if (!(zmVar5.a instanceof xq6)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size6 = arrayList6.size();
                        while (i16 < size6) {
                            zm zmVar16 = (zm) arrayList6.get(i16);
                            spannableString2.setSpan(a98.b((xq6) zmVar16.a), zmVar16.b, zmVar16.c, 33);
                        }
                        int length11 = str6.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size10 = list4.size();
                            while (i22 < size10) {
                                Object obj12 = list4.get(i22);
                                zmVar4 = (zm) obj12;
                                if (!(zmVar4.a instanceof xn6)) {
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size7 = arrayList7.size();
                        while (i17 < size7) {
                            zm zmVar17 = (zm) arrayList7.get(i17);
                            xn6Var = (xn6) zmVar17.a;
                            int i31114 = zmVar17.b;
                            int i31115 = zmVar17.c;
                            weakHashMap3 = (WeakHashMap) krVar.l;
                            uRLSpan2 = weakHashMap3.get(xn6Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(xn6Var.a());
                                weakHashMap3.put(xn6Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i31114, i31115, 33);
                        }
                        int length12 = str6.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size9 = list4.size();
                            while (i21 < size9) {
                                Object obj13 = list4.get(i21);
                                zmVar3 = (zm) obj13;
                                if (!(zmVar3.a instanceof ve3)) {
                                }
                            }
                        }
                        size8 = arrayList5.size();
                        while (i18 < size8) {
                            zmVar = (zm) arrayList5.get(i18);
                            i19 = zmVar.b;
                            obj = zmVar.a;
                            i20 = zmVar.c;
                            if (i19 != i20) {
                                ve3Var = (ve3) obj;
                                if (ve3Var instanceof ue3) {
                                    obj.getClass();
                                    ue3Var = (ue3) obj;
                                    zmVar2 = new zm(i19, i20, ue3Var);
                                    weakHashMap2 = (WeakHashMap) krVar.m;
                                    uRLSpan = weakHashMap2.get(zmVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(ue3Var.b());
                                        weakHashMap2.put(zmVar2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) krVar.n;
                                    fw0Var = weakHashMap.get(zmVar);
                                    if (fw0Var == null) {
                                        fw0Var = new fw0(ve3Var);
                                        weakHashMap.put(zmVar, fw0Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) fw0Var, i19, i20, 33);
                                }
                            }
                        }
                        r0 = (SpannableString) zd.K(spannableString2);
                    } else {
                        zdVar = zdVar3;
                        ct3Var2 = ct3Var;
                        nm5Var = nm5Var6;
                        du3Var2 = du3Var;
                        l3Var = l3Var;
                        hm5Var2 = hm5Var;
                        resources2 = resources;
                        r15 = Obtain;
                        r0 = r46;
                    }
                    r8.setText(r0);
                    tm5Var = rm5.O;
                    du3Var3 = du3Var2;
                    if (du3Var3.c(tm5Var)) {
                        r15.setContentInvalid(true);
                        objG20 = du3Var3.g(tm5Var);
                        if (objG20 == null) {
                            r1 = objG20;
                            r1 = r46;
                        }
                        r1 = objG20;
                        r15.setError((CharSequence) r1);
                    }
                    nm5Var2 = nm5Var;
                    Resources resources10 = resources2;
                    strK = rl3.K(nm5Var2, resources10);
                    if (Build.VERSION.SDK_INT >= 30) {
                        f3.e(r8, strK);
                    } else {
                        r8.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strK);
                    }
                    r15.setCheckable(rl3.J(nm5Var2));
                    objG2 = du3Var3.g(rm5.L);
                    r3 = objG2;
                    if (objG2 == null) {
                        r3 = r46;
                    }
                    ke6Var = (ke6) r3;
                    if (ke6Var != null) {
                        if (ke6Var == ke6.k) {
                            r8.setChecked(true);
                        } else if (ke6Var == ke6.l) {
                            r8.setChecked(false);
                        }
                    }
                    objG3 = du3Var3.g(rm5.K);
                    r4 = objG3;
                    if (objG3 == null) {
                        r4 = r46;
                    }
                    bool = (Boolean) r4;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (l75Var == null) {
                            i7 = 4;
                        } else {
                            i7 = 4;
                            if (l75Var.a == 4) {
                                r15.setSelected(zBooleanValue2);
                            }
                        }
                        r8.setChecked(zBooleanValue2);
                    } else {
                        i7 = 4;
                    }
                    hm5Var3 = hm5Var2;
                    if (hm5Var3.m) {
                        objG4 = du3Var3.g(rm5.a);
                        r5 = objG4;
                        if (objG4 == null) {
                            r5 = r46;
                        }
                        list = (List) r5;
                        if (list != null) {
                            r9 = (String) is0.F0(list);
                        } else {
                            r9 = r46;
                        }
                        r15.setContentDescription(r9);
                    } else {
                        objG4 = du3Var3.g(rm5.a);
                        r5 = objG4;
                        if (objG4 == null) {
                            r5 = r46;
                        }
                        list = (List) r5;
                        if (list != null) {
                            r9 = (String) is0.F0(list);
                        } else {
                            r9 = r46;
                        }
                        r15.setContentDescription(r9);
                    }
                    objG5 = du3Var3.g(rm5.A);
                    r10 = objG5;
                    if (objG5 == null) {
                        r10 = r46;
                    }
                    str = (String) r10;
                    if (str != null) {
                        nm5VarL3 = nm5Var2;
                        while (true) {
                            if (nm5VarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            hm5Var4 = nm5VarL3.d;
                            tm5Var5 = qp2.d;
                            if (hm5Var4.k.c(tm5Var5)) {
                                zBooleanValue = ((Boolean) hm5Var4.b(tm5Var5)).booleanValue();
                                break;
                            }
                            nm5VarL3 = nm5VarL3.l();
                        }
                        if (zBooleanValue) {
                            r15.setViewIdResourceName(str);
                        }
                    }
                    objG6 = du3Var3.g(rm5.h);
                    r11 = objG6;
                    if (objG6 == null) {
                        r11 = r46;
                    }
                    if (((nm6) r11) != null) {
                        z2 = true;
                        r8.setHeading(true);
                    } else {
                        z2 = true;
                    }
                    objG7 = du3Var3.g(rm5.i);
                    r12 = objG7;
                    if (objG7 == null) {
                        r12 = r46;
                    }
                    if (((nm6) r12) != null) {
                        r15.setTextEntryKey(z2);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD3 = ct3Var2.d(nm5Var2.f);
                        if (iD3 != -1) {
                            r15.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    r15.setPassword(du3Var3.c(rm5.N));
                    objG8 = du3Var3.g(rm5.Q);
                    r13 = objG8;
                    if (objG8 == null) {
                        r13 = r46;
                    }
                    bool2 = Boolean.TRUE;
                    r15.setEditable(qp2.o(r13, bool2));
                    objG9 = du3Var3.g(rm5.R);
                    r14 = objG9;
                    if (objG9 == null) {
                        r14 = r46;
                    }
                    num = (Integer) r14;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    r15.setMaxTextLength(iIntValue2);
                    r15.setEnabled(rl3.D(nm5Var2));
                    tm5Var2 = rm5.l;
                    r15.setFocusable(du3Var3.c(tm5Var2));
                    if (r15.isFocusable()) {
                        r15.setFocused(((Boolean) hm5Var3.b(tm5Var2)).booleanValue());
                        if (r15.isFocused()) {
                            r8.addAction(2);
                            zd zdVar11 = zdVar;
                            zdVar11.v = i8;
                            zdVar2 = zdVar11;
                        } else {
                            r16 = zdVar;
                            z3 = true;
                            r8.addAction(1);
                        }
                        r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                        if (nm5Var2.n()) {
                            nm5VarL2 = nm5Var2.l();
                            nm5VarL2.getClass();
                        } else {
                            nm5VarL2 = nm5Var2;
                        }
                        if (nm5VarL2.m().h()) {
                            r17 = 0;
                            r8.setVisibleToUser(false);
                        } else {
                            r17 = 0;
                        }
                        objG10 = du3Var3.g(rm5.k);
                        r18 = objG10;
                        if (objG10 == null) {
                            r18 = r46;
                        }
                        ig3Var = (ig3) r18;
                        if (ig3Var != null) {
                            iC = ig3Var.c();
                            if (ig3.b(iC, r17)) {
                                i15 = 1;
                            } else {
                                i15 = 2;
                            }
                            r15.setLiveRegion(i15);
                        }
                        r8.setClickable(r17);
                        objG11 = du3Var3.g(gm5.b);
                        r19 = objG11;
                        if (objG11 == null) {
                            r19 = r46;
                        }
                        q2Var = (q2) r19;
                        if (q2Var == null) {
                            l3Var2 = l3Var;
                        } else {
                            objG19 = du3Var3.g(rm5.K);
                            if (objG19 == null) {
                                r110 = objG19;
                                r110 = r46;
                            }
                            r110 = objG19;
                            boolean zO10 = qp2.o(r110, bool2);
                            if (l75Var == null) {
                            }
                            if (z4) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            r8.setClickable(z5);
                            if (rl3.D(nm5Var2)) {
                                l3Var2 = l3Var;
                            } else {
                                l3Var2 = l3Var;
                            }
                        }
                        r8.setLongClickable(false);
                        q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                        if (q2Var2 != null) {
                            r8.setLongClickable(true);
                            if (rl3.D(nm5Var2)) {
                                l3Var2.a(new e3(32, q2Var2.a));
                            }
                        }
                        q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                        if (q2Var3 != null) {
                            l3Var2.a(new e3(16384, q2Var3.a));
                        }
                        if (rl3.D(nm5Var2)) {
                            q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                            if (q2Var9 != null) {
                                l3Var2.a(new e3(2097152, q2Var9.a));
                            }
                            q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                            if (q2Var10 != null) {
                                l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                            }
                            q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                            if (q2Var11 != null) {
                                l3Var2.a(new e3(65536, q2Var11.a));
                            }
                            q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                            if (q2Var12 != null) {
                                primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    l3Var2.a(new e3(32768, q2Var12.a));
                                }
                            }
                        }
                        strO = zd.o(nm5Var2);
                        if (strO != null) {
                            r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                            q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                            if (q2Var8 != null) {
                                r26 = q2Var8.a;
                            } else {
                                r26 = r46;
                            }
                            l3Var2.a(new e3(131072, r26));
                            r8.addAction(256);
                            r8.addAction(512);
                            r8.setMovementGranularities(11);
                            list3 = (List) qu2.v(hm5Var3, rm5.a);
                            if (list3 != null) {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = i63Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = r46;
                                        break;
                                    }
                                    hm5VarW2 = U.w();
                                    if (hm5VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                } else {
                                    hm5VarW = U.w();
                                    if (hm5VarW != null) {
                                        objG18 = hm5VarW.k.g(rm5.l);
                                        if (objG18 == null) {
                                            r27 = objG18;
                                            r27 = r46;
                                        }
                                        r27 = objG18;
                                        zO = qp2.o(r27, Boolean.TRUE);
                                    } else {
                                        zO = false;
                                    }
                                    if (zO) {
                                        r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = l3Var2.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (du3Var3.c(rm5.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (du3Var3.c(rm5.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        r15.setAvailableExtraData(arrayList);
                        ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                        f = 0.0f;
                        if (ju4Var != null) {
                            f3 = ju4Var.a;
                            f4 = ju4Var.b.a;
                            tm5Var4 = gm5.i;
                            if (du3Var3.c(tm5Var4)) {
                                l3Var2.f("android.widget.SeekBar");
                            } else {
                                l3Var2.f("android.widget.ProgressBar");
                            }
                            if (ju4Var != ju4.c) {
                                r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                            }
                            if (du3Var3.c(tm5Var4)) {
                                if (f4 < 0.0f) {
                                    f5 = 0.0f;
                                } else {
                                    f5 = f4;
                                }
                                if (f3 < f5) {
                                    l3Var2.a(e3.e);
                                }
                                if (0.0f <= f4) {
                                    f4 = 0.0f;
                                }
                                if (f3 > f4) {
                                    l3Var2.a(e3.f);
                                }
                            }
                        }
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                        }
                        objG12 = nm5Var2.k().k.g(rm5.f);
                        r20 = objG12;
                        if (objG12 == null) {
                            r20 = r46;
                        }
                        fs0Var = (fs0) r20;
                        if (fs0Var != null) {
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                            f2 = 0.0f;
                        } else {
                            arrayList2 = new ArrayList();
                            objG13 = nm5Var2.k().k.g(rm5.e);
                            if (objG13 == null) {
                                r21 = objG13;
                                r21 = r46;
                            }
                            if (r21 != 0) {
                                listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                i9 = 0;
                                while (i9 < size4) {
                                    nm5Var3 = (nm5) listI2.get(i9);
                                    float f12 = f;
                                    if (nm5Var3.k().k.c(rm5.K)) {
                                        arrayList2.add(nm5Var3);
                                    }
                                    i9++;
                                    f = f12;
                                }
                            }
                            f2 = f;
                            if (!arrayList2.isEmpty()) {
                                zN = b91.n(arrayList2);
                                if (zN) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zN) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        b91.N(l3Var2, nm5Var2);
                        vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                        q2 q2Var19 = (q2) qu2.v(hm5Var3, gm5.d);
                        if (vd5Var != null) {
                            objG16 = nm5Var2.k().k.g(rm5.f);
                            if (objG16 == null) {
                                r24 = objG16;
                                r24 = r46;
                            }
                            if (r24 == 0) {
                                objG17 = nm5Var2.k().k.g(rm5.e);
                                r25 = objG17;
                                if (objG17 == null) {
                                    r25 = r46;
                                }
                                if (r25 == 0) {
                                    l3Var2.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) vd5Var.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                zU = zd.u(vd5Var);
                                p53Var = p53.l;
                                if (zU) {
                                    l3Var2.a(e3.e);
                                    if (i63Var.J == p53Var) {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.h;
                                    } else {
                                        i63Var = i63Var2;
                                        e3Var2 = e3.j;
                                    }
                                    l3Var2.a(e3Var2);
                                } else {
                                    i63Var = i63Var2;
                                }
                                if (zd.t(vd5Var)) {
                                    l3Var2.a(e3.f);
                                    if (i63Var.J == p53Var) {
                                        e3Var = e3.j;
                                    } else {
                                        e3Var = e3.h;
                                    }
                                    l3Var2.a(e3Var);
                                }
                            }
                        }
                        vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                        if (vd5Var2 != null) {
                            objG14 = nm5Var2.k().k.g(rm5.f);
                            if (objG14 == null) {
                                r22 = objG14;
                                r22 = r46;
                            }
                            if (r22 == 0) {
                                objG15 = nm5Var2.k().k.g(rm5.e);
                                r23 = objG15;
                                if (objG15 == null) {
                                    r23 = r46;
                                }
                                if (r23 == 0) {
                                    l3Var2.f("android.widget.ScrollView");
                                }
                            }
                            if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                                r8.setScrollable(true);
                            }
                            if (rl3.D(nm5Var2)) {
                                if (zd.u(vd5Var2)) {
                                    l3Var2.a(e3.e);
                                    l3Var2.a(e3.i);
                                }
                                if (zd.t(vd5Var2)) {
                                    l3Var2.a(e3.f);
                                    l3Var2.a(e3.g);
                                }
                            }
                        }
                        qp2.m(l3Var2, nm5Var2);
                        r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                        if (rl3.D(nm5Var2)) {
                            q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                            if (q2Var4 != null) {
                                l3Var2.a(new e3(262144, q2Var4.a));
                            }
                            q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                            if (q2Var5 != null) {
                                l3Var2.a(new e3(524288, q2Var5.a));
                            }
                            q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                            if (q2Var6 != null) {
                                l3Var2.a(new e3(1048576, q2Var6.a));
                            }
                            tm5Var3 = gm5.x;
                            if (du3Var3.c(tm5Var3)) {
                                list2 = (List) hm5Var3.b(tm5Var3);
                                size5 = list2.size();
                                dt3Var = zd.X;
                                i10 = dt3Var.b;
                                if (size5 < i10) {
                                    lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                    return r46;
                                }
                                ax5 ax5Var10 = new ax5(0);
                                pt3 pt3VarA7 = u14.a();
                                ax5Var3 = ax5Var2;
                                if (ax5Var3.k) {
                                    qp2.M(ax5Var3);
                                }
                                if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                    pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                    iArr = dt3Var.a;
                                    i11 = dt3Var.b;
                                    iArrCopyOf = new int[16];
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < i11) {
                                        int i31116 = iArr[i12];
                                        int i412 = i11;
                                        i14 = i13 + 1;
                                        pt3 pt3Var9 = pt3Var;
                                        if (iArrCopyOf.length < i14) {
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                        }
                                        iArrCopyOf[i13] = i31116;
                                        i12++;
                                        i13 = i14;
                                        i11 = i412;
                                        pt3Var = pt3Var9;
                                    }
                                    pt3Var2 = pt3Var;
                                    arrayList3 = new ArrayList();
                                    if (list2.size() <= 0) {
                                        ps4.w(list2.get(0));
                                        pt3Var2.getClass();
                                        throw r46;
                                    }
                                    if (arrayList3.size() > 0) {
                                        ps4.w(arrayList3.get(0));
                                        if (i13 > 0) {
                                            int i413 = iArrCopyOf[0];
                                            throw r46;
                                        }
                                        yn7.g("Index must be between 0 and size");
                                        throw r46;
                                    }
                                } else if (list2.size() > 0) {
                                    ps4.w(list2.get(0));
                                    dt3Var.c(0);
                                    throw r46;
                                }
                                r16.B.d(i8, ax5Var10);
                                ax5Var3.d(i8, pt3VarA7);
                            }
                        }
                        r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources10));
                        iD = r16.L.d(i8);
                        if (iD != -1) {
                            dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                            if (dkVarI2 != null) {
                                r8.setTraversalBefore(dkVarI2);
                                sdVar = sdVar2;
                            } else {
                                sdVar = sdVar2;
                                r8.setTraversalBefore(sdVar, iD);
                            }
                            ?? r37 = r46;
                            r16.e(i8, l3Var2, r16.N, r37);
                            r2 = r37;
                        } else {
                            r2 = r46;
                            sdVar = sdVar2;
                        }
                        iD2 = r16.M.d(i8);
                        if (iD2 != -1) {
                            r8.setTraversalAfter(dkVarI);
                            r16.e(i8, l3Var2, r16.O, r2);
                        }
                        str2 = (String) qu2.v(hm5Var3, qp2.e);
                        if (str2 != null) {
                            l3Var2.f(str2);
                        }
                        l3Var3 = l3Var2;
                        r30 = r16;
                    } else {
                        zdVar2 = zdVar;
                    }
                    z3 = true;
                    r16 = zdVar2;
                    r8.setVisibleToUser(b91.F(nm5Var2) ^ z3);
                    if (nm5Var2.n()) {
                        nm5VarL2 = nm5Var2.l();
                        nm5VarL2.getClass();
                    } else {
                        nm5VarL2 = nm5Var2;
                    }
                    if (nm5VarL2.m().h()) {
                        r17 = 0;
                        r8.setVisibleToUser(false);
                    } else {
                        r17 = 0;
                    }
                    objG10 = du3Var3.g(rm5.k);
                    r18 = objG10;
                    if (objG10 == null) {
                        r18 = r46;
                    }
                    ig3Var = (ig3) r18;
                    if (ig3Var != null) {
                        iC = ig3Var.c();
                        if (ig3.b(iC, r17)) {
                            i15 = 1;
                        } else {
                            i15 = 2;
                        }
                        r15.setLiveRegion(i15);
                    }
                    r8.setClickable(r17);
                    objG11 = du3Var3.g(gm5.b);
                    r19 = objG11;
                    if (objG11 == null) {
                        r19 = r46;
                    }
                    q2Var = (q2) r19;
                    if (q2Var == null) {
                        l3Var2 = l3Var;
                    } else {
                        objG19 = du3Var3.g(rm5.K);
                        if (objG19 == null) {
                            r110 = objG19;
                            r110 = r46;
                        }
                        r110 = objG19;
                        boolean zO11 = qp2.o(r110, bool2);
                        if (l75Var == null) {
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        r8.setClickable(z5);
                        if (rl3.D(nm5Var2)) {
                            l3Var2 = l3Var;
                        } else {
                            l3Var2 = l3Var;
                        }
                    }
                    r8.setLongClickable(false);
                    q2Var2 = (q2) qu2.v(hm5Var3, gm5.c);
                    if (q2Var2 != null) {
                        r8.setLongClickable(true);
                        if (rl3.D(nm5Var2)) {
                            l3Var2.a(new e3(32, q2Var2.a));
                        }
                    }
                    q2Var3 = (q2) qu2.v(hm5Var3, gm5.q);
                    if (q2Var3 != null) {
                        l3Var2.a(new e3(16384, q2Var3.a));
                    }
                    if (rl3.D(nm5Var2)) {
                        q2Var9 = (q2) qu2.v(hm5Var3, gm5.k);
                        if (q2Var9 != null) {
                            l3Var2.a(new e3(2097152, q2Var9.a));
                        }
                        q2Var10 = (q2) qu2.v(hm5Var3, gm5.p);
                        if (q2Var10 != null) {
                            l3Var2.a(new e3(android.R.id.accessibilityActionImeEnter, q2Var10.a));
                        }
                        q2Var11 = (q2) qu2.v(hm5Var3, gm5.r);
                        if (q2Var11 != null) {
                            l3Var2.a(new e3(65536, q2Var11.a));
                        }
                        q2Var12 = (q2) qu2.v(hm5Var3, gm5.s);
                        if (q2Var12 != null) {
                            primaryClipDescription = ((ad) sdVar2.getClipboardManager()).a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                l3Var2.a(new e3(32768, q2Var12.a));
                            }
                        }
                    }
                    strO = zd.o(nm5Var2);
                    if (strO != null) {
                        r15.setTextSelection(r16.m(nm5Var2), r16.l(nm5Var2));
                        q2Var8 = (q2) qu2.v(hm5Var3, gm5.j);
                        if (q2Var8 != null) {
                            r26 = q2Var8.a;
                        } else {
                            r26 = r46;
                        }
                        l3Var2.a(new e3(131072, r26));
                        r8.addAction(256);
                        r8.addAction(512);
                        r8.setMovementGranularities(11);
                        list3 = (List) qu2.v(hm5Var3, rm5.a);
                        if (list3 != null) {
                            U = i63Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = r46;
                                    break;
                                }
                                hm5VarW2 = U.w();
                                if (hm5VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                            } else {
                                hm5VarW = U.w();
                                if (hm5VarW != null) {
                                    objG18 = hm5VarW.k.g(rm5.l);
                                    if (objG18 == null) {
                                        r27 = objG18;
                                        r27 = r46;
                                    }
                                    r27 = objG18;
                                    zO = qp2.o(r27, Boolean.TRUE);
                                } else {
                                    zO = false;
                                }
                                if (zO) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            U = i63Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = r46;
                                    break;
                                }
                                hm5VarW2 = U.w();
                                if (hm5VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                            } else {
                                hm5VarW = U.w();
                                if (hm5VarW != null) {
                                    objG18 = hm5VarW.k.g(rm5.l);
                                    if (objG18 == null) {
                                        r27 = objG18;
                                        r27 = r46;
                                    }
                                    r27 = objG18;
                                    zO = qp2.o(r27, Boolean.TRUE);
                                } else {
                                    zO = false;
                                }
                                if (zO) {
                                    r8.setMovementGranularities(r15.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = l3Var2.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (du3Var3.c(rm5.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (du3Var3.c(rm5.S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    r15.setAvailableExtraData(arrayList);
                    ju4Var = (ju4) qu2.v(hm5Var3, rm5.c);
                    f = 0.0f;
                    if (ju4Var != null) {
                        f3 = ju4Var.a;
                        f4 = ju4Var.b.a;
                        tm5Var4 = gm5.i;
                        if (du3Var3.c(tm5Var4)) {
                            l3Var2.f("android.widget.SeekBar");
                        } else {
                            l3Var2.f("android.widget.ProgressBar");
                        }
                        if (ju4Var != ju4.c) {
                            r15.setRangeInfo((AccessibilityNodeInfo.RangeInfo) k3.a(f4, f3).a);
                        }
                        if (du3Var3.c(tm5Var4)) {
                            if (f4 < 0.0f) {
                                f5 = 0.0f;
                            } else {
                                f5 = f4;
                            }
                            if (f3 < f5) {
                                l3Var2.a(e3.e);
                            }
                            if (0.0f <= f4) {
                                f4 = 0.0f;
                            }
                            if (f3 > f4) {
                                l3Var2.a(e3.f);
                            }
                        }
                    }
                    if (rl3.D(nm5Var2)) {
                        l3Var2.a(new e3(android.R.id.accessibilityActionSetProgress, q2Var7.a));
                    }
                    objG12 = nm5Var2.k().k.g(rm5.f);
                    r20 = objG12;
                    if (objG12 == null) {
                        r20 = r46;
                    }
                    fs0Var = (fs0) r20;
                    if (fs0Var != null) {
                        r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(fs0Var.a, fs0Var.b, false, 0));
                        f2 = 0.0f;
                    } else {
                        arrayList2 = new ArrayList();
                        objG13 = nm5Var2.k().k.g(rm5.e);
                        if (objG13 == null) {
                            r21 = objG13;
                            r21 = r46;
                        }
                        if (r21 != 0) {
                            listI2 = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                            size4 = listI2.size();
                            i9 = 0;
                            while (i9 < size4) {
                                nm5Var3 = (nm5) listI2.get(i9);
                                float f13 = f;
                                if (nm5Var3.k().k.c(rm5.K)) {
                                    arrayList2.add(nm5Var3);
                                }
                                i9++;
                                f = f13;
                            }
                        }
                        f2 = f;
                        if (!arrayList2.isEmpty()) {
                            zN = b91.n(arrayList2);
                            if (zN) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zN) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r8.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    b91.N(l3Var2, nm5Var2);
                    vd5Var = (vd5) qu2.v(hm5Var3, rm5.v);
                    q2 q2Var110 = (q2) qu2.v(hm5Var3, gm5.d);
                    if (vd5Var != null) {
                        objG16 = nm5Var2.k().k.g(rm5.f);
                        if (objG16 == null) {
                            r24 = objG16;
                            r24 = r46;
                        }
                        if (r24 == 0) {
                            objG17 = nm5Var2.k().k.g(rm5.e);
                            r25 = objG17;
                            if (objG17 == null) {
                                r25 = r46;
                            }
                            if (r25 == 0) {
                                l3Var2.f("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) vd5Var.b.a()).floatValue() > f2) {
                            r8.setScrollable(true);
                        }
                        if (rl3.D(nm5Var2)) {
                            zU = zd.u(vd5Var);
                            p53Var = p53.l;
                            if (zU) {
                                l3Var2.a(e3.e);
                                if (i63Var.J == p53Var) {
                                    i63Var = i63Var2;
                                    e3Var2 = e3.h;
                                } else {
                                    i63Var = i63Var2;
                                    e3Var2 = e3.j;
                                }
                                l3Var2.a(e3Var2);
                            } else {
                                i63Var = i63Var2;
                            }
                            if (zd.t(vd5Var)) {
                                l3Var2.a(e3.f);
                                if (i63Var.J == p53Var) {
                                    e3Var = e3.j;
                                } else {
                                    e3Var = e3.h;
                                }
                                l3Var2.a(e3Var);
                            }
                        }
                    }
                    vd5Var2 = (vd5) qu2.v(hm5Var3, rm5.w);
                    if (vd5Var2 != null) {
                        objG14 = nm5Var2.k().k.g(rm5.f);
                        if (objG14 == null) {
                            r22 = objG14;
                            r22 = r46;
                        }
                        if (r22 == 0) {
                            objG15 = nm5Var2.k().k.g(rm5.e);
                            r23 = objG15;
                            if (objG15 == null) {
                                r23 = r46;
                            }
                            if (r23 == 0) {
                                l3Var2.f("android.widget.ScrollView");
                            }
                        }
                        if (((Number) vd5Var2.b.a()).floatValue() > f2) {
                            r8.setScrollable(true);
                        }
                        if (rl3.D(nm5Var2)) {
                            if (zd.u(vd5Var2)) {
                                l3Var2.a(e3.e);
                                l3Var2.a(e3.i);
                            }
                            if (zd.t(vd5Var2)) {
                                l3Var2.a(e3.f);
                                l3Var2.a(e3.g);
                            }
                        }
                    }
                    qp2.m(l3Var2, nm5Var2);
                    r8.setPaneTitle((CharSequence) qu2.v(hm5Var3, rm5.d));
                    if (rl3.D(nm5Var2)) {
                        q2Var4 = (q2) qu2.v(hm5Var3, gm5.t);
                        if (q2Var4 != null) {
                            l3Var2.a(new e3(262144, q2Var4.a));
                        }
                        q2Var5 = (q2) qu2.v(hm5Var3, gm5.u);
                        if (q2Var5 != null) {
                            l3Var2.a(new e3(524288, q2Var5.a));
                        }
                        q2Var6 = (q2) qu2.v(hm5Var3, gm5.v);
                        if (q2Var6 != null) {
                            l3Var2.a(new e3(1048576, q2Var6.a));
                        }
                        tm5Var3 = gm5.x;
                        if (du3Var3.c(tm5Var3)) {
                            list2 = (List) hm5Var3.b(tm5Var3);
                            size5 = list2.size();
                            dt3Var = zd.X;
                            i10 = dt3Var.b;
                            if (size5 < i10) {
                                lw.r(ps4.i("Can't have more than ", i10, " custom actions for one widget"));
                                return r46;
                            }
                            ax5 ax5Var11 = new ax5(0);
                            pt3 pt3VarA8 = u14.a();
                            ax5Var3 = ax5Var2;
                            if (ax5Var3.k) {
                                qp2.M(ax5Var3);
                            }
                            if (rl3.r(ax5Var3.n, i8, ax5Var3.l) >= 0) {
                                pt3Var = (pt3) qp2.z(ax5Var3, i8);
                                iArr = dt3Var.a;
                                i11 = dt3Var.b;
                                iArrCopyOf = new int[16];
                                i12 = 0;
                                i13 = 0;
                                while (i12 < i11) {
                                    int i31117 = iArr[i12];
                                    int i414 = i11;
                                    i14 = i13 + 1;
                                    pt3 pt3Var10 = pt3Var;
                                    if (iArrCopyOf.length < i14) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i14, (iArrCopyOf.length * 3) / 2));
                                    }
                                    iArrCopyOf[i13] = i31117;
                                    i12++;
                                    i13 = i14;
                                    i11 = i414;
                                    pt3Var = pt3Var10;
                                }
                                pt3Var2 = pt3Var;
                                arrayList3 = new ArrayList();
                                if (list2.size() <= 0) {
                                    ps4.w(list2.get(0));
                                    pt3Var2.getClass();
                                    throw r46;
                                }
                                if (arrayList3.size() > 0) {
                                    ps4.w(arrayList3.get(0));
                                    if (i13 > 0) {
                                        int i415 = iArrCopyOf[0];
                                        throw r46;
                                    }
                                    yn7.g("Index must be between 0 and size");
                                    throw r46;
                                }
                            } else if (list2.size() > 0) {
                                ps4.w(list2.get(0));
                                dt3Var.c(0);
                                throw r46;
                            }
                            r16.B.d(i8, ax5Var11);
                            ax5Var3.d(i8, pt3VarA8);
                        }
                    }
                    r8.setScreenReaderFocusable(rl3.N(nm5Var2, resources10));
                    iD = r16.L.d(i8);
                    if (iD != -1) {
                        dkVarI2 = ip2.I(sdVar2.getAndroidViewsHandler$ui(), iD);
                        if (dkVarI2 != null) {
                            r8.setTraversalBefore(dkVarI2);
                            sdVar = sdVar2;
                        } else {
                            sdVar = sdVar2;
                            r8.setTraversalBefore(sdVar, iD);
                        }
                        ?? r38 = r46;
                        r16.e(i8, l3Var2, r16.N, r38);
                        r2 = r38;
                    } else {
                        r2 = r46;
                        sdVar = sdVar2;
                    }
                    iD2 = r16.M.d(i8);
                    if (iD2 != -1) {
                        r8.setTraversalAfter(dkVarI);
                        r16.e(i8, l3Var2, r16.O, r2);
                    }
                    str2 = (String) qu2.v(hm5Var3, qp2.e);
                    if (str2 != null) {
                        l3Var2.f(str2);
                    }
                    l3Var3 = l3Var2;
                    r30 = r16;
                } else {
                    r30 = zdVar3;
                    i8 = i;
                    l3Var3 = null;
                }
            }
        }
        if (r30.y) {
            if (i8 == r30.u) {
                r30.w = l3Var3;
            }
            if (i8 == r30.v) {
                r30.x = l3Var3;
            }
        }
        return l3Var3;
    }

    @Override // com.aibrowser.runtime.d45
    public final l3 i(int i) {
        zd zdVar = this.o;
        if (i != 1) {
            if (i == 2) {
                return g(zdVar.u);
            }
            lw.n(ps4.h(i, "Unknown focus type: "));
            return null;
        }
        int i2 = zdVar.v;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return g(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:158:0x0268  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0440  */
    /* JADX WARN: Code duplicated, block: B:271:0x0442  */
    /* JADX WARN: Code duplicated, block: B:274:0x0447  */
    /* JADX WARN: Code duplicated, block: B:275:0x0449  */
    /* JADX WARN: Code duplicated, block: B:278:0x044f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0451  */
    /* JADX WARN: Code duplicated, block: B:282:0x0457  */
    /* JADX WARN: Code duplicated, block: B:283:0x0459  */
    /* JADX WARN: Code duplicated, block: B:286:0x045f  */
    /* JADX WARN: Code duplicated, block: B:287:0x0461  */
    /* JADX WARN: Code duplicated, block: B:290:0x0467  */
    /* JADX WARN: Code duplicated, block: B:291:0x0469  */
    /* JADX WARN: Code duplicated, block: B:298:0x0475  */
    /* JADX WARN: Code duplicated, block: B:307:0x0484  */
    /* JADX WARN: Code duplicated, block: B:309:0x048c  */
    /* JADX WARN: Code duplicated, block: B:312:0x0498  */
    /* JADX WARN: Code duplicated, block: B:315:0x049e  */
    /* JADX WARN: Code duplicated, block: B:317:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:319:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:320:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:323:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:324:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:327:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:330:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:332:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:334:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:337:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:342:0x050c  */
    /* JADX WARN: Code duplicated, block: B:345:0x0516  */
    /* JADX WARN: Code duplicated, block: B:349:0x051e  */
    /* JADX WARN: Code duplicated, block: B:351:0x0528  */
    /* JADX WARN: Code duplicated, block: B:354:0x052e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:394:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:397:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:400:0x05bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:402:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:403:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:405:0x05ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:406:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:409:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:411:0x05df  */
    /* JADX WARN: Code duplicated, block: B:418:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:420:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:422:0x0607  */
    /* JADX WARN: Code duplicated, block: B:423:0x060a  */
    /* JADX WARN: Code duplicated, block: B:425:0x060e  */
    /* JADX WARN: Code duplicated, block: B:427:0x0614  */
    /* JADX WARN: Code duplicated, block: B:428:0x0617  */
    /* JADX WARN: Code duplicated, block: B:431:0x061c  */
    /* JADX WARN: Code duplicated, block: B:498:0x0705 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:499:0x0707  */
    /* JADX WARN: Code duplicated, block: B:501:0x0715  */
    /* JADX WARN: Code duplicated, block: B:502:0x0717  */
    /* JADX WARN: Code duplicated, block: B:506:0x071d  */
    /* JADX WARN: Code duplicated, block: B:508:0x0723  */
    /* JADX WARN: Code duplicated, block: B:511:0x0731  */
    /* JADX WARN: Code duplicated, block: B:516:0x073f  */
    /* JADX WARN: Code duplicated, block: B:528:0x0756  */
    /* JADX WARN: Code duplicated, block: B:530:0x0760  */
    /* JADX WARN: Code duplicated, block: B:537:0x0772  */
    /* JADX WARN: Code duplicated, block: B:538:0x077a  */
    /* JADX WARN: Code duplicated, block: B:543:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:545:0x07b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:546:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:547:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:550:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:551:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:554:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:556:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:568:0x07f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:569:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:570:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:573:0x0800  */
    /* JADX WARN: Code duplicated, block: B:574:0x0802  */
    /* JADX WARN: Code duplicated, block: B:577:0x0816  */
    /* JADX WARN: Code duplicated, block: B:579:0x081b  */
    /* JADX WARN: Code duplicated, block: B:581:0x082b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:583:0x082e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141  */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x01b9, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005e, please report this as an issue */
    @Override // com.aibrowser.runtime.d45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.vd.n(int, int, android.os.Bundle):boolean");
    }
}
