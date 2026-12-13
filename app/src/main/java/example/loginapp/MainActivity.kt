package example.loginapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
        loginBtn = findViewById(R.id.loginBtn)

        loginBtn.setOnClickListener {

            val userEmail = email.text.toString()
            val userPassword = password.text.toString()

            if (userEmail.isEmpty()) {
                email.error = "Email required"
            }
            else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                email.error = "Enter valid email"
            }
            else if (userPassword.isEmpty()) {
                password.error = "Password required"
            }
            else if (userPassword.length < 6) {
                password.error = "Password must be 6 characters"
            }
            else {
                Toast.makeText(this,"Login Successful",Toast.LENGTH_SHORT).show()
            }

        }

    }
}