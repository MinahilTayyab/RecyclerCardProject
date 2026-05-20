package com.example.recyclercardproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclercardproject.Adapters.PlaceAdapter;
import com.example.recyclercardproject.Models.PlaceModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<PlaceModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Connects Java variable to the RecyclerView inside activity_main.xml
        recyclerView = findViewById(R.id.recyclerView);

        // 2. Initialize your list of places
        list = new ArrayList<>();

        // 3. Add your places data (Image, Title, Description)

        list.add(new PlaceModel(
                R.drawable.eifeltower,
                "Eiffel Tower",
                "Beautiful historical tower located in Paris, France."
        ));

        list.add(new PlaceModel(
                R.drawable.tajmahal,
                "Taj Mahal",
                "Stunning white marble mausoleum located in Agra, India."
        ));

        list.add(new PlaceModel(
                R.drawable.wallofchina,
                "Great Wall of China",
                "Massive historic wall structure stretching across China."
        ));

        list.add(new PlaceModel(
                R.drawable.burjkhalifa,
                "Burj Khalifa",
                "Tallest building in the world located in Dubai."
        ));

        list.add(new PlaceModel(
                R.drawable.fairymeadows,
                "Fairy Meadows",
                "Beautiful green plateau near Nanga Parbat in Pakistan."
        ));

        list.add(new PlaceModel(
                R.drawable.maldives,
                "Maldives",
                "Famous luxury island destination with crystal clear water."
        ));

        list.add(new PlaceModel(
                R.drawable.niagarafalls,
                "Niagara Falls",
                "One of the most famous waterfalls in the world."
        ));

        list.add(new PlaceModel(
                R.drawable.pyramidsofgiza,
                "Pyramids of Giza",
                "Ancient pyramids built by Egyptian civilization."
        ));

        list.add(new PlaceModel(
                R.drawable.sentorini,
                "Santorini",
                "Beautiful Greek island known for white-blue buildings."
        ));

        list.add(new PlaceModel(
                R.drawable.swissalps,
                "Swiss Alps",
                "Famous snowy mountain range in Switzerland."
        ));

        // 4. Set up our custom Places Adapter and attach it to the list
        PlaceAdapter adapter = new PlaceAdapter(list, this);
        recyclerView.setAdapter(adapter);

        // 5. Tells the layout to display the items in a standard vertical scrolling list
        recyclerView.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
}