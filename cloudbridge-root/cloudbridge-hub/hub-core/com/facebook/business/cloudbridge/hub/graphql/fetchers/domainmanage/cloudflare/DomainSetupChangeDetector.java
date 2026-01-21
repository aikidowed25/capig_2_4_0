/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainSetupChangeDetector;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainSetupChangeDetector;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "setupDomainStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;)V", "isDomainSetupIncomplete", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSetupCompletionFlag", "", "isSetupComplete", "statusChangedToIncomplete", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainSetupChangeDetector {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final SetupDomainStatusQuery setupDomainStatusQuery;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DomainSetupChangeDetector(@NotNull ConfigDao configDao, @NotNull SetupDomainStatusQuery setupDomainStatusQuery) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)setupDomainStatusQuery, (String)"setupDomainStatusQuery");
        this.configDao = configDao;
        this.setupDomainStatusQuery = setupDomainStatusQuery;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isDomainSetupIncomplete(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isDomainSetupIncomplete.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainSetupChangeDetector this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isDomainSetupIncomplete((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DomainSetupChangeDetector)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((var4_7 = (CharSequence)(zoneId = (cloudflareConfig = (CloudflareConfig)v0).getZoneId())) == null || StringsKt.isBlank((CharSequence)var4_7) != false) {
                    return Boxing.boxBoolean((boolean)true);
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.setupDomainStatusQuery.status((Continuation<? super SetupDomainStatusTypes>)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                setupDomainStatus = (SetupDomainStatusTypes)v1;
                DomainSetupChangeDetector.logger.info((Function0)new Function0<Object>(setupDomainStatus){
                    final /* synthetic */ SetupDomainStatusTypes $setupDomainStatus;
                    {
                        this.$setupDomainStatus = $setupDomainStatus;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Domain setup status is " + this.$setupDomainStatus.name();
                    }
                });
                return Boxing.boxBoolean((boolean)(setupDomainStatus != SetupDomainStatusTypes.SUCCESS && setupDomainStatus != SetupDomainStatusTypes.STATUS_NOT_AVAILABLE));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object updateSetupCompletionFlag(boolean isSetupComplete, boolean statusChangedToIncomplete, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(isSetupComplete, statusChangedToIncomplete){
            final /* synthetic */ boolean $isSetupComplete;
            final /* synthetic */ boolean $statusChangedToIncomplete;
            {
                this.$isSetupComplete = $isSetupComplete;
                this.$statusChangedToIncomplete = $statusChangedToIncomplete;
                super(1);
            }

            public final CloudflareConfig invoke(CloudflareConfig it) {
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                return CloudflareConfig.copy$default((CloudflareConfig)it, null, null, (boolean)this.$isSetupComplete, (boolean)this.$statusChangedToIncomplete, null, null, (boolean)false, (boolean)false, (int)243, null);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainSetupChangeDetector$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

