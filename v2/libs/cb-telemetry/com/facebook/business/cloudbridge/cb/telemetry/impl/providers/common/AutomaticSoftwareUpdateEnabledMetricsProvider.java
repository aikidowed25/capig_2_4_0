/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AutomaticSoftwareUpdateEnabledMetricsProvider;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AutomaticSoftwareUpdateEnabledMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "getSubscriptionEntryForSolutionType", "Lkotlin/Pair;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class AutomaticSoftwareUpdateEnabledMetricsProvider
implements MetricsProvider {
    @NotNull
    private final AutomaticUpdateManager automaticUpdateManager;

    @Inject
    public AutomaticSoftwareUpdateEnabledMetricsProvider(@NotNull AutomaticUpdateManager automaticUpdateManager) {
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        this.automaticUpdateManager = automaticUpdateManager;
    }

    @NotNull
    public String getName() {
        return "automatic_software_updates_enabled_by_component_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticSoftwareUpdateEnabledMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_5 = new Pair[2];
                var5_6 = 0;
                var4_7 = var3_5;
                $continuation.L$0 = this;
                $continuation.L$1 = var3_5;
                $continuation.L$2 = var4_7;
                $continuation.I$0 = var5_6;
                $continuation.label = 1;
                v0 = this.getSubscriptionEntryForSolutionType(BuiltinSolutionType.CAPIG, (Continuation<? super Pair<String, Boolean>>)$continuation);
                if (v0 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl31
            }
            case 1: {
                var5_6 = $continuation.I$0;
                var4_7 = (Pair[])$continuation.L$2;
                var3_5 = (Pair[])$continuation.L$1;
                this = (AutomaticSoftwareUpdateEnabledMetricsProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                var6_8 = v0;
                var4_7[var5_6] = var6_8;
                var5_6 = 1;
                var4_7 = var3_5;
                $continuation.L$0 = var3_5;
                $continuation.L$1 = var4_7;
                $continuation.L$2 = null;
                $continuation.I$0 = var5_6;
                $continuation.label = 2;
                v1 = this.getSubscriptionEntryForSolutionType(BuiltinSolutionType.FSH, (Continuation<? super Pair<String, Boolean>>)$continuation);
                if (v1 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl50
            }
            case 2: {
                var5_6 = $continuation.I$0;
                var4_7 = (Pair[])$continuation.L$1;
                var3_5 = (Pair[])$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                var6_8 = v1;
                var4_7[var5_6] = var6_8;
                metric = MapsKt.mutableMapOf((Pair[])var3_5);
                v2 = JsonObject.of((String)"automatic_software_updates_enabled_by_component", (Object)metric);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"of(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSubscriptionEntryForSolutionType(BuiltinSolutionType var1_1, Continuation<? super Pair<String, Boolean>> $completion) {
        if (!($completion instanceof getSubscriptionEntryForSolutionType.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticSoftwareUpdateEnabledMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticSoftwareUpdateEnabledMetricsProvider.access$getSubscriptionEntryForSolutionType(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = solutionType.toString();
                $continuation.L$0 = var3_6;
                $continuation.label = 1;
                v0 = this.automaticUpdateManager.isAutomaticUpdateEnabled((BuiltinSolutionType)solutionType, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_6 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return TuplesKt.to((Object)var3_6, (Object)v0);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getSubscriptionEntryForSolutionType(AutomaticSoftwareUpdateEnabledMetricsProvider $this, BuiltinSolutionType solutionType, Continuation $completion) {
        return $this.getSubscriptionEntryForSolutionType(solutionType, (Continuation<? super Pair<String, Boolean>>)$completion);
    }
}

