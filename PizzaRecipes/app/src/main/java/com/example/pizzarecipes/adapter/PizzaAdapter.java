package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;

import java.util.List;

public class PizzaAdapter extends BaseAdapter {

    private final Context contextApp;
    private final List<Produit> produitPizzas;

    public PizzaAdapter(Context contextApp, List<Produit> produitPizzas) {
        this.contextApp = contextApp;
        this.produitPizzas = produitPizzas;
    }

    @Override
    public int getCount() {
        return produitPizzas.size();
    }

    @Override
    public Object getItem(int index) {
        return produitPizzas.get(index);
    }

    @Override
    public long getItemId(int index) {
        return produitPizzas.get(index).getIdentifiant();
    }

    @Override
    public View getView(int position, View reusedView, ViewGroup parentView) {

        if (reusedView == null) {
            reusedView = LayoutInflater.from(contextApp)
                    .inflate(R.layout.pizza_row, parentView, false);
        }

        ImageView pizzaImage = reusedView.findViewById(R.id.imagePizzaItem);
        TextView pizzaName = reusedView.findViewById(R.id.textNomPizza);
        TextView pizzaMeta = reusedView.findViewById(R.id.textMetaPizza);

        Produit currentProduit = produitPizzas.get(position);

        pizzaImage.setImageResource(currentProduit.getImageRes());
        pizzaName.setText(currentProduit.getNm());
        pizzaMeta.setText(currentProduit.getTempsPrepa() + " • " + currentProduit.getPrice() + " €");

        return reusedView;
    }
}