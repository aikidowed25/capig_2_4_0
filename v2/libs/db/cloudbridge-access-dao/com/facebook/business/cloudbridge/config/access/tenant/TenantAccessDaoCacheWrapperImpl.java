/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyAsync
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyAsyncKt
 *  com.facebook.business.cloudbridge.config.access.core.TenantConfigKey
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  io.vertx.core.json.Json
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KProperty
 *  kotlinx.coroutines.Deferred
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.tenant;

import com.facebook.business.cloudbridge.commons.coroutine.LazyAsync;
import com.facebook.business.cloudbridge.commons.coroutine.LazyAsyncKt;
import com.facebook.business.cloudbridge.config.access.core.TenantConfigKey;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantValue;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import io.vertx.core.json.Json;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0082@\u00a2\u0006\u0002\u0010\u0016R-\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoCacheWrapperImpl;", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "cache", "Lkotlinx/coroutines/Deferred;", "Ljava/util/concurrent/ConcurrentMap;", "", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "getCache", "()Lkotlinx/coroutines/Deferred;", "cache$delegate", "Lcom/facebook/business/cloudbridge/commons/coroutine/LazyAsync;", "applyChangelog", "", "pk", "sk", "jsonValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFast", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByIdFast", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCountFast", "", "loadInitialCache", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantAccessDaoCacheWrapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantAccessDaoCacheWrapperImpl.kt\ncom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoCacheWrapperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1230#2,4:59\n*S KotlinDebug\n*F\n+ 1 TenantAccessDaoCacheWrapperImpl.kt\ncom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoCacheWrapperImpl\n*L\n26#1:59,4\n*E\n"})
public final class TenantAccessDaoCacheWrapperImpl
implements TenantDbDaoCacheWrapper {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final LazyAsync cache$delegate;
    @NotNull
    private static final String TENANT_VALUE_KEY;

    @Inject
    public TenantAccessDaoCacheWrapperImpl(@NotNull TenantDbDao tenantDbDao) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        this.tenantDbDao = tenantDbDao;
        this.cache$delegate = LazyAsyncKt.lazyAsync((Function1)((Function1)new Function1<Continuation<? super ConcurrentMap<String, Tenant>>, Object>(this, null){
            int label;
            final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
            {
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = TenantAccessDaoCacheWrapperImpl.access$loadInitialCache(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super ConcurrentMap<String, Tenant>> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Deferred<ConcurrentMap<String, Tenant>> getCache() {
        return this.cache$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    /*
     * Unable to fully structure code
     */
    private final Object loadInitialCache(Continuation<? super ConcurrentMap<String, Tenant>> $completion) {
        if (!($completion instanceof loadInitialCache.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantAccessDaoCacheWrapperImpl.access$loadInitialCache(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                map = var2_5 = new ConcurrentHashMap();
                $i$a$-also-TenantAccessDaoCacheWrapperImpl$loadInitialCache$2 = false;
                $continuation.L$0 = var2_5;
                $continuation.L$1 = map;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl27
            }
            case 1: {
                $i$a$-also-TenantAccessDaoCacheWrapperImpl$loadInitialCache$2 = false;
                map = (ConcurrentHashMap)$continuation.L$1;
                var2_5 = (ConcurrentHashMap)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                $this$associateByTo$iv = (Iterable)v0;
                $i$f$associateByTo = false;
                for (T element$iv : $this$associateByTo$iv) {
                    var9_12 = (Tenant)element$iv;
                    var10_13 = map;
                    $i$a$-associateByTo-TenantAccessDaoCacheWrapperImpl$loadInitialCache$2$1 = false;
                    var10_13.put(it.getId(), element$iv);
                }
                (Map)map;
                return var2_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getByIdFast(@NotNull String var1_1, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getByIdFast.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getByIdFast(null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tenantId;
                $continuation.label = 1;
                v0 = this.getCache().await((Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return ((ConcurrentMap)v0).get(tenantId);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAllFast(@NotNull Continuation<? super List<? extends Tenant>> $completion) {
        if (!($completion instanceof getAllFast.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllFast((Continuation<? super List<? extends Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getCache().await((Continuation)$continuation);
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

                return CollectionsKt.toList((Iterable)((ConcurrentMap)v0).values());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getCountFast(@NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof getCountFast.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCountFast((Continuation<? super Integer>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getCache().await((Continuation)$continuation);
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

                return Boxing.boxInt((int)((ConcurrentMap)v0).size());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object applyChangelog(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof applyChangelog.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantAccessDaoCacheWrapperImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.applyChangelog(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = pk;
                $continuation.L$1 = sk;
                $continuation.L$2 = jsonValue;
                $continuation.label = 1;
                v0 = this.getCache().await((Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                jsonValue = (String)$continuation.L$2;
                sk = (String)$continuation.L$1;
                pk = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                image = (ConcurrentMap)v0;
                if (TenantConfigKey.Companion.matches(pk, sk) && Intrinsics.areEqual((Object)(key = TenantConfigKey.Companion.parse(pk, sk)).getKlassKey(), (Object)TenantAccessDaoCacheWrapperImpl.TENANT_VALUE_KEY)) {
                    if (jsonValue != null) {
                        value = (TenantValue)Json.CODEC.fromString(jsonValue, TenantValue.class);
                        ((Map)image).put(key.getTenantId(), value.getTenant());
                    } else {
                        ((Map)image).remove(key.getTenantId());
                    }
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$loadInitialCache(TenantAccessDaoCacheWrapperImpl $this, Continuation $completion) {
        return $this.loadInitialCache((Continuation<? super ConcurrentMap<String, Tenant>>)$completion);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(TenantAccessDaoCacheWrapperImpl.class, "cache", "getCache()Lkotlinx/coroutines/Deferred;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        TENANT_VALUE_KEY = new TenantValue(null, 1, null).getKey();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoCacheWrapperImpl$Companion;", "", "()V", "TENANT_VALUE_KEY", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

