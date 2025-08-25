package fr.dandelion.filter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.dandelion.json.PlayerFilterAdapter;

public class PlayerFilterLoader {
    private static final Gson gson = new GsonBuilder()
   .registerTypeAdapter(PlayerFilter.class, new PlayerFilterAdapter())
   .create();


    public static PlayerFilter load(String json) {
        return gson.fromJson(json, PlayerFilter.class);
    }

    public static String save(PlayerFilter filter) {
        return gson.toJson(filter, PlayerFilter.class);
    }
}

