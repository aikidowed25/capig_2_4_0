/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.storage.daos.interfaces.StorageTableCreator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pltv.daos.impl;

import com.facebook.business.pltv.daos.PltvTables;
import com.facebook.business.pltv.daos.interfaces.PltvDao;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvAppendValueEvent;
import com.facebook.business.pltv.vos.PltvEvent;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\bH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/pltv/daos/impl/PltvServiceImpl;", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "storageTableCreator", "Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;", "pltvDao", "Lcom/facebook/business/pltv/daos/interfaces/PltvDao;", "(Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;Lcom/facebook/business/pltv/daos/interfaces/PltvDao;)V", "matchPltvAppendValueEvents", "", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupPltvInfrastructure", "", "storeAcquisitionEvents", "events", "Lcom/facebook/business/pltv/vos/PltvEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storePltvAmounts", "amounts", "Lcom/facebook/business/pltv/vos/PltvAmount;", "signals.cloudbridge.v2.pltv.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPltvServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PltvServiceImpl.kt\ncom/facebook/business/pltv/daos/impl/PltvServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1557#2:36\n1628#2,3:37\n*S KotlinDebug\n*F\n+ 1 PltvServiceImpl.kt\ncom/facebook/business/pltv/daos/impl/PltvServiceImpl\n*L\n19#1:36\n19#1:37,3\n*E\n"})
public final class PltvServiceImpl
implements PltvService {
    @NotNull
    private final StorageTableCreator storageTableCreator;
    @NotNull
    private final PltvDao pltvDao;

    @Inject
    public PltvServiceImpl(@NotNull StorageTableCreator storageTableCreator, @NotNull PltvDao pltvDao) {
        Intrinsics.checkNotNullParameter((Object)storageTableCreator, (String)"storageTableCreator");
        Intrinsics.checkNotNullParameter((Object)pltvDao, (String)"pltvDao");
        this.storageTableCreator = storageTableCreator;
        this.pltvDao = pltvDao;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public Object setupPltvInfrastructure(@NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = (Iterable)PltvTables.getEntries();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            PltvTables pltvTables = (PltvTables)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getTable());
        }
        List tables = (List)destination$iv$iv;
        Object object = this.storageTableCreator.createTables(tables, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object storeAcquisitionEvents(@NotNull List<PltvEvent> events, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.pltvDao.insertPltvEvents(events, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object storePltvAmounts(@NotNull List<PltvAmount> amounts, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.pltvDao.insertPltvAmounts(amounts, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object matchPltvAppendValueEvents(@NotNull Continuation<? super List<PltvAppendValueEvent>> $completion) {
        return this.pltvDao.getMatchedEvents($completion);
    }
}

