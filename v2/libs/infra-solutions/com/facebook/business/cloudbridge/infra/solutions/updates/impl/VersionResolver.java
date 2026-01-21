/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.LoadingCache
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfig;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfigProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.LoadingCache;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0010J.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0015R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;", "", "updatePlanConfigProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfigProvider;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfigProvider;)V", "updatePlanCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig;", "getNormalizedVersion", "", "version", "getUpdatePlanConfig", "solution", "refresh", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdateVersion", "", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateVersion;", "baseVersion", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nVersionResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1187#2,2:89\n1261#2,4:91\n295#2,2:95\n*S KotlinDebug\n*F\n+ 1 VersionResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver\n*L\n63#1:89,2\n63#1:91,4\n71#1:95,2\n*E\n"})
public final class VersionResolver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UpdatePlanConfigProvider updatePlanConfigProvider;
    @NotNull
    private final AsyncLoadingCache<BuiltinSolution, UpdatePlanConfig> updatePlanCache;
    @NotNull
    public static final String EMPTY_VERSION_NUMBER = "";
    @NotNull
    private static final UpdateVersion EMPTY_UPDATE_VERSION = new UpdateVersion(null, null, 3, null);
    private static final Duration CACHE_EXPIRE_DURATION = Duration.ofHours(1L);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public VersionResolver(@NotNull UpdatePlanConfigProvider updatePlanConfigProvider) {
        Intrinsics.checkNotNullParameter((Object)updatePlanConfigProvider, (String)"updatePlanConfigProvider");
        this.updatePlanConfigProvider = updatePlanConfigProvider;
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(CACHE_EXPIRE_DURATION);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.updatePlanCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ VersionResolver this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(BuiltinSolution solution, Continuation<? super UpdatePlanConfig> $completion) {
                VersionResolver.access$getLogger$cp().info((Function0)updatePlanCache.1.INSTANCE);
                return VersionResolver.access$getUpdatePlanConfigProvider$p(this.this$0).get(solution, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUpdatePlanConfig(BuiltinSolution var1_1, boolean var2_2, Continuation<? super UpdatePlanConfig> $completion) {
        if (!($completion instanceof getUpdatePlanConfig.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ VersionResolver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return VersionResolver.access$getUpdatePlanConfig(this.this$0, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (refresh == false) ** GOTO lbl33
                var6_7 = solution;
                var5_8 = this.updatePlanCache.synchronous();
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = var5_8;
                $continuation.L$3 = var6_7;
                $continuation.label = 1;
                v0 = this.updatePlanConfigProvider.get(solution, (Continuation<? super UpdatePlanConfig>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl31
            }
            case 1: {
                var6_7 = (BuiltinSolution)$continuation.L$3;
                var5_8 = (LoadingCache)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (VersionResolver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                var7_9 = v0;
                var5_8.put((Object)var6_7, var7_9);
lbl33:
                // 2 sources

                var4_10 = this.updatePlanCache.get((Object)solution);
                Intrinsics.checkNotNullExpressionValue((Object)var4_10, (String)"get(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = FutureKt.await((CompletionStage)var4_10, (Continuation)$continuation);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"await(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getNormalizedVersion(String version) {
        return StringsKt.substringBefore$default((String)version, (char)'-', null, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getUpdateVersion(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super List<UpdateVersion>> $completion) {
        if (!($completion instanceof getUpdateVersion.1)) ** GOTO lbl-1000
        var20_5 = $completion;
        if ((var20_5.label & -2147483648) != 0) {
            var20_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ VersionResolver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUpdateVersion(null, null, false, (Continuation<? super List<UpdateVersion>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                updateVersions = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = baseVersion;
                $continuation.L$3 = updateVersions;
                $continuation.label = 1;
                v0 = this.getUpdatePlanConfig(solution, refresh != false, (Continuation<? super UpdatePlanConfig>)$continuation);
                if (v0 == var21_7) {
                    return var21_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                updateVersions = (List)$continuation.L$3;
                baseVersion = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (VersionResolver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                updatePlanConfig = (UpdatePlanConfig)v0;
                $this$associate$iv = updatePlanConfig.getUpdatePlans();
                $i$f$associate = false;
                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                var11_15 = $this$associate$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                $i$f$associateTo = false;
                var14_20 = $this$associateTo$iv$iv.iterator();
                while (var14_20.hasNext()) {
                    element$iv$iv = var14_20.next();
                    var16_23 = destination$iv$iv;
                    updatePlan = (UpdatePlanConfig.UpdatePlan)element$iv$iv;
                    $i$a$-associate-VersionResolver$getUpdateVersion$updateVersion$1 = false;
                    var17_24 = TuplesKt.to((Object)updatePlan.getBaseVersion(), (Object)updatePlan.getUpdateVersion());
                    var16_23.put(var17_24.getFirst(), var17_24.getSecond());
                }
                updateVersion = destination$iv$iv.getOrDefault(this.getNormalizedVersion(baseVersion), "");
                VersionResolver.logger.info((Function0)new Function0<Object>(solution, baseVersion, updateVersion){
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ String $baseVersion;
                    final /* synthetic */ String $updateVersion;
                    {
                        this.$solution = $solution;
                        this.$baseVersion = $baseVersion;
                        this.$updateVersion = $updateVersion;
                        super(0);
                    }

                    public final Object invoke() {
                        return "resolve update version - solution: " + this.$solution.getSolutionName() + ", base version: " + this.$baseVersion + ", update version: " + this.$updateVersion;
                    }
                });
                $this$firstOrNull$iv = updatePlanConfig.getBundleLocations();
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    bundleLocation = (UpdatePlanConfig.BundleLocation)element$iv;
                    $i$a$-firstOrNull-VersionResolver$getUpdateVersion$3 = false;
                    if (!Intrinsics.areEqual((Object)bundleLocation.getUpdateVersion(), (Object)updateVersion)) continue;
                    v1 = element$iv;
                    ** GOTO lbl57
                }
                v1 = null;
lbl57:
                // 2 sources

                var8_10 = v1;
                if (var8_10 != null) {
                    bundleLocation = var8_10;
                    $i$a$-let-VersionResolver$getUpdateVersion$4 = false;
                    Boxing.boxBoolean((boolean)updateVersions.add(new UpdateVersion(bundleLocation.getUpdateVersion(), bundleLocation.getLocation())));
                }
                VersionResolver.logger.info((Function0)new Function0<Object>(solution, (List<UpdateVersion>)updateVersions){
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ List<UpdateVersion> $updateVersions;
                    {
                        this.$solution = $solution;
                        this.$updateVersions = $updateVersions;
                        super(0);
                    }

                    public final Object invoke() {
                        return "resolve update bundle - solution: " + this.$solution.getSolutionName() + ", " + this.$updateVersions.size() + " bundles found";
                    }
                });
                return updateVersions;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getUpdateVersion$default(VersionResolver versionResolver, BuiltinSolution builtinSolution, String string, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return versionResolver.getUpdateVersion(builtinSolution, string, bl, (Continuation<? super List<UpdateVersion>>)continuation);
    }

    public static final /* synthetic */ Object access$getUpdatePlanConfig(VersionResolver $this, BuiltinSolution solution, boolean refresh, Continuation $completion) {
        return $this.getUpdatePlanConfig(solution, refresh, (Continuation<? super UpdatePlanConfig>)$completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ UpdatePlanConfigProvider access$getUpdatePlanConfigProvider$p(VersionResolver $this) {
        return $this.updatePlanConfigProvider;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "EMPTY_UPDATE_VERSION", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateVersion;", "getEMPTY_UPDATE_VERSION", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateVersion;", "EMPTY_VERSION_NUMBER", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final UpdateVersion getEMPTY_UPDATE_VERSION() {
            return EMPTY_UPDATE_VERSION;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

