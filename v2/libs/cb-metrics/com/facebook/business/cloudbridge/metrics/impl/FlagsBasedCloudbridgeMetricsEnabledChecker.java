/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.StateFlow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig;
import com.facebook.business.cloudbridge.metrics.impl.AllowDenyPrefixListChecker;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.FlagsBasedCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.FlagsBasedCloudbridgeMetricsEnabledChecker$Companion$createAsync$;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/FlagsBasedCloudbridgeMetricsEnabledChecker;", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsEnabledChecker;", "controlListsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/facebook/business/cloudbridge/metrics/impl/AllowDenyPrefixListChecker;", "(Lkotlinx/coroutines/flow/StateFlow;)V", "isEnabled", "", "name", "", "defaultEnabled", "Companion", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class FlagsBasedCloudbridgeMetricsEnabledChecker
implements CloudbridgeMetricsEnabledChecker {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final StateFlow<AllowDenyPrefixListChecker> controlListsFlow;
    @NotNull
    private static final String METRIC_FLAG_SET_NAME = "cloudbridge_metrics";
    @NotNull
    private static final String ALLOW_LIST_PROPERTY = "allow";
    @NotNull
    private static final String DENY_LIST_PROPERTY = "deny";
    @NotNull
    private static final String ALLOW_PREFIX_LIST_PROPERTY = "allow_prefix";
    @NotNull
    private static final String DENY_PREFIX_LIST_PROPERTY = "deny_prefix";

    public FlagsBasedCloudbridgeMetricsEnabledChecker(@NotNull StateFlow<AllowDenyPrefixListChecker> controlListsFlow) {
        Intrinsics.checkNotNullParameter(controlListsFlow, (String)"controlListsFlow");
        this.controlListsFlow = controlListsFlow;
    }

    @Override
    public boolean isEnabled(@NotNull String name, boolean defaultEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return ((AllowDenyPrefixListChecker)this.controlListsFlow.getValue()).isAllowed(name, defaultEnabled);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/FlagsBasedCloudbridgeMetricsEnabledChecker$Companion;", "", "()V", "ALLOW_LIST_PROPERTY", "", "ALLOW_PREFIX_LIST_PROPERTY", "DENY_LIST_PROPERTY", "DENY_PREFIX_LIST_PROPERTY", "METRIC_FLAG_SET_NAME", "createAsync", "Lcom/facebook/business/cloudbridge/metrics/impl/FlagsBasedCloudbridgeMetricsEnabledChecker;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nFlagsBasedCloudbridgeMetricsEnabledChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlagsBasedCloudbridgeMetricsEnabledChecker.kt\ncom/facebook/business/cloudbridge/metrics/impl/FlagsBasedCloudbridgeMetricsEnabledChecker$Companion\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,78:1\n53#2:79\n55#2:83\n50#3:80\n55#3:82\n106#4:81\n*S KotlinDebug\n*F\n+ 1 FlagsBasedCloudbridgeMetricsEnabledChecker.kt\ncom/facebook/business/cloudbridge/metrics/impl/FlagsBasedCloudbridgeMetricsEnabledChecker$Companion\n*L\n54#1:79\n54#1:83\n54#1:80\n54#1:82\n54#1:81\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public final Object createAsync(@NotNull ConfigAccessor var1_1, @NotNull CloudBridgeScopes var2_2, @NotNull Continuation<? super FlagsBasedCloudbridgeMetricsEnabledChecker> $completion) {
            if (!($completion instanceof createAsync.1)) ** GOTO lbl-1000
            var11_4 = $completion;
            if ((var11_4.label & -2147483648) != 0) {
                var11_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ Companion this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.createAsync(null, null, (Continuation<? super FlagsBasedCloudbridgeMetricsEnabledChecker>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = scopes;
                    $continuation.label = 1;
                    v0 = configAccessor.watchConfigState(Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfig.class), (Continuation)$continuation);
                    if (v0 == var12_6) {
                        return var12_6;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    scopes = (CloudBridgeScopes)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    $this$map$iv = (Flow)v0;
                    $i$f$map = false;
                    $this$unsafeTransform$iv$iv = $this$map$iv;
                    $i$f$unsafeTransform = false;
                    $i$f$unsafeFlow = false;
                    $continuation.L$0 = null;
                    $continuation.label = 2;
                    v1 = FlowKt.stateIn((Flow)((Flow)new Flow<AllowDenyPrefixListChecker>($this$unsafeTransform$iv$iv){
                        final /* synthetic */ Flow $this_unsafeTransform$inlined;
                        {
                            this.$this_unsafeTransform$inlined = flow;
                        }

                        @Nullable
                        public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                            Continuation continuation = $completion;
                            FlowCollector $this$unsafeTransform_u24lambda_u240 = collector;
                            boolean bl = false;
                            Object object = this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                final /* synthetic */ FlowCollector $this_unsafeFlow;
                                {
                                    this.$this_unsafeFlow = $receiver;
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                @Nullable
                                public final Object emit(Object var1_1, @NotNull Continuation $completion) {
                                    if (!($completion instanceof Companion$createAsync$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            Object L$0;
                                            final /* synthetic */ Companion$createAsync$$inlined$map$1$2 this$0;
                                            {
                                                this.this$0 = this$0;
                                                super($completion);
                                            }

                                            @Nullable
                                            public final Object invokeSuspend(@NotNull Object $result) {
                                                this.result = $result;
                                                this.label |= Integer.MIN_VALUE;
                                                return this.this$0.emit(null, (Continuation)this);
                                            }
                                        };
                                    }
                                    $result = $continuation.result;
                                    var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch ($continuation.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            var6_6 = value;
                                            $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                                            $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                            var9_10 = $this$map_u24lambda_u245;
                                            (Continuation)$continuation;
                                            config = (StorageComponentFeatureConfig)value;
                                            $i$a$-map-FlagsBasedCloudbridgeMetricsEnabledChecker$Companion$createAsync$flow$1 = false;
                                            var12_13 = (FeatureProperties)config.getRolloutComponentFeatures().getEnabledComponentFeatureConfigs().get("cloudbridge_metrics");
                                            featureProperties = var12_13 != null && (var13_14 = var12_13.getFeatureProperties()) != null ? var13_14 : MapsKt.emptyMap();
                                            v0 = (String)featureProperties.get("allow");
                                            if (v0 == null || (v0 = StringsKt.split$default((CharSequence)((CharSequence)v0), (String[])(var15_16 = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null || (v0 = CollectionsKt.toSet((Iterable)((Iterable)v0))) == null) {
                                                v0 = allowList = SetsKt.emptySet();
                                            }
                                            if ((v1 = (String)featureProperties.get("deny")) == null || (v1 = StringsKt.split$default((CharSequence)((CharSequence)v1), (String[])(var16_17 = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null || (v1 = CollectionsKt.toSet((Iterable)((Iterable)v1))) == null) {
                                                v1 = denyList = SetsKt.emptySet();
                                            }
                                            if ((v2 = (String)featureProperties.get("allow_prefix")) == null || (v2 = StringsKt.split$default((CharSequence)((CharSequence)v2), (String[])(var17_18 = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null) {
                                                v2 = allowedPrefixes = CollectionsKt.emptyList();
                                            }
                                            if ((v3 = (String)featureProperties.get("deny_prefix")) == null || (v3 = StringsKt.split$default((CharSequence)((CharSequence)v3), (String[])(var19_20 = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null) {
                                                v3 = CollectionsKt.emptyList();
                                            }
                                            deniedPrefixes = v3;
                                            $continuation.label = 1;
                                            v4 = var9_10.emit((Object)new AllowDenyPrefixListChecker((Set<String>)allowList, (Set<String>)denyList, (List<String>)allowedPrefixes, (List<String>)deniedPrefixes), (Continuation)$continuation);
                                            if (v4 == var5_5) {
                                                return var5_5;
                                            }
                                            ** GOTO lbl41
                                        }
                                        case 1: {
                                            $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v4 = $result;
lbl41:
                                            // 2 sources

                                            return Unit.INSTANCE;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            }, $completion);
                            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return object;
                            }
                            return Unit.INSTANCE;
                        }
                    }), (CoroutineScope)scopes.newScope("CloudbridgeMetricsEnabledChecker"), (Continuation)$continuation);
                    if (v1 == var12_6) {
                        return var12_6;
                    }
                    ** GOTO lbl38
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl38:
                    // 2 sources

                    flow = (StateFlow)v1;
                    return new FlagsBasedCloudbridgeMetricsEnabledChecker((StateFlow<AllowDenyPrefixListChecker>)flow);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

