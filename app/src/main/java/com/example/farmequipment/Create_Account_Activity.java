package com.example.farmequipment;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

public class Create_Account_Activity extends AppCompatActivity {

    EditText Email, Password, Phone;

    CardView sign_in_card;
    CardView sign_up_card;

    Button Create;

    FirebaseAuth mAuth;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);

        mAuth = FirebaseAuth.getInstance();

        sign_in_card = findViewById(R.id.C_sign_in_card);
        sign_up_card = findViewById(R.id.C_Sign_up_card);

        Email = findViewById(R.id.C_login_email);
        Password = findViewById(R.id.C_login_Password);
        Phone = findViewById(R.id.C_Phone_number);


        Create = findViewById(R.id.Create_Account_button);



        sign_in_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Create_Account_Activity.this, login_Activity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        Create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email,password,phone;
                email = String.valueOf(Email.getText());
                password = String.valueOf(Password.getText());
                phone = String.valueOf(Phone.getText());

                if(TextUtils.isEmpty(email)){
                    Toast.makeText(Create_Account_Activity.this, "Enter the email address", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(password)){
                    Toast.makeText(Create_Account_Activity.this, "Enter the password", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(phone)){
                    Toast.makeText(Create_Account_Activity.this, "Enter the phone number", Toast.LENGTH_SHORT).show();
                    return;
                }

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {

                                    String uid = mAuth.getCurrentUser().getUid();

                                    User user = new User(email,phone,password);

                                    FirebaseDatabase.getInstance().getReference("Users")
                                            .child(uid)
                                            .setValue(user)
                                            .addOnCompleteListener(task1 -> {
                                                if(task1.isSuccessful()) {
                                                    Toast.makeText(Create_Account_Activity.this, "Account created successfully", Toast.LENGTH_SHORT).show();
                                                }
                                                else {
                                                    Toast.makeText(Create_Account_Activity.this, "Account creation failed", Toast.LENGTH_SHORT).show();
                                                }

                                            });



                                } else {
                                    // If sign in fails, display a message to the user.

                                    Toast.makeText(Create_Account_Activity.this, "Authentication failed.",
                                            Toast.LENGTH_SHORT).show();
                                }
                            }
                        });






            }
        });




    }
}