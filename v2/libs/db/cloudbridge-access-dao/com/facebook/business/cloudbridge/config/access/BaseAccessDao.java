/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.DbDao
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access;

import com.facebook.business.cloudbridge.config.access.BaseAccessDao;
import com.facebook.business.cloudbridge.dao.DbDao;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0002\u0010\u0019\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/config/access/BaseAccessDao;", "T", "Lcom/facebook/business/cloudbridge/dao/DbDao;", "()V", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFast", "getByIdFast", "key", "Ljava/io/Serializable;", "(Ljava/io/Serializable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByIds", "ids", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByIdsFast", "getTotalCount", "", "filter", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "dbObject", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBaseAccessDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAccessDao.kt\ncom/facebook/business/cloudbridge/config/access/BaseAccessDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1611#2,9:42\n1863#2:51\n1864#2:53\n1620#2:54\n1#3:52\n*S KotlinDebug\n*F\n+ 1 BaseAccessDao.kt\ncom/facebook/business/cloudbridge/config/access/BaseAccessDao\n*L\n38#1:42,9\n38#1:51\n38#1:53\n38#1:54\n38#1:52\n*E\n"})
public abstract class BaseAccessDao<T>
implements DbDao<T> {
    @Nullable
    public abstract Object getAll(@NotNull Continuation<? super List<? extends T>> var1);

    @Nullable
    public Object getAllFast(@NotNull Continuation<? super List<? extends T>> $completion) {
        return this.getAll($completion);
    }

    @Nullable
    public Object getByIdFast(@NotNull Serializable key, @NotNull Continuation<? super T> $completion) {
        return this.getById(key, $completion);
    }

    @Nullable
    public Object saveOrUpdate(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return BaseAccessDao.saveOrUpdate$suspendImpl(this, dbObject, $completion);
    }

    static /* synthetic */ <T> Object saveOrUpdate$suspendImpl(BaseAccessDao<T> $this, T dbObject, Continuation<? super Unit> $completion) {
        Object object = $this.insert(dbObject, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object update(T dbObject, @NotNull Continuation<? super Unit> $completion) {
        return BaseAccessDao.update$suspendImpl(this, dbObject, $completion);
    }

    static /* synthetic */ <T> Object update$suspendImpl(BaseAccessDao<T> $this, T dbObject, Continuation<? super Unit> $completion) {
        Object object = $this.insert(dbObject, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getByIdsFast(@NotNull Collection<? extends Serializable> ids, @NotNull Continuation<? super List<? extends T>> $completion) {
        return this.getByIds(ids, $completion);
    }

    @Nullable
    public Object getTotalCount(@Nullable String filter, @NotNull Continuation<? super Long> $completion) {
        return BaseAccessDao.getTotalCount$suspendImpl(this, filter, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ <T> Object getTotalCount$suspendImpl(BaseAccessDao<T> var0, String var1_1, Continuation<? super Long> $completion) {
        if (!($completion instanceof getTotalCount.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BaseAccessDao<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BaseAccessDao.getTotalCount$suspendImpl(this.this$0, null, (Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = $this.getAll((Continuation<List<T>>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxLong((long)((List)v0).size());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getByIds(@NotNull Collection<? extends Serializable> ids, @NotNull Continuation<? super List<? extends T>> $completion) {
        return BaseAccessDao.getByIds$suspendImpl(this, ids, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ <T> Object getByIds$suspendImpl(BaseAccessDao<T> var0, Collection<? extends Serializable> var1_1, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof getByIds.1)) ** GOTO lbl-1000
        var19_3 = $completion;
        if ((var19_3.label & -2147483648) != 0) {
            var19_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ BaseAccessDao<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BaseAccessDao.getByIds$suspendImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$mapNotNull$iv = (Iterable)ids;
                $i$f$mapNotNull = false;
                var5_8 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var10_13 = $this$forEach$iv$iv$iv.iterator();
lbl20:
                // 3 sources

                while (var10_13.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var10_13.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (Serializable)element$iv$iv;
                    $i$a$-mapNotNull-BaseAccessDao$getByIds$2 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var10_13;
                    $continuation.label = 1;
                    v0 = $this.getById(it, (Continuation)$continuation);
                    if (v0 == var20_5) {
                        return var20_5;
                    }
                    ** GOTO lbl46
                }
                break;
            }
            case 1: {
                $i$f$mapNotNull = false;
                $i$f$mapNotNullTo = false;
                $i$f$forEach = false;
                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                $i$a$-mapNotNull-BaseAccessDao$getByIds$2 = false;
                var10_13 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                $this = (BaseAccessDao)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl46:
                // 2 sources

                if (v0 == null) ** GOTO lbl20
                it$iv$iv = v0;
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv.add(it$iv$iv);
                ** GOTO lbl20
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

