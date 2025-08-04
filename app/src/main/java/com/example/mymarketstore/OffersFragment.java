package com.example.mymarketstore;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.mymarketstore.adapters.NavCategoryAdapter;
import com.example.mymarketstore.adapters.NavOffersAdapter;
import com.example.mymarketstore.models.NavCategoryModel;
import com.example.mymarketstore.models.NavOffersModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;


public class OffersFragment extends Fragment {

    FirebaseFirestore db;
    RecyclerView recyclerView;
    List<NavOffersModel> offersModelList;
    NavOffersAdapter offersAdapter;
    ProgressBar progressBar;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root= inflater.inflate(R.layout.fragment_offersk, container, false);

        db=FirebaseFirestore.getInstance();

        recyclerView = root.findViewById(R.id.ofert_rec);
        progressBar=root.findViewById(R.id.progressbar);
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        //Categorias
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(),RecyclerView.VERTICAL,false));
        offersModelList=new ArrayList<>();
        offersAdapter=new NavOffersAdapter(getActivity(),offersModelList);
        recyclerView.setAdapter(offersAdapter);

        db.collection("NavOffers")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                NavOffersModel navOffersModel=document.toObject(NavOffersModel.class);
                                offersModelList.add(navOffersModel);
                                offersAdapter.notifyDataSetChanged();
                                progressBar.setVisibility(View.GONE);
                                recyclerView.setVisibility(View.VISIBLE);
                            }
                        } else {
                            Toast.makeText(getActivity(),"Error"+task.getException(),Toast.LENGTH_SHORT).show();
                            progressBar.setVisibility(View.GONE);
                            recyclerView.setVisibility(View.VISIBLE);

                        }
                    }
                });

        return root;
    }
}