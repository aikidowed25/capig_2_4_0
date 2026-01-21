/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.testEvent;

import com.facebook.business.cloudbridge.testEvent.TestEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nH&J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\rJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H&J*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/testEvent/TestEventService;", "", "getTestEvents", "", "Lcom/facebook/business/cloudbridge/testEvent/TestEvent;", "tenantId", "", "dataSourceId", "sessionCode", "lookbackSeconds", "", "isSessionActive", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putTestEvent", "", "testEvent", "startOrExtendSession", "enableForSeconds", "terminateSession", "signals.cloudbridge.v2.services.cb-test-event-api.jar-java17"})
public interface TestEventService {
    @Nullable
    public Object isSessionActive(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super Boolean> var4);

    public void startOrExtendSession(@NotNull String var1, @NotNull String var2, @NotNull String var3, long var4);

    public void terminateSession(@NotNull String var1, @NotNull String var2);

    @NotNull
    public List<TestEvent> getTestEvents(@NotNull String var1, @NotNull String var2, @NotNull String var3, long var4);

    public void putTestEvent(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull TestEvent var4);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ void startOrExtendSession$default(TestEventService testEventService, String string, String string2, String string3, long l, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startOrExtendSession");
            }
            if ((n & 8) != 0) {
                l = 1200L;
            }
            testEventService.startOrExtendSession(string, string2, string3, l);
        }

        public static /* synthetic */ List getTestEvents$default(TestEventService testEventService, String string, String string2, String string3, long l, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTestEvents");
            }
            if ((n & 8) != 0) {
                l = 3600L;
            }
            return testEventService.getTestEvents(string, string2, string3, l);
        }
    }
}

