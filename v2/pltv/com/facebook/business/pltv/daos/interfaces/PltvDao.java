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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00a6@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/pltv/daos/interfaces/PltvDao;", "", "getMatchedEvents", "", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPltvAmounts", "", "pltvAmount", "Lcom/facebook/business/pltv/vos/PltvAmount;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPltvEvents", "pltvEvent", "Lcom/facebook/business/pltv/vos/PltvEvent;", "signals.cloudbridge.v2.pltv.jar-java17"})
public interface PltvDao {
    @Nullable
    public Object insertPltvEvents(@NotNull List<PltvEvent> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object insertPltvAmounts(@NotNull List<PltvAmount> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getMatchedEvents(@NotNull Continuation<? super List<PltvAppendValueEvent>> var1);
}

