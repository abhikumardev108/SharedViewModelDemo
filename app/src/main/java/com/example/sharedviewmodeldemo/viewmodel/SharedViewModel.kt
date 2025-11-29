package com.example.sharedviewmodeldemo.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.sharedviewmodeldemo.model.UserData



class SharedViewModel : ViewModel() {


    private val _userData = MutableLiveData<UserData>()   // mutable version
    val userData: LiveData<UserData> = _userData       // UI observes this data only.




    fun saveUserDetails(
        name: String? = null,
        age: String? = null,
        dob: String? = null,
        address: String? = null,
        phone: String? = null
    ) {
        val current = _userData.value ?: UserData()
        _userData.value = current.copy(
            name = name ?: current.name,
            age = age ?: current.age,
            dob = dob ?: current.dob,
            address = address ?: current.address,
            phone = phone ?: current.phone
        )
    }




//    fun saveNameAndAge(name: String, age: String) {
//        val updatedUserData = _userData.value ?: UserData()
//        _userData.value = updatedUserData.copy(name = name, age = age)
//
//
//        Log.d("TASDFGHJ", "name and age : ${_userData.value}")
//    }
//
//
//
//    fun saveDobAddressAndPhone(dob: String, address: String, phone: String) {
//        val updatedUserData = _userData.value ?: UserData()
//        _userData.value = updatedUserData.copy(dob = dob, address = address, phone = phone)
//
//        Log.d("SECONDTAG", "dob address and phone :  : ${_userData.value}")
//
//    }


}


//    fun showFullDetails(dob: String, address: String, phone: String) {
//
//        viewModelScope.launch {
//            _userDetails.postValue(UserDetails(dob = dob, address = address, phone = phone))
//
//            Log.d("TAGG", "dob and address and phone : $dob $address $phone")
//        }
//    }
//}


//    suspend fun showDataOnScreen(name: String, age: String) {
//        delay(1000)
//        _userData.value = UserData(name = name, age = age)
//    }


