/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pltv.daos.interfaces;

import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvAppendValueEvent;
import com.facebook.business.pltv.vos.PltvEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u001c\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "", "matchPltvAppendValueEvents", "", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupPltvInfrastructure", "", "storeAcquisitionEvents", "events", "Lcom/facebook/business/pltv/vos/PltvEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storePltvAmounts", "amounts", "Lcom/facebook/business/pltv/vos/PltvAmount;", "signals.cloudbridge.v2.pltv.jar-java17"})
public interface PltvService {
    @Nullable
    public Object setupPltvInfrastructure(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object storeAcquisitionEvents(@NotNull List<PltvEvent> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object storePltvAmounts(@NotNull List<PltvAmount> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object matchPltvAppendValueEvents(@NotNull Continuation<? super List<PltvAppendValueEvent>> var1);
}

