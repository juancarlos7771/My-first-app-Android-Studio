package com.example.mymarketstore.activities;


import static com.google.android.material.internal.ContextUtils.getActivity;
import static java.security.AccessController.getContext;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.mymarketstore.R;
import com.example.mymarketstore.adapters.MyCartAdapter;
import com.example.mymarketstore.models.MyCartModel;
import com.github.kittinunf.fuel.Fuel;
import com.github.kittinunf.fuel.core.FuelError;
import com.github.kittinunf.fuel.core.Handler;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.PaymentSheetResult;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PaymentActivity extends AppCompatActivity {
    Button stripeButton;
    List<MyCartModel> cartModelList;
    FirebaseFirestore db;
    FirebaseAuth auth;
    EditText amout;
    RecyclerView recyclerView;
    MyCartAdapter cartAdapter;

    PaymentSheet paymentSheet;
    String paymentIntentClientSecret, cantidad;
    PaymentSheet.CustomerConfiguration customerConfig;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        stripeButton=findViewById(R.id.stripeButton);
        amout=findViewById(R.id.amountEditText);

        stripeButton.setOnClickListener(View ->{
            if(TextUtils.isEmpty(amout.getText().toString())){
                Toast.makeText(this, "El campo cantidad no puede estar vacio", Toast.LENGTH_SHORT).show();
            }else{
                cantidad=amout.getText().toString()+"00";
                getDetails();
            }
        });

        db=FirebaseFirestore.getInstance();
        auth=FirebaseAuth.getInstance();
        paymentSheet=new PaymentSheet(this,this::onPaymentSheetResult);


    }
    void getDetails(){
        Fuel.INSTANCE.post("https://us-central1-juancaec4.cloudfunctions.net/helloWorld?amt="
                +cantidad,null).responseString(new Handler<String>() {
            @Override
            public void success(String s) {
                try {
                    JSONObject result=new JSONObject(s);
                    customerConfig = new PaymentSheet.CustomerConfiguration(
                            result.getString("customer"),
                            result.getString("ephemeralKey")
                    );
                    paymentIntentClientSecret = result.getString("paymentIntent");
                    PaymentConfiguration.init(getApplicationContext(), result.getString("publishableKey"));

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            showStripePaymentSheet();
                        }
                    });


                }catch (JSONException e){
                    Toast.makeText(PaymentActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void failure(@NonNull FuelError fuelError) {

            }
        });

    }

    void showStripePaymentSheet(){
        final PaymentSheet.Configuration configuration = new PaymentSheet.Configuration.Builder("coDeR")
                .customer(customerConfig)
                .allowsDelayedPaymentMethods(true)
                .build();
        paymentSheet.presentWithPaymentIntent(
                paymentIntentClientSecret,
                configuration
        );

    }

    void onPaymentSheetResult(final PaymentSheetResult paymentSheetResult) {

        if (paymentSheetResult instanceof PaymentSheetResult.Canceled) {
            Toast.makeText(this, "Pago Cancelado", Toast.LENGTH_SHORT).show();
        } else if (paymentSheetResult instanceof PaymentSheetResult.Failed) {
            Toast.makeText(this, ((PaymentSheetResult.Failed) paymentSheetResult).getError().toString(), Toast.LENGTH_SHORT).show();
        } else if (paymentSheetResult instanceof PaymentSheetResult.Completed) {
            // Display for example, an order confirmation screen
            Toast.makeText(this, "Pago Completado", Toast.LENGTH_SHORT).show();
        }

    }
}