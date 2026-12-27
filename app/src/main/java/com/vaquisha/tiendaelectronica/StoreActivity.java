package com.vaquisha.tiendaelectronica;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.vaquisha.tiendaelectronica.databinding.TiendaBottomMenuBinding;

public class StoreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        /* Cargamos el diseño de la actividad y los fragments con el ViewBinding */
        TiendaBottomMenuBinding binding = TiendaBottomMenuBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        /* Buscamos y cargamos el contenedor de fragments */
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.fragment_container);

        /* Se comprueba con una condicional si este existe */
        if (navHostFragment != null) {

            /* Obtenemos el controlador de navegación */
            NavController navController = navHostFragment.getNavController();

            /*Lo conectamos con el menú UI*/
            NavigationUI.setupWithNavController(binding.storeMenu, navController);

         /* Si no existe, se cierra la aplicación con un error */
        } else {
            throw new IllegalStateException("NavHostFragment not found");
        }
    }
}
