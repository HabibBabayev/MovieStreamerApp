package com.example.moviestreamerapp.repository
import android.R.attr.phoneNumber
import android.util.Log
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.model.Genders
import com.example.moviestreamerapp.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AppRepository @Inject constructor(
    val auth: FirebaseAuth,
    val db: FirebaseFirestore
) {

    fun createUser(email: String,
                   password: String,
                  ): Flow<Resource<String>> = flow{
        emit(Resource.Loading)


        try {
         val result= auth.createUserWithEmailAndPassword(email,password).await()
            val user=result.user
            result.user?.reload()?.await()
            user?.sendEmailVerification()?.await()
                emit(Resource.Success(user!!.uid))




        } catch (e: Exception){
            Log.e("firebase",e.message.toString())
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
    fun login(email: String,password: String): Flow<Resource<Unit>> =flow {
        emit(Resource.Loading)

        try {
           val response= auth.signInWithEmailAndPassword(email,password).await()
           emit(Resource.Success(Unit))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun createProfile(profile: UserProfile):Flow<Resource<Unit>> =flow{
        emit(Resource.Loading)
        val dbUser=auth.currentUser
        try {
            db.collection("user")
                .document(dbUser!!.uid)
                .set(profile)
                .await()
            emit(Resource.Success(Unit))

        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
}