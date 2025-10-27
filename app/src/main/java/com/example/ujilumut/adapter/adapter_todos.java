package com.example.ujilumut.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;


import com.example.ujilumut.R;
import com.example.ujilumut.data.todos;

import java.util.ArrayList;
import java.util.List;


public class adapter_todos extends RecyclerView.Adapter<adapter_todos.MyViewHolder>
        implements Filterable {
    private List<todos> data_todos;
    private List<todos> todosListFiltered;
    private TodosAdapterListener listener;


    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView id,userId,title;
        public ImageView status;

        public MyViewHolder(View view) {
            super(view);
            id = view.findViewById(R.id.todosid);
            title = view.findViewById(R.id.todostitle);
            status = view.findViewById(R.id.todosStatus);

            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // send selected contact in callback
                    listener.onContactSelected(todosListFiltered.get(getAdapterPosition()));
                }
            });
        }
    }


    public adapter_todos(Context context, List<todos> data_todosList, TodosAdapterListener listener) {
        this.listener = listener;
        this.data_todos = data_todosList;
        this.todosListFiltered = data_todosList;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.filter_list_todos, parent, false);

        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        final todos contact = todosListFiltered.get(position);
        holder.id.setText("id :"+contact.getiD()+" - "+contact.getUserID()+"/ UserId");
        holder.title.setText(contact.getTitle());
        if(contact.getStatus().equals("true")){
            holder.status.setImageResource(R.drawable.done);
        } else {
            holder.status.setImageResource(R.drawable.not);
        }

    }

    @Override
    public int getItemCount() {
        return todosListFiltered.size();
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence charSequence) {
                String charString = charSequence.toString();
                if (charString.isEmpty()) {
                    todosListFiltered = data_todos;
                } else {
                    List<todos> filteredList = new ArrayList<>();
                    for (todos row : data_todos) {

                        // name match condition. this might differ depending on your requirement
                        // here we are looking for name or phone number match
                        if (row.getStatus().toLowerCase().contains(charString.toLowerCase())) {
                            filteredList.add(row);
                        }
                    }

                    todosListFiltered = filteredList;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = todosListFiltered;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
                todosListFiltered = (ArrayList<todos>) filterResults.values;
                notifyDataSetChanged();
            }
        };
    }

    public interface TodosAdapterListener {
        void onContactSelected(todos data_todos);
    }
}
