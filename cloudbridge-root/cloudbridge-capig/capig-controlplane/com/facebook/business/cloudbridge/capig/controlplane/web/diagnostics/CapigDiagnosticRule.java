/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticRule;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0086@\u00a2\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u00a6@\u00a2\u0006\u0002\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticRule;", "T", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "name", "", "getName", "()Ljava/lang/String;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "logDiagnosticInfo", "", "results", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "run", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runImpl", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigDiagnosticRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigDiagnosticRule.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,41:1\n1485#2:42\n1510#2,3:43\n1513#2,3:53\n381#3,7:46\n126#4:56\n153#4,3:57\n*S KotlinDebug\n*F\n+ 1 CapigDiagnosticRule.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticRule\n*L\n35#1:42\n35#1:43,3\n35#1:53,3\n35#1:46,7\n36#1:56\n36#1:57,3\n*E\n"})
public abstract class CapigDiagnosticRule<T> {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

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
    protected abstract NotificationSubjectType getSubjectType();

    @NotNull
    protected abstract NotificationSeverity getSeverity();

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object run(@NotNull Tenant var1_1, @NotNull List<? extends T> var2_2, @NotNull Continuation<? super List<CapigDiagnosticResult>> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDiagnosticRule<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run(null, null, (Continuation<List<CapigDiagnosticResult>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.runImpl((Tenant)tenant, (List<? extends T>)subjects, (Continuation<? super List<CapigDiagnosticResult>>)((Continuation<List<CapigDiagnosticResult>>)$continuation));
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CapigDiagnosticRule)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                results = (List)v0;
                this.logDiagnosticInfo(results);
                return results;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public abstract Object runImpl(@NotNull Tenant var1, @NotNull List<? extends T> var2, @NotNull Continuation<? super List<CapigDiagnosticResult>> var3);

    /*
     * WARNING - void declaration
     */
    private final void logDiagnosticInfo(List<CapigDiagnosticResult> results) {
        void $this$mapTo$iv$iv;
        Object list$iv$iv;
        boolean bl;
        CapigDiagnosticResult it;
        Map $this$groupByTo$iv$iv;
        Iterable $this$groupBy$iv = results;
        boolean $i$f$groupBy = false;
        Iterable iterable = $this$groupBy$iv;
        Object destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        Iterator<Object> iterator = $this$groupByTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            Object object;
            Object t = iterator.next();
            it = (CapigDiagnosticResult)((Object)t);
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
}

