/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterSecretService;", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "encryptionService", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;)V", "createOrReplaceSecret", "", "name", "", "secret", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecretValue", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSecretAvailable", "", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDbClusterSecretService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DbClusterSecretService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterSecretService\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n462#2:34\n412#2:35\n462#2:40\n412#2:41\n1246#3,4:36\n1246#3,4:42\n*S KotlinDebug\n*F\n+ 1 DbClusterSecretService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterSecretService\n*L\n16#1:34\n16#1:35\n29#1:40\n29#1:41\n16#1:36,4\n29#1:42,4\n*E\n"})
public class DbClusterSecretService
implements ClusterSecretService {
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final ClusterEncryptionService encryptionService;

    @Inject
    public DbClusterSecretService(@NotNull ClusterDataService clusterDataService, @NotNull ClusterEncryptionService encryptionService) {
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)encryptionService, (String)"encryptionService");
        this.clusterDataService = clusterDataService;
        this.encryptionService = encryptionService;
    }

    @Nullable
    public Object getSecret(@NotNull String name, @NotNull Continuation<? super Map<String, String>> $completion) {
        return DbClusterSecretService.getSecret$suspendImpl(this, name, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getSecret$suspendImpl(DbClusterSecretService var0, String var1_1, Continuation<? super Map<String, String>> $completion) {
        if (!($completion instanceof getSecret.1)) ** GOTO lbl-1000
        var22_3 = $completion;
        if ((var22_3.label & -2147483648) != 0) {
            var22_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ DbClusterSecretService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbClusterSecretService.getSecret$suspendImpl(this.this$0, null, (Continuation<? super Map<String, String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var23_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = $this;
                $continuation.label = 1;
                v0 = $this.clusterDataService.getDataEntry((String)name, (Continuation)$continuation);
                if (v0 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                $this = (DbClusterSecretService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$mapValues$iv = values = (Map)v0;
                $i$f$mapValues = false;
                var6_9 = $this$mapValues$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                $i$f$mapValuesTo = false;
                $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                $i$f$associateByTo = false;
                var11_14 = $this$associateByTo$iv$iv$iv.iterator();
lbl30:
                // 2 sources

                while (var11_14.hasNext()) {
                    element$iv$iv$iv = var11_14.next();
                    var13_16 = (Map.Entry)element$iv$iv$iv;
                    var14_17 = destination$iv$iv;
                    $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                    var16_19 = (Map.Entry)element$iv$iv$iv;
                    var19_22 = it$iv$iv.getKey();
                    var18_21 = var14_17;
                    $i$a$-mapValues-DbClusterSecretService$getSecret$2 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var11_14;
                    $continuation.L$3 = var18_21;
                    $continuation.L$4 = var19_22;
                    $continuation.label = 2;
                    v1 = $this.encryptionService.decrypt((String)it.getValue(), (Continuation<? super String>)$continuation);
                    if (v1 == var23_5) {
                        return var23_5;
                    }
                    ** GOTO lbl62
                }
                break;
            }
            case 2: {
                $i$f$mapValues = false;
                $i$f$mapValuesTo = false;
                $i$f$associateByTo = false;
                $i$a$-mapValues-DbClusterSecretService$getSecret$2 = false;
                var19_22 = $continuation.L$4;
                var18_21 = (Map)$continuation.L$3;
                var11_14 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Map)$continuation.L$1;
                $this = (DbClusterSecretService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl62:
                // 2 sources

                var20_23 = (String)v1;
                var18_21.put(var19_22, var20_23);
                ** GOTO lbl30
            }
        }
        return destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getSecretValue(@NotNull String name, @NotNull String key, @NotNull Continuation<? super String> $completion) {
        return DbClusterSecretService.getSecretValue$suspendImpl(this, name, key, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getSecretValue$suspendImpl(DbClusterSecretService var0, String var1_1, String var2_2, Continuation<? super String> $completion) {
        if (!($completion instanceof getSecretValue.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DbClusterSecretService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbClusterSecretService.getSecretValue$suspendImpl(this.this$0, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = $this;
                $continuation.label = 1;
                v0 = $this.clusterDataService.getDataValue((String)name, (String)key, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                $this = (DbClusterSecretService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                value = (String)v0;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = $this.encryptionService.decrypt(value, (Continuation<? super String>)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object isSecretAvailable(@NotNull String name, @NotNull Continuation<? super Boolean> $completion) {
        return this.clusterDataService.isDataEntryAvailable(name, $completion);
    }

    @Nullable
    public Object createOrReplaceSecret(@NotNull String name, @NotNull Map<String, String> secret, @NotNull Continuation<? super Unit> $completion) {
        return DbClusterSecretService.createOrReplaceSecret$suspendImpl(this, name, secret, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object createOrReplaceSecret$suspendImpl(DbClusterSecretService var0, String var1_1, Map<String, String> var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof createOrReplaceSecret.1)) ** GOTO lbl-1000
        var23_4 = $completion;
        if ((var23_4.label & -2147483648) != 0) {
            var23_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ DbClusterSecretService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DbClusterSecretService.createOrReplaceSecret$suspendImpl(this.this$0, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var24_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$mapValues$iv = secret;
                $i$f$mapValues = false;
                var7_9 = $this$mapValues$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                $i$f$mapValuesTo = false;
                $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                $i$f$associateByTo = false;
                var12_14 = $this$associateByTo$iv$iv$iv.iterator();
lbl20:
                // 2 sources

                while (var12_14.hasNext()) {
                    element$iv$iv$iv = var12_14.next();
                    var14_16 = (Map.Entry)element$iv$iv$iv;
                    var15_17 = destination$iv$iv;
                    $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                    var17_19 = (Map.Entry)element$iv$iv$iv;
                    var20_22 = it$iv$iv.getKey();
                    var19_21 = var15_17;
                    $i$a$-mapValues-DbClusterSecretService$createOrReplaceSecret$encrypted$1 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = name;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var12_14;
                    $continuation.L$4 = var19_21;
                    $continuation.L$5 = var20_22;
                    $continuation.label = 1;
                    v0 = $this.encryptionService.encrypt((String)it.getValue(), (Continuation<? super String>)$continuation);
                    if (v0 == var24_6) {
                        return var24_6;
                    }
                    ** GOTO lbl54
                }
                break;
            }
            case 1: {
                $i$f$mapValues = false;
                $i$f$mapValuesTo = false;
                $i$f$associateByTo = false;
                $i$a$-mapValues-DbClusterSecretService$createOrReplaceSecret$encrypted$1 = false;
                var20_22 = $continuation.L$5;
                var19_21 = (Map)$continuation.L$4;
                var12_14 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Map)$continuation.L$2;
                name = (String)$continuation.L$1;
                $this = (DbClusterSecretService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl54:
                // 2 sources

                var21_23 = (String)v0;
                var19_21.put(var20_22, var21_23);
                ** GOTO lbl20
            }
        }
        encrypted = destination$iv$iv;
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 2;
        v1 = $this.clusterDataService.createOrReplaceDataEntry(name, encrypted, (Continuation)$continuation);
        if (v1 == var24_6) {
            return var24_6;
        }
        ** GOTO lbl73
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl73:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

