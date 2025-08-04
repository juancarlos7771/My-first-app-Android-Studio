package com.example.mymarketstore.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Toolbar;

import com.example.mymarketstore.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddAddressActivity extends AppCompatActivity {

    EditText name,address,city,postalCode,phoneNumber;
    Toolbar toolbar;
    Button addAddressBtn;
    FirebaseFirestore firestore;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_address);

        //toolbar=findViewById(R.id.add_address_toolbar);
        //setSupportActionBar(toolbar.findViewById(R.id.add_address_toolbar));
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        auth=FirebaseAuth.getInstance();
        firestore=FirebaseFirestore.getInstance();

        name=findViewById(R.id.ad_name);
        address=findViewById(R.id.ad_address);
        city=findViewById(R.id.ad_city);
        phoneNumber=findViewById(R.id.ad_phone);
        postalCode=findViewById(R.id.ad_code);
        addAddressBtn=findViewById(R.id.ad_add_address);

        addAddressBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String userName= name.getText().toString();
                String userCity= city.getText().toString();
                String userAddress= address.getText().toString();
                String userCode= postalCode.getText().toString();
                String userNumber= phoneNumber.getText().toString();

                String final_address="";

                if(!userName.isEmpty()){
                    final_address+=userName;
                }
                if(!userCity.isEmpty()){
                    final_address+=userCity;
                }
                if(!userAddress.isEmpty()){
                    final_address+=userAddress;
                }
                if(!userCode.isEmpty()){
                    final_address+=userCode;
                }
                if(!userNumber.isEmpty()){
                    final_address+=userNumber;
                }
                if(!userName.isEmpty() && !userCity.isEmpty() && !userAddress.isEmpty() && !userCode.isEmpty() && !userNumber.isEmpty()){
                    Map<String,String> map=new HashMap<>();
                    map.put("userAddress",final_address);

                    firestore.collection("CurrentUser").document(auth.getCurrentUser().getUid())
                            .collection("Address").add(map).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                                @Override
                                public void onComplete(@NonNull Task<DocumentReference> task) {
                                    if (task.isSuccessful()){
                                        toastCorrecto("Tarjeta Agregada!");

                                    }
                                }
                            });
                }else {
                    toastIncorrecto("Complete todas las casillas!!");
                }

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
        });


    }
}