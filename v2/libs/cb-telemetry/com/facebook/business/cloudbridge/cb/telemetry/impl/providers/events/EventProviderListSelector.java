/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpDebugEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.LCSEventProviderList;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventProviderListSelector;", "", "ahpEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpEventProviderList;", "ahpDebugEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpDebugEventProviderList;", "lcsEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/LCSEventProviderList;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpEventProviderList;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpDebugEventProviderList;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/LCSEventProviderList;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;)V", "getEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class EventProviderListSelector {
    @NotNull
    private final AhpEventProviderList ahpEventProviderList;
    @NotNull
    private final AhpDebugEventProviderList ahpDebugEventProviderList;
    @NotNull
    private final LCSEventProviderList lcsEventProviderList;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ClusterType clusterType;

    public EventProviderListSelector(@NotNull AhpEventProviderList ahpEventProviderList, @NotNull AhpDebugEventProviderList ahpDebugEventProviderList, @NotNull LCSEventProviderList lcsEventProviderList, @NotNull CloudbridgeFlags flags, @NotNull ClusterType clusterType) {
        Intrinsics.checkNotNullParameter((Object)ahpEventProviderList, (String)"ahpEventProviderList");
        Intrinsics.checkNotNullParameter((Object)ahpDebugEventProviderList, (String)"ahpDebugEventProviderList");
        Intrinsics.checkNotNullParameter((Object)lcsEventProviderList, (String)"lcsEventProviderList");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        this.ahpEventProviderList = ahpEventProviderList;
        this.ahpDebugEventProviderList = ahpDebugEventProviderList;
        this.lcsEventProviderList = lcsEventProviderList;
        this.flags = flags;
        this.clusterType = clusterType;
    }

    @NotNull
    public final MetricsProviderList getEventProviderList() {
        return (MetricsProviderList)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super MetricsProviderList>, Object>(this, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventProviderListSelector this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$runBlocking = (CoroutineScope)this.L$0;
                        this.L$0 = $this$runBlocking;
                        this.label = 1;
                        v0 = EventProviderListSelector.access$getFlags$p(this.this$0).get("telemetry", (Continuation)this);
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$runBlocking = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        if ((v1 = ((CloudbridgeFlagSet)v0).getString("capig_telemetry_level")) == null) {
                            v1 = "info";
                        }
                        telemetryLevel = v1;
                        this.L$0 = $this$runBlocking;
                        this.L$1 = telemetryLevel;
                        this.label = 2;
                        v2 = EventProviderListSelector.access$getFlags$p(this.this$0).get("telemetry", (Continuation)this);
                        if (v2 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl31
                    }
                    case 2: {
                        telemetryLevel = (String)this.L$1;
                        $this$runBlocking = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl31:
                        // 2 sources

                        v3 = ((CloudbridgeFlagSet)v2).getBool("disable_metrics_query");
                        v4 = disableMetricsQuery = v3 != null ? v3 : false;
                        if (EventProviderListSelector.access$getClusterType$p(this.this$0) == ClusterType.AWS_APPRUNNER && disableMetricsQuery) {
                            return EventProviderListSelector.access$getLcsEventProviderList$p(this.this$0);
                        }
                        if (Intrinsics.areEqual((Object)telemetryLevel, (Object)"debug")) {
                            return EventProviderListSelector.access$getAhpDebugEventProviderList$p(this.this$0);
                        }
                        var5_6 = $this$runBlocking;
                        var6_7 = this.this$0;
                        $i$a$-run-EventProviderListSelector$getEventProviderList$1$1 = false;
                        return EventProviderListSelector.access$getAhpEventProviderList$p(var6_7);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super MetricsProviderList> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public static final /* synthetic */ CloudbridgeFlags access$getFlags$p(EventProviderListSelector $this) {
        return $this.flags;
    }

    public static final /* synthetic */ ClusterType access$getClusterType$p(EventProviderListSelector $this) {
        return $this.clusterType;
    }

    public static final /* synthetic */ LCSEventProviderList access$getLcsEventProviderList$p(EventProviderListSelector $this) {
        return $this.lcsEventProviderList;
    }

    public static final /* synthetic */ AhpDebugEventProviderList access$getAhpDebugEventProviderList$p(EventProviderListSelector $this) {
        return $this.ahpDebugEventProviderList;
    }

    public static final /* synthetic */ AhpEventProviderList access$getAhpEventProviderList$p(EventProviderListSelector $this) {
        return $this.ahpEventProviderList;
    }
}

