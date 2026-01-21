/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticResult;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticRule;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\bH\u0016J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0010H\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "name", "", "getName", "()Ljava/lang/String;", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "notificationChannels", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "getNotificationChannels", "()Ljava/util/List;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectId", "logDiagnosticInfo", "", "results", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticResult;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHubDiagnosticRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubDiagnosticRule.kt\ncom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,61:1\n1485#2:62\n1510#2,3:63\n1513#2,3:73\n381#3,7:66\n126#4:76\n153#4,3:77\n*S KotlinDebug\n*F\n+ 1 HubDiagnosticRule.kt\ncom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule\n*L\n55#1:62\n55#1:63,3\n55#1:73,3\n55#1:66,7\n56#1:76\n56#1:77,3\n*E\n"})
public abstract class HubDiagnosticRule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    @NotNull
    public static final String DIAGNOSTIC_RULE_FEATURE_FLAG = "diagnostic";

    @NotNull
    protected final KLogger getLogger() {
        return this.logger;
    }

    @NotNull
    public final String getName() {
        String string = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
        Intrinsics.checkNotNull((Object)string);
        return string;
    }

    @NotNull
    public abstract NotificationSubjectType getSubjectType();

    @NotNull
    protected abstract NotificationSeverity getSeverity();

    @NotNull
    public NotificationApplication getNotificationApplication() {
        return NotificationApplication.HUB;
    }

    @NotNull
    protected List<NotificationChannel> getNotificationChannels() {
        return CollectionsKt.listOf((Object)NotificationChannel.MESSAGE_CENTER);
    }

    @NotNull
    public String getSubjectId() {
        return "";
    }

    /*
     * WARNING - void declaration
     */
    protected final void logDiagnosticInfo(@NotNull List<HubDiagnosticResult> results) {
        void $this$mapTo$iv$iv;
        Object list$iv$iv;
        boolean bl;
        HubDiagnosticResult it;
        Map $this$groupByTo$iv$iv;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Iterable $this$groupBy$iv = results;
        boolean $i$f$groupBy = false;
        Iterable iterable = $this$groupBy$iv;
        Object destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        Iterator<Object> iterator = $this$groupByTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            Object object;
            Object t = iterator.next();
            it = (HubDiagnosticResult)((Object)t);
            bl = false;
            DiagnosticResultStatus key$iv$iv = it.getStatus();
            Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl2 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object = answer$iv$iv$iv;
            } else {
                object = value$iv$iv$iv;
            }
            list$iv$iv = (List)object;
            list$iv$iv.add(t);
        }
        Map $this$map$iv = destination$iv$iv;
        boolean $i$f$map = false;
        $this$groupByTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList($this$map$iv.size());
        boolean $i$f$mapTo = false;
        for (Map.Entry entry : $this$mapTo$iv$iv.entrySet()) {
            list$iv$iv = entry;
            Object object = destination$iv$iv;
            bl = false;
            object.add(((DiagnosticResultStatus)it.getKey()).name() + ":" + ((List)it.getValue()).size());
        }
        String breakdown2 = CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), null, null, null, (int)0, null, (Function1)logDiagnosticInfo.breakdown.3.INSTANCE, (int)31, null);
        this.logger.debug("[Diagnostics][" + this.getName() + "] Results Breakdown {" + breakdown2 + "}");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule$Companion;", "", "()V", "DIAGNOSTIC_RULE_FEATURE_FLAG", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

