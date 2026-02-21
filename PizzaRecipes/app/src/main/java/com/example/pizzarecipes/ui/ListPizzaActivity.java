package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.adapter.PizzaAdapter;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;

import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        setContentView(R.layout.list_pizza_activity);

        Toolbar topBar = findViewById(R.id.toolbarList);
        setSupportActionBar(topBar);

        ListView listPizzaView = findViewById(R.id.listPizzaView);
        List<Produit> produitList = ProduitService.getInstance().findAll();

        listPizzaView.setAdapter(new PizzaAdapter(this, produitList));

        listPizzaView.setOnItemClickListener((parentView, itemView, position, itemId) -> {
            Intent detailIntent = new Intent(this, PizzaDetailActivity.class);
            detailIntent.putExtra("pizza_id", itemId);
            startActivity(detailIntent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_list_pizza, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem chosenItem) {
        if (chosenItem.getItemId() == R.id.action_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Pizza Recipes App 🍕");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }
        return super.onOptionsItemSelected(chosenItem);
    }
}