package com.example.mymarketstore.ui.gallery;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.mymarketstore.AddProductsActivity;
import com.example.mymarketstore.AdminMainActivity;
import com.example.mymarketstore.R;
import com.example.mymarketstore.activities.LoginAdminActivity;


public class GalleryFragment extends Fragment {

    Button btnadd;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_gallery, container, false);

        btnadd=root.findViewById(R.id.camon);

        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getActivity(), AddProductsActivity.class);
                startActivity(intent);

                }

        });

        return root;
    }




}