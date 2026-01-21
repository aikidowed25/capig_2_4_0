/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyAsync
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyStateFlowKt
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.flags.FlagSetImpl
 *  com.facebook.business.cloudbridge.flags.NoopFlagSet
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeaturePropertiesDevOverride
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfigDevOverride
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KProperty
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.StateFlow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.flags.impl;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.LazyAsync;
import com.facebook.business.cloudbridge.commons.coroutine.LazyStateFlowKt;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.flags.FlagSetImpl;
import com.facebook.business.cloudbridge.flags.NoopFlagSet;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags$features$2$invokeSuspend$;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags$watch$;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeaturePropertiesDevOverride;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfigDevOverride;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0096@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0013R3\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/flags/impl/ConfigBasedCloudbridgeFlags;", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "features", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlagSet;", "getFeatures", "()Lkotlinx/coroutines/Deferred;", "features$delegate", "Lcom/facebook/business/cloudbridge/commons/coroutine/LazyAsync;", "get", "flagSetName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watch", "Lkotlinx/coroutines/flow/Flow;", "signals.cloudbridge.v2.libs.cb-flags.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigBasedCloudbridgeFlags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigBasedCloudbridgeFlags.kt\ncom/facebook/business/cloudbridge/flags/impl/ConfigBasedCloudbridgeFlags\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,81:1\n53#2:82\n55#2:86\n50#3:83\n55#3:85\n106#4:84\n*S KotlinDebug\n*F\n+ 1 ConfigBasedCloudbridgeFlags.kt\ncom/facebook/business/cloudbridge/flags/impl/ConfigBasedCloudbridgeFlags\n*L\n78#1:82\n78#1:86\n78#1:83\n78#1:85\n78#1:84\n*E\n"})
public final class ConfigBasedCloudbridgeFlags
implements CloudbridgeFlags {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final LazyAsync features$delegate;

    @Inject
    public ConfigBasedCloudbridgeFlags(@NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.features$delegate = LazyStateFlowKt.lazyStateFlow((CloudBridgeScopes)scopes, (Function1)((Function1)new Function1<Continuation<? super Flow<? extends Map<String, ? extends CloudbridgeFlagSet>>>, Object>(configAccessor, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ ConfigAccessor $configAccessor;
            {
                this.$configAccessor = $configAccessor;
                super(1, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = this.$configAccessor.watchConfigState(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)this);
                        if (v0 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        hubConfigFlow = (StateFlow)v0;
                        this.L$0 = hubConfigFlow;
                        this.label = 2;
                        v1 = this.$configAccessor.watchConfigState(Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfig.class), (Continuation)this);
                        if (v1 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        hubConfigFlow = (StateFlow)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl24:
                        // 2 sources

                        $this$map$iv = (Flow)v1;
                        $i$f$map = false;
                        $this$unsafeTransform$iv$iv = $this$map$iv;
                        $i$f$unsafeTransform = false;
                        $i$f$unsafeFlow = false;
                        featureConfigFlow = (Flow)new Flow<Map<String, ? extends FeatureProperties>>($this$unsafeTransform$iv$iv){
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
                                        if (!($completion instanceof features$2$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                                final /* synthetic */ features$2$invokeSuspend$$inlined$map$1$2 this$0;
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
                                                it = (StorageComponentFeatureConfig)value;
                                                $i$a$-map-ConfigBasedCloudbridgeFlags$features$2$featureConfigFlow$1 = false;
                                                $continuation.label = 1;
                                                v0 = var9_10.emit((Object)it.getRolloutComponentFeatures().getEnabledComponentFeatureConfigs(), (Continuation)$continuation);
                                                if (v0 == var5_5) {
                                                    return var5_5;
                                                }
                                                ** GOTO lbl29
                                            }
                                            case 1: {
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl29:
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
                        };
                        this.L$0 = hubConfigFlow;
                        this.L$1 = featureConfigFlow;
                        this.label = 3;
                        v2 = this.$configAccessor.watchConfigState(Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfigDevOverride.class), (Continuation)this);
                        if (v2 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl44
                    }
                    case 3: {
                        featureConfigFlow = (Flow)this.L$1;
                        hubConfigFlow = (StateFlow)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl44:
                        // 2 sources

                        $this$map$iv = (Flow)v2;
                        $i$f$map = false;
                        $this$unsafeTransform$iv$iv = $this$map$iv;
                        $i$f$unsafeTransform = false;
                        $i$f$unsafeFlow = false;
                        featureOverrideFlow = (Flow)new Flow<Map<String, ? extends FeaturePropertiesDevOverride>>($this$unsafeTransform$iv$iv){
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
                                        if (!($completion instanceof features$2$invokeSuspend$$inlined$map$2$2$1)) ** GOTO lbl-1000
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
                                                final /* synthetic */ features$2$invokeSuspend$$inlined$map$2$2 this$0;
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
                                                it = (StorageComponentFeatureConfigDevOverride)value;
                                                $i$a$-map-ConfigBasedCloudbridgeFlags$features$2$featureOverrideFlow$1 = false;
                                                $continuation.label = 1;
                                                v0 = var9_10.emit((Object)it.getRolloutComponentFeatures().getEnabledComponentFeatureConfigs(), (Continuation)$continuation);
                                                if (v0 == var5_5) {
                                                    return var5_5;
                                                }
                                                ** GOTO lbl29
                                            }
                                            case 1: {
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl29:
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
                        };
                        return FlowKt.combine((Flow)((Flow)hubConfigFlow), (Flow)featureConfigFlow, (Flow)featureOverrideFlow, (Function4)((Function4)new Function4<SolutionsHubConfig, Map<String, ? extends FeatureProperties>, Map<String, ? extends FeaturePropertiesDevOverride>, Continuation<? super Map<String, ? extends CloudbridgeFlagSet>>, Object>(null){
                            int label;
                            /* synthetic */ Object L$0;
                            /* synthetic */ Object L$1;
                            /* synthetic */ Object L$2;

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        Map map2;
                                        ResultKt.throwOnFailure((Object)object);
                                        SolutionsHubConfig hubConfig = (SolutionsHubConfig)this.L$0;
                                        Map features2 = (Map)this.L$1;
                                        Map override = (Map)this.L$2;
                                        if (hubConfig.getShouldUseFeatureBasedRollouts()) {
                                            void $this$mapValuesTo$iv$iv;
                                            FlagSetImpl flagSetImpl;
                                            Map map3;
                                            K k;
                                            Object object2;
                                            void $this$mapValuesTo$iv$iv2;
                                            Map $this$mapValues$iv = features2;
                                            boolean $i$f$mapValues = false;
                                            Map map4 = $this$mapValues$iv;
                                            Map destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                                            boolean $i$f$mapValuesTo = false;
                                            Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv2.entrySet();
                                            boolean $i$f$associateByTo = false;
                                            for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                                                void it;
                                                void it$iv$iv;
                                                Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                                                object2 = destination$iv$iv;
                                                boolean bl = false;
                                                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                                                k = it$iv$iv.getKey();
                                                map3 = object2;
                                                boolean bl2 = false;
                                                flagSetImpl = new FlagSetImpl(((FeatureProperties)it.getValue()).getFeatureProperties());
                                                map3.put(k, flagSetImpl);
                                            }
                                            Map featureValues = destination$iv$iv;
                                            Map $this$mapValues$iv2 = override;
                                            boolean $i$f$mapValues2 = false;
                                            destination$iv$iv = $this$mapValues$iv2;
                                            Map destination$iv$iv2 = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv2.size()));
                                            boolean $i$f$mapValuesTo2 = false;
                                            Iterable $this$associateByTo$iv$iv$iv2 = $this$mapValuesTo$iv$iv.entrySet();
                                            boolean $i$f$associateByTo2 = false;
                                            for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv2) {
                                                void it;
                                                void it$iv$iv;
                                                object2 = (Map.Entry)element$iv$iv$iv;
                                                Map map5 = destination$iv$iv2;
                                                boolean bl = false;
                                                Map.Entry bl2 = (Map.Entry)element$iv$iv$iv;
                                                k = it$iv$iv.getKey();
                                                map3 = map5;
                                                boolean bl3 = false;
                                                flagSetImpl = new FlagSetImpl(((FeaturePropertiesDevOverride)it.getValue()).getFeatureProperties());
                                                map3.put(k, flagSetImpl);
                                            }
                                            Map overrideValues = destination$iv$iv2;
                                            map2 = MapsKt.plus((Map)featureValues, (Map)overrideValues);
                                        } else {
                                            map2 = MapsKt.emptyMap();
                                        }
                                        return map2;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Object invoke(SolutionsHubConfig p1, Map<String, FeatureProperties> p2, Map<String, FeaturePropertiesDevOverride> p3, Continuation<? super Map<String, ? extends CloudbridgeFlagSet>> p4) {
                                var var5_5 = new /* invalid duplicate definition of identical inner class */;
                                var5_5.L$0 = p1;
                                var5_5.L$1 = p2;
                                var5_5.L$2 = p3;
                                return var5_5.invokeSuspend(Unit.INSTANCE);
                            }
                        }));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super Flow<? extends Map<String, ? extends CloudbridgeFlagSet>>> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Deferred<StateFlow<Map<String, CloudbridgeFlagSet>>> getFeatures() {
        return this.features$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAll(@NotNull Continuation<? super Map<String, ? extends CloudbridgeFlagSet>> $completion) {
        if (!($completion instanceof getAll.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ConfigBasedCloudbridgeFlags this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAll((Continuation<? super Map<String, ? extends CloudbridgeFlagSet>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getFeatures().await((Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return ((StateFlow)v0).getValue();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object get(@NotNull String var1_1, @NotNull Continuation<? super CloudbridgeFlagSet> $completion) {
        if (!($completion instanceof get.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigBasedCloudbridgeFlags this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.get(null, (Continuation<? super CloudbridgeFlagSet>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = flagSetName;
                $continuation.label = 1;
                v0 = this.getFeatures().await((Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                flagSetName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((v1 = (CloudbridgeFlagSet)((Map)((StateFlow)v0).getValue()).get(flagSetName)) == null) {
                    v1 = (CloudbridgeFlagSet)NoopFlagSet.INSTANCE;
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object watch(@NotNull String var1_1, @NotNull Continuation<? super Flow<? extends CloudbridgeFlagSet>> $completion) {
        if (!($completion instanceof watch.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigBasedCloudbridgeFlags this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.watch(null, (Continuation<? super Flow<? extends CloudbridgeFlagSet>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = flagSetName;
                $continuation.label = 1;
                v0 = this.getFeatures().await((Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                flagSetName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$map$iv = (Flow)v0;
                $i$f$map = false;
                $this$unsafeTransform$iv$iv = $this$map$iv;
                $i$f$unsafeTransform = false;
                $i$f$unsafeFlow = false;
                return FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<CloudbridgeFlagSet>($this$unsafeTransform$iv$iv, flagSetName){
                    final /* synthetic */ Flow $this_unsafeTransform$inlined;
                    final /* synthetic */ String $flagSetName$inlined;
                    {
                        this.$this_unsafeTransform$inlined = flow;
                        this.$flagSetName$inlined = string;
                    }

                    @Nullable
                    public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                        Continuation continuation = $completion;
                        FlowCollector $this$unsafeTransform_u24lambda_u240 = collector;
                        boolean bl = false;
                        Object object = this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.$flagSetName$inlined){
                            final /* synthetic */ FlowCollector $this_unsafeFlow;
                            final /* synthetic */ String $flagSetName$inlined;
                            {
                                this.$this_unsafeFlow = $receiver;
                                this.$flagSetName$inlined = string;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public final Object emit(Object var1_1, @NotNull Continuation $completion) {
                                if (!($completion instanceof watch$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        final /* synthetic */ watch$$inlined$map$1$2 this$0;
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
                                        it = (Map)value;
                                        $i$a$-map-ConfigBasedCloudbridgeFlags$watch$2 = false;
                                        v0 = (CloudbridgeFlagSet)it.get(this.$flagSetName$inlined);
                                        if (v0 == null) {
                                            v0 = (CloudbridgeFlagSet)NoopFlagSet.INSTANCE;
                                        }
                                        $continuation.label = 1;
                                        v1 = var9_10.emit((Object)v0, (Continuation)$continuation);
                                        if (v1 == var5_5) {
                                            return var5_5;
                                        }
                                        ** GOTO lbl32
                                    }
                                    case 1: {
                                        $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl32:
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
                }));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(ConfigBasedCloudbridgeFlags.class, "features", "getFeatures()Lkotlinx/coroutines/Deferred;", 0)))};
        $$delegatedProperties = kPropertyArray;
    }
}

