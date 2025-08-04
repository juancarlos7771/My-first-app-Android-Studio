package com.example.mymarketstore.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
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

import com.example.mymarketstore.AddProductsActivity;
import com.example.mymarketstore.AdminMainActivity;
import com.example.mymarketstore.MainActivity;
import com.example.mymarketstore.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class LoginAdminActivity extends AppCompatActivity {

    EditText edtMail, edtPassword;
    Button IniciarSesion;

    TextView NuevoAdmin;
    FirebaseAuth auth;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_admin);

        auth=FirebaseAuth.getInstance();

        progressBar=findViewById(R.id.progressbar);
        progressBar.setVisibility(View.GONE);

        IniciarSesion=findViewById(R.id.btnIniciarSesion);
        edtMail=findViewById(R.id.edtMail);
        edtPassword=findViewById(R.id.edtPassword);

        NuevoAdmin=findViewById(R.id.txtNuevoUsuario);

        NuevoAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginAdminActivity.this, RegistrationAdminActivity.class));

            }
        });




        IniciarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginAdmin();
                progressBar.setVisibility(View.VISIBLE);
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
    private void loginAdmin() {

        String email=edtMail.getText().toString();
        String pass=edtPassword.getText().toString();


        if(TextUtils.isEmpty(email)){

            toastIncorrecto("Email esta Vacío!");
            return;
        }
        if(TextUtils.isEmpty(pass)){

            toastIncorrecto("Password esta Vacío!");
            return;
        }
        if(pass.length()<6){

            toastIncorrecto("La contraseña es muy corta");
            return;
        }
        //Login Usuario
        auth.signInWithEmailAndPassword(email,pass)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            progressBar.setVisibility(View.GONE);
                            toastCorrecto("Inicio de Sesion Exitoso!");
                            startActivity(new Intent(LoginAdminActivity.this, AdminMainActivity.class));

                        }else{
                            progressBar.setVisibility(View.GONE);
                            toastIncorrecto("Lo sentimos ese Usuario no es valido");
                        }
                    }
                });

    }
    @Override
    protected void onStart() {
        super.onStart();
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        String pref = preferences.getString("Admins", "");
        if (!pref.equals("")) {
            toastCorrecto("Se detecto una sesión activa, el login será omitido!");
            this.startActivity(new Intent(this, MainActivity.class));
            this.overridePendingTransition(R.anim.left_in, R.anim.left_out);
        }
    }
    @Override
    public void onBackPressed() {
        new SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE).setTitleText("has oprimido el botón atrás")
                .setContentText("¿Quieres cerrar la aplicación?")
                .setCancelText("No, Cancelar!").setConfirmText("Sí, Cerrar")
                .showCancelButton(true).setCancelClickListener(sDialog -> {
                    sDialog.dismissWithAnimation();
                    new SweetAlertDialog(this, SweetAlertDialog.ERROR_TYPE).setTitleText("Operación cancelada")
                            .setContentText("No saliste de la app")
                            .show();
                }).setConfirmClickListener(sweetAlertDialog -> {
                    sweetAlertDialog.dismissWithAnimation();
                    System.exit(0);
                }).show();
    }

}