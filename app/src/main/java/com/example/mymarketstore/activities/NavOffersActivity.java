package com.example.mymarketstore.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;

import com.example.mymarketstore.R;
import com.example.mymarketstore.adapters.ViewAllAdapter;
import com.example.mymarketstore.models.ViewAllModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class NavOffersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<ViewAllModel> list;
    ViewAllAdapter adapter;
    FirebaseFirestore db;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nav_offers);
        db=FirebaseFirestore.getInstance();
        String type=getIntent().getStringExtra("type");
        recyclerView=findViewById(R.id.nav_ofert_det_rec);

        progressBar=findViewById(R.id.progressbar);
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list=new ArrayList<>();
        adapter=new ViewAllAdapter(this,list);
        recyclerView.setAdapter(adapter);

        if(type != null && type.equalsIgnoreCase("oferta1")) {
            db.collection("AllProducts").whereEqualTo("type", "oferta1").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                @Override
                public void onComplete(@NonNull Task<QuerySnapshot> task) {
                    for (DocumentSnapshot documentSnapshot:task.getResult().getDocuments()) {
                        ViewAllModel ofertDetailAll = documentSnapshot.toObject(ViewAllModel.class);
                        list.add(ofertDetailAll);
                        adapter.notifyDataSetChanged();
                        progressBar.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                }
            });
        }
        if(type != null && type.equalsIgnoreCase("oferta2")) {
            db.collection("AllProducts").whereEqualTo("type", "oferta2").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                @Override
                public void onComplete(@NonNull Task<QuerySnapshot> task) {
                    for (DocumentSnapshot documentSnapshot:task.getResult().getDocuments()) {
                        ViewAllModel ofertDetailAll = documentSnapshot.toObject(ViewAllModel.class);
                        list.add(ofertDetailAll);
                        adapter.notifyDataSetChanged();
                        progressBar.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                }
            });
        }
        if(type != null && type.equalsIgnoreCase("oferta3")) {
            db.collection("AllProducts").whereEqualTo("type", "oferta3").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                @Override
                public void onComplete(@NonNull Task<QuerySnapshot> task) {
                    for (DocumentSnapshot documentSnapshot:task.getResult().getDocuments()) {
                        ViewAllModel ofertDetailAll = documentSnapshot.toObject(ViewAllModel.class);
                        list.add(ofertDetailAll);
                        adapter.notifyDataSetChanged();
                        progressBar.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                }
            });
        }



    }
}