package com.example.mymarketstore;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.mymarketstore.databinding.ActivityMainBinding;
import com.example.mymarketstore.models.UserModel;
import com.example.mymarketstore.models.ViewAllModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;

import java.util.HashMap;

public class AddProductsActivity extends AppCompatActivity {
    FirebaseFirestore firestore;
    FirebaseAuth auth;
    FirebaseDatabase database;
    private ActivityMainBinding binding;
    Button update;
    TextView aprice;
    int aaprice=0;
    TextView arating,adescription,aname,atype,aimg_url;
    String aarating="",aadescription="",aaname="",aatype="",aaimg_url="";
    ViewAllModel viewAllModel=null;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_products);

        firestore= FirebaseFirestore.getInstance();
        auth=FirebaseAuth.getInstance();
        aname=findViewById(R.id.name);
        adescription=findViewById(R.id.description);
        arating=findViewById(R.id.rating);
        atype=findViewById(R.id.type);
        aimg_url=findViewById(R.id.img_url);
        aprice=findViewById(R.id.price);


        update=findViewById(R.id.update);
        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addedToCart();

            }
        });

    }
    private void addedToCart() {

        aaprice=Integer.parseInt(aprice.getText().toString());
        aarating =(arating.getText().toString());
        aadescription=(adescription.getText().toString());
        aaname=(aname.getText().toString());
        aatype=(atype.getText().toString());
        aaimg_url=(aimg_url.getText().toString());


        final HashMap<String, Object> cartMap = new HashMap<>();

        cartMap.put("name", aaname);
        cartMap.put("img_url", aaimg_url);
        cartMap.put("description", aadescription);
        cartMap.put("type", aatype);
        cartMap.put("rating", aarating);
        cartMap.put("price", aaprice);




        firestore.collection("AllProducts").add(cartMap).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentReference> task) {
                        toastCorrecto("Agregado al Carrito!");
                        finish();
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

}