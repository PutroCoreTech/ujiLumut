package com.example.ujilumut;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.StringRequest;
import com.example.ujilumut.App.AppController;
import com.example.ujilumut.adapter.adapter_todos;
import com.example.ujilumut.data.todos;
import com.example.ujilumut.until.InternetConnection;
import com.example.ujilumut.until.RecyclerItemClickListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements adapter_todos.TodosAdapterListener{

    private static final String TAG = MainActivity.class.getSimpleName();
    private RecyclerView recyclerView;
    private List<todos> dataTodosList;
    private adapter_todos mAdapter;
    private SearchView searchView;
    private GridLayoutManager gridLayout;

    private SwipeRefreshLayout swipeRefreshLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbarlist);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("");

        swipeRefreshLayout = (SwipeRefreshLayout)findViewById(R.id.refreshLayout);

        recyclerView = findViewById(R.id.recycler_view);
        dataTodosList = new ArrayList<>();
        mAdapter = new adapter_todos(this, dataTodosList,this);

        // white background notification bar
        whiteNotificationBar(recyclerView);

        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(mAdapter);

        if (InternetConnection.checkConnection(MainActivity.this)) {
            // Internet Available...
            isi();
        } else {
            // Internet Not Available...
            Toast.makeText(getApplicationContext(), "Tolong Cek Koneksi Anda!!", Toast.LENGTH_LONG).show();
        }

        swipeRefreshLayout.setOnRefreshListener(
                new SwipeRefreshLayout.OnRefreshListener() {
                    @Override
                    public void onRefresh() {
                        mAdapter.getFilter().filter("");

                        swipeRefreshLayout.setRefreshing(false);
                    }
                }
        );

        recyclerView.addOnItemTouchListener(new RecyclerItemClickListener(MainActivity.this, recyclerView, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(View view, final int pos) {

                    final String id = dataTodosList.get(pos).getiD();
                    final String userid = dataTodosList.get(pos).getUserID();
                    final String title = dataTodosList.get(pos).getTitle();
                    final String comp = dataTodosList.get(pos).getStatus();
                    Intent intent = new Intent(MainActivity.this, detailTodos.class);
                    intent.putExtra("id",id);
                    intent.putExtra("userid",userid);
                    intent.putExtra("title",title);
                    intent.putExtra("com",comp);
                    startActivity(intent);
                    finish();


                //Toast.makeText(getApplicationContext(), "FITUR BARU \nAKAN TERSEDIA SEGERA...", Toast.LENGTH_LONG).show();

            }

            @Override
            public boolean onItemLongClick(View view, int position) {

                return false;
            }
        }));

    }

    private void isi() {

        //swipe.setRefreshing(true);

        // membuat request JSON
        StringRequest eventoReq = new StringRequest(Request.Method.GET, "https://jsonplaceholder.typicode.com/todos",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d(TAG, response.toString());
                        try{
                            JSONArray j= new JSONArray(response);

                            // Parsea json
                            for (int i = 0; i < j.length(); i++) {
                                try {
                                    JSONObject obj = j.getJSONObject(i);

                                    todos data = new todos();

                                    data.setiD(obj.getString("id"));
                                    data.setUserID(obj.getString("userId"));
                                    data.setTitle(obj.getString("title"));
                                    data.setStatus(obj.getString("completed"));

                                    dataTodosList.add(data);

                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }

                            // notifikasi adanya perubahan data pada adapter
                            mAdapter.notifyDataSetChanged();


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d(TAG, "Error: " + error.getMessage());


            }
        }){
            @Override
            protected Map<String, String> getParams() {
                // Posting parameters to login url
                Map<String, String> params = new HashMap<String, String>();
                //params.put("id", id);
                return params;
            }
        };

        // Añade la peticion a la cola
        AppController.getInstance().addToRequestQueue(eventoReq);
    }

    private void whiteNotificationBar(View view) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            int flags = view.getSystemUiVisibility();
            flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            view.setSystemUiVisibility(flags);
            getWindow().setStatusBarColor(Color.WHITE);
        }
    }

    @Override
    public void onContactSelected(todos data_todos) {

    }
}