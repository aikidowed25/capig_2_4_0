/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareZoneIdRefresher;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareZoneIdRefreshResult;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareZoneIdRefresher;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "domainUpdater", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;)V", "refreshZoneId", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareZoneIdRefreshResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reloadZoneId", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudflareZoneIdRefresher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudflareZoneIdRefresher.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareZoneIdRefresher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class CloudflareZoneIdRefresher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DomainUpdater domainUpdater;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareZoneIdRefresher(@NotNull ConfigDao configDao, @NotNull DomainUpdater domainUpdater) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)domainUpdater, (String)"domainUpdater");
        this.configDao = configDao;
        this.domainUpdater = domainUpdater;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object refreshZoneId(@NotNull Continuation<? super CloudflareZoneIdRefreshResult> $completion) {
        if (!($completion instanceof refreshZoneId.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareZoneIdRefresher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.refreshZoneId((Continuation<? super CloudflareZoneIdRefreshResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.reloadZoneId((Continuation<? super String>)$continuation);
                ** if (v0 != var6_4) goto lbl19
lbl18:
                // 1 sources

                return var6_4;
lbl19:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                this = (CloudflareZoneIdRefresher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                zoneId = (String)v0;
                $continuation.L$0 = zoneId;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(zoneId){
                    final /* synthetic */ String $zoneId;
                    {
                        this.$zoneId = $zoneId;
                        super(1);
                    }

                    public final CloudflareConfig invoke(CloudflareConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudflareConfig.copy$default((CloudflareConfig)it, null, (String)this.$zoneId, (boolean)false, (boolean)false, null, null, (boolean)false, (boolean)false, (int)253, null);
                    }
                }, (Continuation)$continuation);
                ** if (v1 != var6_4) goto lbl32
lbl31:
                // 1 sources

                return var6_4;
lbl32:
                // 1 sources

                ** GOTO lbl39
            }
            case 2: {
                zoneId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl39:
                    // 2 sources

                    var2_5 = (updated = ((Boolean)v1).booleanValue()) != false ? new CloudflareZoneIdRefreshResult("zoneId updated", zoneId) : new CloudflareZoneIdRefreshResult("no change to zone id", zoneId);
                }
                catch (Exception e) {
                    CloudflareZoneIdRefresher.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Exception occurred while updating zone id: " + this.$e.getMessage();
                        }
                    });
                    var2_5 = new CloudflareZoneIdRefreshResult("error - " + e.getMessage(), null, 2, null);
                }
                return var2_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object reloadZoneId(Continuation<? super String> $completion) {
        if (!($completion instanceof reloadZoneId.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareZoneIdRefresher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CloudflareZoneIdRefresher.access$reloadZoneId(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareZoneIdRefresher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                domain = cloudflareConfig.getDomain();
                if (!(StringsKt.isBlank((CharSequence)token) == false)) {
                    $i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$2 = false;
                    $i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$2 = "cloudflare token not set";
                    throw new IllegalStateException($i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$2.toString());
                }
                if (!(StringsKt.isBlank((CharSequence)domain) == false)) {
                    $i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$3 = false;
                    $i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$3 = "cloudflare domain not set";
                    throw new IllegalStateException($i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$3.toString());
                }
                domainEntity = this.domainUpdater.getDomainEntity(token, domain);
                zoneId = domainEntity.getId();
                if (!(StringsKt.isBlank((CharSequence)zoneId) == false)) {
                    $i$a$-check-CloudflareZoneIdRefresher$reloadZoneId$4 = false;
                    var7_15 = "blank zoneId [" + zoneId + "]";
                    throw new IllegalStateException(var7_15.toString());
                }
                return zoneId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$reloadZoneId(CloudflareZoneIdRefresher $this, Continuation $completion) {
        return $this.reloadZoneId((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareZoneIdRefresher$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

