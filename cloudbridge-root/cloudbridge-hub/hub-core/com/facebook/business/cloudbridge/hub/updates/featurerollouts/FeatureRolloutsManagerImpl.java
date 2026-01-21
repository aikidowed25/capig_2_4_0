/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.EnabledComponentFeatureConfigs
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureConfigDownloader;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManager;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManagerImpl;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManagerImplKt;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.EnabledComponentFeatureConfigs;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureRolloutsManagerImpl;", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureRolloutsManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "configDownloader", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader;)V", "downloadAndUpdate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFeatureRolloutConfig", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FeatureRolloutsManagerImpl
implements FeatureRolloutsManager {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final FeatureConfigDownloader configDownloader;

    @Inject
    public FeatureRolloutsManagerImpl(@NotNull ConfigDao configDao, @NotNull FeatureConfigDownloader configDownloader) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)configDownloader, (String)"configDownloader");
        this.configDao = configDao;
        this.configDownloader = configDownloader;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object updateFeatureRolloutConfig(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateFeatureRolloutConfig.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FeatureRolloutsManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateFeatureRolloutConfig((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (FeatureRolloutsManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!(enabled = ((SolutionsHubConfig)v0).getShouldUseFeatureBasedRollouts())) break;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.downloadAndUpdate((Continuation<? super Unit>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        FeatureRolloutsManagerImplKt.access$getLogger$p().debug("Feature based rollouts are not enabled");
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object downloadAndUpdate(Continuation<? super Unit> $completion) {
        if (!($completion instanceof downloadAndUpdate.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FeatureRolloutsManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FeatureRolloutsManagerImpl.access$downloadAndUpdate(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDownloader.getConfig((Continuation<? super EnabledComponentFeatureConfigs>)$continuation);
                ** if (v0 != var5_4) goto lbl19
lbl18:
                // 1 sources

                return var5_4;
lbl19:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                this = (FeatureRolloutsManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                featureInfo = (EnabledComponentFeatureConfigs)v0;
                FeatureRolloutsManagerImplKt.access$getLogger$p().debug((Function0)new Function0<Object>(featureInfo){
                    final /* synthetic */ EnabledComponentFeatureConfigs $featureInfo;
                    {
                        this.$featureInfo = $featureInfo;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Downloaded feature config: " + this.$featureInfo;
                    }
                });
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfig.class), (Function1)new Function1<StorageComponentFeatureConfig, StorageComponentFeatureConfig>(featureInfo){
                    final /* synthetic */ EnabledComponentFeatureConfigs $featureInfo;
                    {
                        this.$featureInfo = $featureInfo;
                        super(1);
                    }

                    public final StorageComponentFeatureConfig invoke(StorageComponentFeatureConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return it.copy(this.$featureInfo);
                    }
                }, (Continuation)$continuation);
                ** if (v1 != var5_4) goto lbl33
lbl32:
                // 1 sources

                return var5_4;
lbl33:
                // 1 sources

                ** GOTO lbl39
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl39:
                    // 2 sources

                    FeatureRolloutsManagerImplKt.access$getLogger$p().debug("Stored the enabled component feature configuration in config dao");
                }
                catch (Exception e) {
                    FeatureRolloutsManagerImplKt.access$getLogger$p().error((Throwable)e, (Function0)downloadAndUpdate.4.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$downloadAndUpdate(FeatureRolloutsManagerImpl $this, Continuation $completion) {
        return $this.downloadAndUpdate((Continuation<? super Unit>)$completion);
    }
}

