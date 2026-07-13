package com.example.bloodbank

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bloodbank.databinding.ActivitySignUpBinding
import com.example.bloodbank.model.User
import com.example.bloodbank.model.UserRole
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding
    private lateinit var auth: FirebaseAuth
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        binding.btnSignUp.setOnClickListener { signUp() }
        binding.tvLogin.setOnClickListener { finish() }
    }

    private fun signUp() {
        val name = binding.etName.text.toString()
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()
        val role = if (binding.rbHospital.isChecked) UserRole.HOSPITAL else UserRole.INDIVIDUAL

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val uid = auth.currentUser?.uid ?: ""
                val user = User(uid = uid, name = name, email = email, role = role)
                
                db.collection("users").document(uid).set(user).addOnSuccessListener {
                    Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show()
                    if (role == UserRole.HOSPITAL) {
                        startActivity(Intent(this, HospitalDashboardActivity::class.java))
                    } else {
                        startActivity(Intent(this, MainActivity::class.java))
                    }
                    finishAffinity()
                }
            } else {
                Toast.makeText(this, "Signup Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
