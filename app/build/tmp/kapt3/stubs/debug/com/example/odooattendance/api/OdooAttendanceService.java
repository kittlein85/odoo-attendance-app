package com.example.odooattendance.api;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/example/odooattendance/api/OdooAttendanceService;", "", "<init>", "()V", "client", "Lcom/example/odooattendance/api/OdooApiClient;", "getCurrentEmployee", "Lcom/example/odooattendance/api/model/Employee;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIn", "Lcom/example/odooattendance/api/model/AttendanceRecord;", "employeeId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkOut", "attendanceId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentDateTime", "", "Companion", "app_debug"})
public final class OdooAttendanceService {
    @org.jetbrains.annotations.NotNull()
    private final com.example.odooattendance.api.OdooApiClient client = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.example.odooattendance.api.OdooAttendanceService instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.odooattendance.api.OdooAttendanceService.Companion Companion = null;
    
    public OdooAttendanceService() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCurrentEmployee(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.odooattendance.api.model.Employee> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object checkIn(int employeeId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.odooattendance.api.model.AttendanceRecord> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object checkOut(int employeeId, int attendanceId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.odooattendance.api.model.AttendanceRecord> $completion) {
        return null;
    }
    
    private final java.lang.String getCurrentDateTime() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/example/odooattendance/api/OdooAttendanceService$Companion;", "", "<init>", "()V", "instance", "Lcom/example/odooattendance/api/OdooAttendanceService;", "getInstance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.odooattendance.api.OdooAttendanceService getInstance() {
            return null;
        }
    }
}