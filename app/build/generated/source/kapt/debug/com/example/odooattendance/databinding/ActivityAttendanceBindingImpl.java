package com.example.odooattendance.databinding;
import com.example.odooattendance.R;
import com.example.odooattendance.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class ActivityAttendanceBindingImpl extends ActivityAttendanceBinding implements com.example.odooattendance.generated.callback.OnClickListener.Listener {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.toolbar, 6);
        sViewsWithIds.put(R.id.constraintLayout, 7);
        sViewsWithIds.put(R.id.cardEmployee, 8);
        sViewsWithIds.put(R.id.progressBar, 9);
    }
    // views
    @NonNull
    private final androidx.coordinatorlayout.widget.CoordinatorLayout mboundView0;
    // variables
    @Nullable
    private final android.view.View.OnClickListener mCallback1;
    // values
    // listeners
    // Inverse Binding Event Handlers

    public ActivityAttendanceBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 10, sIncludes, sViewsWithIds));
    }
    private ActivityAttendanceBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 4
            , (com.google.android.material.button.MaterialButton) bindings[5]
            , (com.google.android.material.card.MaterialCardView) bindings[8]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[7]
            , (android.widget.ProgressBar) bindings[9]
            , (androidx.appcompat.widget.Toolbar) bindings[6]
            , (android.widget.TextView) bindings[1]
            , (android.widget.TextView) bindings[2]
            , (android.widget.TextView) bindings[3]
            , (android.widget.TextView) bindings[4]
            );
        this.btnCheckInOut.setTag(null);
        this.mboundView0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) bindings[0];
        this.mboundView0.setTag(null);
        this.tvEmployeeName.setTag(null);
        this.tvLastCheckIn.setTag(null);
        this.tvLastCheckOut.setTag(null);
        this.tvWorkedHours.setTag(null);
        setRootTag(root);
        // listeners
        mCallback1 = new com.example.odooattendance.generated.callback.OnClickListener(this, 1);
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x20L;
        }
        requestRebind();
    }

    @Override
    public boolean hasPendingBindings() {
        synchronized(this) {
            if (mDirtyFlags != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean setVariable(int variableId, @Nullable Object variable)  {
        boolean variableSet = true;
        if (BR.viewModel == variableId) {
            setViewModel((com.example.odooattendance.attendance.AttendanceViewModel) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setViewModel(@Nullable com.example.odooattendance.attendance.AttendanceViewModel ViewModel) {
        this.mViewModel = ViewModel;
        synchronized(this) {
            mDirtyFlags |= 0x10L;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
            case 0 :
                return onChangeViewModelLastCheckIn((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 1 :
                return onChangeViewModelEmployee((androidx.lifecycle.LiveData<com.example.odooattendance.api.model.Employee>) object, fieldId);
            case 2 :
                return onChangeViewModelLastCheckOut((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 3 :
                return onChangeViewModelWorkedHours((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
        }
        return false;
    }
    private boolean onChangeViewModelLastCheckIn(androidx.lifecycle.LiveData<java.lang.String> ViewModelLastCheckIn, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x1L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeViewModelEmployee(androidx.lifecycle.LiveData<com.example.odooattendance.api.model.Employee> ViewModelEmployee, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x2L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeViewModelLastCheckOut(androidx.lifecycle.LiveData<java.lang.String> ViewModelLastCheckOut, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x4L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeViewModelWorkedHours(androidx.lifecycle.LiveData<java.lang.String> ViewModelWorkedHours, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x8L;
            }
            return true;
        }
        return false;
    }

    @Override
    protected void executeBindings() {
        long dirtyFlags = 0;
        synchronized(this) {
            dirtyFlags = mDirtyFlags;
            mDirtyFlags = 0;
        }
        java.lang.String viewModelIsCheckedInBtnCheckInOutAndroidStringCheckOutBtnCheckInOutAndroidStringCheckIn = null;
        java.lang.String viewModelWorkedHoursGetValue = null;
        boolean viewModelIsCheckedIn = false;
        java.lang.String tvWorkedHoursAndroidStringWorkedHoursViewModelWorkedHours = null;
        androidx.lifecycle.LiveData<java.lang.String> viewModelLastCheckIn = null;
        androidx.lifecycle.LiveData<com.example.odooattendance.api.model.Employee> viewModelEmployee = null;
        androidx.lifecycle.LiveData<java.lang.String> viewModelLastCheckOut = null;
        java.lang.String tvLastCheckOutAndroidStringLastCheckOutViewModelLastCheckOut = null;
        androidx.lifecycle.LiveData<java.lang.String> viewModelWorkedHours = null;
        java.lang.String tvLastCheckInAndroidStringLastCheckInViewModelLastCheckIn = null;
        com.example.odooattendance.api.model.Employee viewModelEmployeeGetValue = null;
        java.lang.String viewModelLastCheckOutGetValue = null;
        com.example.odooattendance.attendance.AttendanceViewModel viewModel = mViewModel;
        java.lang.String viewModelLastCheckInGetValue = null;
        java.lang.String viewModelEmployeeName = null;

        if ((dirtyFlags & 0x3fL) != 0) {


            if ((dirtyFlags & 0x30L) != 0) {

                    if (viewModel != null) {
                        // read viewModel.isCheckedIn
                        viewModelIsCheckedIn = viewModel.isCheckedIn();
                    }
                if((dirtyFlags & 0x30L) != 0) {
                    if(viewModelIsCheckedIn) {
                            dirtyFlags |= 0x80L;
                    }
                    else {
                            dirtyFlags |= 0x40L;
                    }
                }


                    // read viewModel.isCheckedIn ? @android:string/check_out : @android:string/check_in
                    viewModelIsCheckedInBtnCheckInOutAndroidStringCheckOutBtnCheckInOutAndroidStringCheckIn = ((viewModelIsCheckedIn) ? (btnCheckInOut.getResources().getString(R.string.check_out)) : (btnCheckInOut.getResources().getString(R.string.check_in)));
            }
            if ((dirtyFlags & 0x31L) != 0) {

                    if (viewModel != null) {
                        // read viewModel.lastCheckIn
                        viewModelLastCheckIn = viewModel.getLastCheckIn();
                    }
                    updateLiveDataRegistration(0, viewModelLastCheckIn);


                    if (viewModelLastCheckIn != null) {
                        // read viewModel.lastCheckIn.getValue()
                        viewModelLastCheckInGetValue = viewModelLastCheckIn.getValue();
                    }


                    // read @android:string/last_check_in
                    tvLastCheckInAndroidStringLastCheckInViewModelLastCheckIn = tvLastCheckIn.getResources().getString(R.string.last_check_in, viewModelLastCheckInGetValue);
            }
            if ((dirtyFlags & 0x32L) != 0) {

                    if (viewModel != null) {
                        // read viewModel.employee
                        viewModelEmployee = viewModel.getEmployee();
                    }
                    updateLiveDataRegistration(1, viewModelEmployee);


                    if (viewModelEmployee != null) {
                        // read viewModel.employee.getValue()
                        viewModelEmployeeGetValue = viewModelEmployee.getValue();
                    }


                    if (viewModelEmployeeGetValue != null) {
                        // read viewModel.employee.getValue().name
                        viewModelEmployeeName = viewModelEmployeeGetValue.getName();
                    }
            }
            if ((dirtyFlags & 0x34L) != 0) {

                    if (viewModel != null) {
                        // read viewModel.lastCheckOut
                        viewModelLastCheckOut = viewModel.getLastCheckOut();
                    }
                    updateLiveDataRegistration(2, viewModelLastCheckOut);


                    if (viewModelLastCheckOut != null) {
                        // read viewModel.lastCheckOut.getValue()
                        viewModelLastCheckOutGetValue = viewModelLastCheckOut.getValue();
                    }


                    // read @android:string/last_check_out
                    tvLastCheckOutAndroidStringLastCheckOutViewModelLastCheckOut = tvLastCheckOut.getResources().getString(R.string.last_check_out, viewModelLastCheckOutGetValue);
            }
            if ((dirtyFlags & 0x38L) != 0) {

                    if (viewModel != null) {
                        // read viewModel.workedHours
                        viewModelWorkedHours = viewModel.getWorkedHours();
                    }
                    updateLiveDataRegistration(3, viewModelWorkedHours);


                    if (viewModelWorkedHours != null) {
                        // read viewModel.workedHours.getValue()
                        viewModelWorkedHoursGetValue = viewModelWorkedHours.getValue();
                    }


                    // read @android:string/worked_hours
                    tvWorkedHoursAndroidStringWorkedHoursViewModelWorkedHours = tvWorkedHours.getResources().getString(R.string.worked_hours, viewModelWorkedHoursGetValue);
            }
        }
        // batch finished
        if ((dirtyFlags & 0x20L) != 0) {
            // api target 1

            this.btnCheckInOut.setOnClickListener(mCallback1);
        }
        if ((dirtyFlags & 0x30L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.btnCheckInOut, viewModelIsCheckedInBtnCheckInOutAndroidStringCheckOutBtnCheckInOutAndroidStringCheckIn);
        }
        if ((dirtyFlags & 0x32L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvEmployeeName, viewModelEmployeeName);
        }
        if ((dirtyFlags & 0x31L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvLastCheckIn, tvLastCheckInAndroidStringLastCheckInViewModelLastCheckIn);
        }
        if ((dirtyFlags & 0x34L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvLastCheckOut, tvLastCheckOutAndroidStringLastCheckOutViewModelLastCheckOut);
        }
        if ((dirtyFlags & 0x38L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvWorkedHours, tvWorkedHoursAndroidStringWorkedHoursViewModelWorkedHours);
        }
    }
    // Listener Stub Implementations
    // callback impls
    public final void _internalCallbackOnClick(int sourceId , android.view.View callbackArg_0) {
        // localize variables for thread safety
        // viewModel
        com.example.odooattendance.attendance.AttendanceViewModel viewModel = mViewModel;
        // viewModel != null
        boolean viewModelJavaLangObjectNull = false;



        viewModelJavaLangObjectNull = (viewModel) != (null);
        if (viewModelJavaLangObjectNull) {


            viewModel.onCheckInOutClick();
        }
    }
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): viewModel.lastCheckIn
        flag 1 (0x2L): viewModel.employee
        flag 2 (0x3L): viewModel.lastCheckOut
        flag 3 (0x4L): viewModel.workedHours
        flag 4 (0x5L): viewModel
        flag 5 (0x6L): null
        flag 6 (0x7L): viewModel.isCheckedIn ? @android:string/check_out : @android:string/check_in
        flag 7 (0x8L): viewModel.isCheckedIn ? @android:string/check_out : @android:string/check_in
    flag mapping end*/
    //end
}