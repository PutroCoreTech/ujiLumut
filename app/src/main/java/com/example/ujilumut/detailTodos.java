package com.example.ujilumut;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.StringRequest;
import com.example.ujilumut.App.AppController;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class detailTodos extends AppCompatActivity {

    String Tid;
    public TextView userID,iD,title,comp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_todos);

        userID = findViewById(R.id.detailUserId);
        iD = findViewById(R.id.detailId);
        title = findViewById(R.id.detailTitle);
        comp = findViewById(R.id.detailCom);


        Intent data = getIntent();
        Tid = data.getStringExtra("id");

        iD.setText(data.getStringExtra("id"));
        userID.setText(data.getStringExtra("userid"));
        title.setText(data.getStringExtra("title"));
        comp.setText(data.getStringExtra("com"));
        detail(Tid);

    }

    private void detail(String id) {

        //swipe.setRefreshing(true);

        // membuat request JSON
        StringRequest eventoReq = new StringRequest(Request.Method.GET, "https://jsonplaceholder.typicode.com/todos/"+id,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("detailTodos", response.toString());
                        try{
                            JSONArray j= new JSONArray(response);

                            // Parsea json
                            for (int i = 0; i < j.length(); i++) {
                                try {
                                    JSONObject obj = j.getJSONObject(i);

                                    userID.setText(obj.getString("userId"));
                                    iD.setText(obj.getString("id"));
                                    title.setText(obj.getString("title"));
                                    comp.setText(obj.getString("completed"));


                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("detail", "Error: " + error.getMessage());


            }
        }){
            @Override
            protected Map<String, String> getParams() {
                // Posting parameters to login url
                Map<String, String> params = new HashMap<String, String>();
                return params;
            }
        };

        // Añade la peticion a la cola
        AppController.getInstance().addToRequestQueue(eventoReq);
    }
}