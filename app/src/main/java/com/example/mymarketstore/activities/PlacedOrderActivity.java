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
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.mymarketstore.R;
import com.example.mymarketstore.adapters.MyCartAdapter;
import com.example.mymarketstore.models.MyCartModel;
import com.example.mymarketstore.models.MyOrderModel;
import com.example.mymarketstore.models.UserModel;
import com.github.kittinunf.fuel.Fuel;
import com.github.kittinunf.fuel.core.FuelError;
import com.github.kittinunf.fuel.core.Handler;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.PaymentSheetResult;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PlacedOrderActivity extends AppCompatActivity {

    FirebaseAuth auth;
    Button stripeButton;
    TextView amout;
    FirebaseFirestore firestore;
    PaymentSheet paymentSheet;
    String paymentIntentClientSecret, cantidad;
    PaymentSheet.CustomerConfiguration customerConfig;

    int totalAmount=0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_placed_order);
        stripeButton=findViewById(R.id.stripeButton);
        amout=findViewById(R.id.amountEditText);



        auth=FirebaseAuth.getInstance();
        firestore=FirebaseFirestore.getInstance();
        List<MyCartModel>list= (ArrayList<MyCartModel>) getIntent().getSerializableExtra("itemList");
        for (MyCartModel model:list) {
            //amout.setText(Integer.toString(model.getTotalPrice()));
            totalAmount+=model.getTotalPrice();
            amout.setText(Integer.toString(totalAmount));
        }




        stripeButton.setOnClickListener(View ->{
            if(TextUtils.isEmpty(amout.getText().toString())){
                Toast.makeText(this, "El campo cantidad no puede estar vacio", Toast.LENGTH_SHORT).show();
            }else{

                cantidad=totalAmount+"00";
                getDetails();



            }
        });
        paymentSheet=new PaymentSheet(this,this::onPaymentSheetResult);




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
                    Toast.makeText(PlacedOrderActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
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
            List<MyCartModel>list= (ArrayList<MyCartModel>) getIntent().getSerializableExtra("itemList");
            if (list !=null && list.size()>0){
                for (MyCartModel model:list){
                    final HashMap<String,Object> cartMap=new HashMap<>();

                    cartMap.put("productName",model.getProductName());
                    cartMap.put("productPrice",model.getProductPrice());
                    cartMap.put("currentDate",model.getCurrentDate());
                    cartMap.put("currenTime",model.getCurrenTime());
                    cartMap.put("totalQuantity",model.getTotalQuantity());
                    cartMap.put("totalPrice",model.getTotalPrice());

                    firestore.collection("CurrentUser").document(auth.getCurrentUser().getUid())
                            .collection("MyOrder").add(cartMap).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                                @Override
                                public void onComplete(@NonNull Task<DocumentReference> task) {
                                    toastCorrecto("Su Orden fue Agregada!");

                                }
                            });
                }

            }
        }

    }
}