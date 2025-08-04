package com.example.mymarketstore.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.mymarketstore.R;
import com.example.mymarketstore.models.AdminModel;
import com.example.mymarketstore.models.UserModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class RegistrationAdminActivity extends AppCompatActivity {

    FirebaseAuth auth;

    FirebaseDatabase database;
    Button btnGuardarDatos;
    EditText aAdmin, aPaternoA, aMaternoA,aDniA, aTelefonoA,
            aDireccionA, aPasswordAdmin, aEmailAdmin;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_admin);
        auth=FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        progressBar=findViewById(R.id.progressbar);
        progressBar.setVisibility(View.GONE);

        aAdmin=findViewById(R.id.edtNameUser);
        aPaternoA=findViewById(R.id.edtApellidoPaternoU);
        aMaternoA=findViewById(R.id.edtApellidoMaternoU);
        aDniA=findViewById(R.id.edtDni);
        aTelefonoA=findViewById(R.id.edtTelefonoU);
        aDireccionA=findViewById(R.id.edtDireccionU);
        aPasswordAdmin=findViewById(R.id.edtEmailUser);
        aEmailAdmin=findViewById(R.id.edtPasswordUser);
        btnGuardarDatos=findViewById(R.id.btnGuardarDatos);


        btnGuardarDatos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createAdmin();
                progressBar.setVisibility(View.VISIBLE);
            }
        });
    }
    private void createAdmin() {
        String adminName=aAdmin.getText().toString();
        String apepater=aPaternoA.getText().toString();
        String apemater=aMaternoA.getText().toString();
        String dni=aDniA.getText().toString();
        String telef=aTelefonoA.getText().toString();
        String direc=aDireccionA.getText().toString();
        String email=aPasswordAdmin.getText().toString();
        String pass=aEmailAdmin.getText().toString();

        if(TextUtils.isEmpty(adminName)){

            toastIncorrecto("Nombre esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(apepater)){

            toastIncorrecto("Apellido Paterno esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(apemater)){

            toastIncorrecto("Apellido Materno esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(dni)){

            toastIncorrecto("Dni esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(direc)){

            toastIncorrecto("Direccion esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(telef)){

            toastIncorrecto("Teléfono esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(email)){

            toastIncorrecto("Email esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(pass)){

            toastIncorrecto("Password esta Vacío!");
            return;
        }
        if(pass.length()<6){

            toastIncorrecto("La contraseña es muy corta!");

            return;
        }
        if(dni.length()<8){

            toastIncorrecto("Muy corto el Dni debe ser de 8 dígitos!");
            return;
        }
        if(dni.length()>8){

            toastIncorrecto("Muy largo el Dni debe ser de 8 dígitos!");
            return;
        }
        //crear usuario
        auth.createUserWithEmailAndPassword(email,pass)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            AdminModel adminModel = new AdminModel(adminName,apepater,apemater,dni,telef,direc,email,pass);
                            String id = task.getResult().getUser().getUid();
                            database.getReference().child("Admins").child(id).setValue(adminModel);
                            progressBar.setVisibility(View.GONE);

                            toastCorrecto("Registro Exitoso!");
                        }
                        else {
                            progressBar.setVisibility(View.GONE);

                            toastIncorrecto("No se pudo Registrar!");
                        }
                    }
                });
    }
    public void toastCorrecto(String msg) {
        LayoutInflater layoutInflater = getLayoutInflater();
        View view = layoutInflater.inflate(R.layout.custom_toast_ok, (ViewGroup) findViewById(R.id.ll_custom_toast_ok));
        TextView txtMensaje = view.findViewById(R.id.txtMensajeToast1);
        txtMensaje.setText(msg);

        Toast toast = new Toast(getApplicationContext());
        toast.setGravity(Gravity.CENTER_VERTICAL | Gravity.BOTTOM, 0, 200);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(view);
        toast.show();
    }
    public void toastIncorrecto(String msg) {
        LayoutInflater layoutInflater = getLayoutInflater();
        View view = layoutInflater.inflate(R.layout.custom_toast_error, (ViewGroup) findViewById(R.id.ll_custom_toast_error));
        TextView txtMensaje = view.findViewById(R.id.txtMensajeToast2);
        txtMensaje.setText(msg);

        Toast toast = new Toast(getApplicationContext());
        toast.setGravity(Gravity.CENTER_VERTICAL | Gravity.BOTTOM, 0, 200);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(view);
        toast.show();
    }

}