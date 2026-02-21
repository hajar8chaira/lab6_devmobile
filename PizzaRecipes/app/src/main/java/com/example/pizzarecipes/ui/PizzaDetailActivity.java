package com.example.pizzarecipes.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;

public class PizzaDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        setContentView(R.layout.pizza_detail_activity);

        long pizzaIdentifier = getIntent().getLongExtra("pizza_id", -1);
        Produit selectedProduit = ProduitService.getInstance().findById(pizzaIdentifier);

        ImageView detailImage = findViewById(R.id.detailImagePizza);
        TextView detailTitle = findViewById(R.id.detailNomPizza);
        TextView detailMeta = findViewById(R.id.detailMetaPizza);
        TextView detailIngredients = findViewById(R.id.detailIngredientsPizza);
        TextView detailDescription = findViewById(R.id.detailDescriptionPizza);
        TextView detailSteps = findViewById(R.id.detailStepsPizza);

        if (selectedProduit != null) {

            detailImage.setImageResource(selectedProduit.getImageRes());
            detailTitle.setText(selectedProduit.getNm());
            detailMeta.setText(
                    selectedProduit.getTempsPrepa() + " • " +
                            selectedProduit.getPrice() + " €"
            );
            detailIngredients.setText(selectedProduit.getListeIngred());
            detailDescription.setText(selectedProduit.getDetails());
            detailSteps.setText(selectedProduit.getSteps());

        } else {
            detailTitle.setText("Pizza introuvable !");
        }
    }
}