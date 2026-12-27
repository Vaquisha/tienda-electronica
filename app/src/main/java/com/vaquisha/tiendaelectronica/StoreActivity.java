package com.vaquisha.tiendaelectronica;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class StoreActivity extends AppCompatActivity {
    FragmentTransaction fragmentTransaction;
    Fragment PrimerFragment, SegundoFragment, TercerFragment;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tienda_bottom_menu);

        PrimerFragment = new PrimerFragment();
        SegundoFragment = new SegundoFragment();
        TercerFragment = new TercerFragment();

        getSupportFragmentManager().beginTransaction().
                add(R.id.fragment_container,PrimerFragment).
                commit();
    }
    public void onClick(View view){
        switch (view.getId()){}
    }
}
